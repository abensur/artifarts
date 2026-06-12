#!/usr/bin/env bun
/**
 * soundgen — iterate on Artifarts fart sounds against the ElevenLabs SFX API.
 *
 * Generate candidates (mp3, cheap to audition):
 *   bun tools/soundgen.ts gen <sound_name> "<prompt>" [--n 4] [--dur 2.0]
 *     → auditions/<sound_name>/v1.mp3 … vN.mp3
 *
 * Install the winner into the mod (converts to mono OGG Vorbis 44.1kHz):
 *   bun tools/soundgen.ts install auditions/<sound_name>/v2.mp3 <sound_name>
 *     → src/main/resources/assets/artifarts/sounds/artifarts/<sound_name>.ogg
 *
 * Valid sound names: wet_fart silent_deadly high_pitched_squeak deep_rumble
 *                    rapid_fire trouser_trumpet alarm_fart thunder_crack master
 */
import { $ } from "bun";
import { mkdirSync, existsSync, readFileSync } from "node:fs";
import { join, dirname } from "node:path";

const MOD_SOUNDS = join(import.meta.dir, "..", "src/main/resources/assets/artifarts/sounds/artifarts");
const AUDITIONS = join(import.meta.dir, "..", "auditions");
const VALID = ["wet_fart", "silent_deadly", "high_pitched_squeak", "deep_rumble",
  "rapid_fire", "trouser_trumpet", "alarm_fart", "thunder_crack", "master"];

function apiKey(): string {
  if (process.env.ELEVENLABS_API_KEY) return process.env.ELEVENLABS_API_KEY;
  const envFile = join(process.env.HOME!, ".claude/.env");
  if (existsSync(envFile)) {
    const m = readFileSync(envFile, "utf8").match(/^ELEVENLABS_API_KEY=["']?([^"'\n]+)/m);
    if (m) return m[1];
  }
  console.error("ELEVENLABS_API_KEY não encontrada (env ou ~/.claude/.env)");
  process.exit(1);
}

function flag(name: string, fallback: number): number {
  const i = process.argv.indexOf(`--${name}`);
  return i > -1 ? parseFloat(process.argv[i + 1]) : fallback;
}

const [cmd, a1, a2] = process.argv.slice(2);

if (cmd === "gen") {
  const name = a1, prompt = a2;
  if (!VALID.includes(name)) { console.error(`nome inválido: ${name}\nválidos: ${VALID.join(" ")}`); process.exit(1); }
  if (!prompt) { console.error("faltou o prompt"); process.exit(1); }
  const n = flag("n", 4), dur = flag("dur", 2.0);
  const dir = join(AUDITIONS, name);
  mkdirSync(dir, { recursive: true });
  const existing = [...new Bun.Glob("v*.mp3").scanSync(dir)].length;
  console.log(`gerando ${n} candidatos pra "${name}" (${dur}s cada)…`);
  const jobs = Array.from({ length: n }, async (_, i) => {
    const out = join(dir, `v${existing + i + 1}.mp3`);
    const res = await fetch("https://api.elevenlabs.io/v1/sound-generation", {
      method: "POST",
      headers: { "xi-api-key": apiKey(), "Content-Type": "application/json" },
      body: JSON.stringify({ text: prompt, duration_seconds: dur, prompt_influence: 0.6 }),
    });
    if (!res.ok) throw new Error(`${out}: HTTP ${res.status} ${await res.text()}`);
    await Bun.write(out, await res.arrayBuffer());
    console.log(`  ✓ ${out}`);
  });
  await Promise.all(jobs);
  console.log(`\nouça com:  mpv ${dir}/v*.mp3`);
  console.log(`instale:   bun tools/soundgen.ts install ${dir}/vN.mp3 ${name}`);
} else if (cmd === "install") {
  const src = a1, name = a2;
  if (!existsSync(src)) { console.error(`arquivo não existe: ${src}`); process.exit(1); }
  if (!VALID.includes(name)) { console.error(`nome inválido: ${name}\nválidos: ${VALID.join(" ")}`); process.exit(1); }
  const dest = join(MOD_SOUNDS, `${name}.ogg`);
  await $`ffmpeg -y -loglevel error -i ${src} -af ${"loudnorm=I=-18:TP=-2:LRA=7"} -c:a libvorbis -q:a 4 -ar 44100 -ac 1 ${dest}`;
  console.log(`✓ instalado: ${dest}`);
  console.log("teste no jogo: ./gradlew runClient (ou F3+T se o jogo já estiver aberto)");
} else {
  console.log("uso:\n  bun tools/soundgen.ts gen <nome> \"<prompt>\" [--n 4] [--dur 2.0]\n  bun tools/soundgen.ts install <mp3> <nome>");
  console.log(`nomes: ${VALID.join(" ")}`);
}
