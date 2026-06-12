#!/usr/bin/env bun
/**
 * soundlab — web UI local pra iterar nos sons do Artifarts.
 *
 *   bun tools/soundlab.ts   →  http://localhost:7777
 *
 * Gera candidatos no ElevenLabs, audiciona no browser (com A/B contra o
 * som atual do mod) e instala o escolhido como OGG mono 44.1kHz.
 * A API key fica no servidor; o cliente nunca a vê.
 */
import { $ } from "bun";
import { mkdirSync, existsSync, readFileSync, readdirSync, unlinkSync } from "node:fs";
import { join } from "node:path";

const ROOT = join(import.meta.dir, "..");
const MOD_SOUNDS = join(ROOT, "src/main/resources/assets/artifarts/sounds/artifarts");
const AUDITIONS = join(ROOT, "auditions");
const PORT = 7777;

// estilo cartoon whoopee cushion: "cartoon", "whoopee cushion", "toot" e "comedic"
// puxam o timbre cômico; durações curtas = punchline
const SOUNDS: Record<string, { display: string; prompt: string; dur: number }> = {
  wet_fart:            { display: "The Wet One",            prompt: "Cartoon whoopee cushion fart, wet sputtering raspberry, comedic pbbbt with bubbly flutter", dur: 1.2 },
  silent_deadly:       { display: "Silent But Deadly",      prompt: "Soft sneaky air slowly leaking from a whoopee cushion, faint comedic hiss deflating, quiet", dur: 2.5 },
  high_pitched_squeak: { display: "The Cheek Squeak",       prompt: "Tiny squeaky cartoon fart, high pitched rubber balloon squeak, two short comic toots", dur: 1.0 },
  deep_rumble:         { display: "Thunder from Down Under", prompt: "Deep bassy cartoon fart, long flappy low rumble like a tuba blat, comedic", dur: 2.0 },
  rapid_fire:          { display: "The Machine Gun",        prompt: "Cartoon machine gun fart, fast sequence of short comedic toots, rhythmic pop pop pop", dur: 1.8 },
  trouser_trumpet:     { display: "The Trouser Trumpet",    prompt: "Comedic brass trumpet blat fart, honking bratty fanfare, cartoon style, punchy", dur: 1.5 },
  alarm_fart:          { display: "The Alarm",              prompt: "Cartoon siren fart, squeaky pitch rising and falling like an alarm, comical wail, abrupt stop", dur: 1.8 },
  thunder_crack:       { display: "The Hindenburg",         prompt: "Huge cartoon explosion fart, big comedic boom with raspberry flutter and short echo", dur: 2.0 },
};

function apiKey(): string {
  if (process.env.ELEVENLABS_API_KEY) return process.env.ELEVENLABS_API_KEY;
  const envFile = join(process.env.HOME!, ".claude/.env");
  if (existsSync(envFile)) {
    const m = readFileSync(envFile, "utf8").match(/^ELEVENLABS_API_KEY=["']?([^"'\n]+)/m);
    if (m) return m[1];
  }
  throw new Error("ELEVENLABS_API_KEY não encontrada");
}

// mais recentes primeiro (números só crescem — ver nextVersion)
function candidates(name: string): string[] {
  const dir = join(AUDITIONS, name);
  if (!existsSync(dir)) return [];
  return readdirSync(dir).filter(f => f.endsWith(".mp3")).sort((a, b) =>
    parseInt(b.slice(1)) - parseInt(a.slice(1)));
}

// max+1, nunca count: apagar candidatos não pode reciclar números já usados
function nextVersion(name: string): number {
  return candidates(name).reduce((max, f) => Math.max(max, parseInt(f.slice(1))), 0) + 1;
}

const HTML = `<!doctype html>
<html lang="pt-BR"><head><meta charset="utf-8">
<title>Artifarts SoundLab 💨</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
  :root { color-scheme: dark; }
  body { font-family: system-ui, sans-serif; background:#15131a; color:#eee; margin:0; padding:24px; }
  h1 { margin:0 0 4px; font-size:26px; } .sub { color:#9a93a8; margin-bottom:24px; }
  .grid { display:grid; grid-template-columns:repeat(auto-fill,minmax(420px,1fr)); gap:16px; }
  .card { background:#201c28; border:1px solid #322c40; border-radius:12px; padding:16px; }
  .card h2 { margin:0 0 2px; font-size:18px; } .id { color:#8a8398; font-size:12px; margin-bottom:10px; }
  textarea { width:100%; box-sizing:border-box; background:#161320; color:#eee; border:1px solid #3a3450;
             border-radius:8px; padding:8px; font-size:13px; resize:vertical; min-height:60px; }
  .row { display:flex; gap:8px; align-items:center; margin-top:8px; flex-wrap:wrap; }
  label { font-size:12px; color:#9a93a8; }
  input[type=number] { width:60px; background:#161320; color:#eee; border:1px solid #3a3450; border-radius:6px; padding:4px; }
  button { background:#6d4fc4; color:#fff; border:0; border-radius:8px; padding:8px 14px; font-size:13px; cursor:pointer; }
  button:hover { background:#7e61d6; } button:disabled { background:#444; cursor:wait; }
  button.install { background:#2e7d4f; } button.install:hover { background:#37925; }
  .current { margin:10px 0 4px; } .current span { font-size:12px; color:#9a93a8; }
  audio { width:100%; height:32px; margin-top:4px; }
  .cands { max-height:300px; overflow-y:auto; margin-top:8px; padding-right:4px; }
  .cands::-webkit-scrollbar { width:8px; } .cands::-webkit-scrollbar-thumb { background:#3a3450; border-radius:4px; }
  .cand { background:#181522; border-radius:8px; padding:6px 8px; margin-bottom:6px; }
  .cand .row { justify-content:space-between; margin-top:0; }
  .cand b { font-size:12px; color:#bdb4d6; }
  button.discard { background:#5a3037; padding:6px 10px; } button.discard:hover { background:#74404a; }
  .msg { font-size:12px; margin-top:8px; min-height:16px; }
  .msg.ok { color:#5fd08a; } .msg.err { color:#e07777; }
</style></head><body>
<h1>Artifarts SoundLab 💨</h1>
<div class="sub">gera candidatos → ouve → compara com o atual → instala. Com o jogo aberto, F3+T recarrega os sons.</div>
<div class="grid" id="grid"></div>
<script>
const SOUNDS = __SOUNDS__;
async function refresh() {
  const state = await (await fetch('/api/state')).json();
  const grid = document.getElementById('grid'); grid.innerHTML = '';
  for (const [name, meta] of Object.entries(SOUNDS)) {
    const card = document.createElement('div'); card.className = 'card';
    card.innerHTML = \`
      <h2>\${meta.display}</h2><div class="id">\${name}</div>
      <div class="current"><span>som atual no mod:</span>
        <audio controls preload="none" src="/current/\${name}?t=\${Date.now()}"></audio></div>
      <textarea id="p-\${name}">\${meta.prompt}</textarea>
      <div class="row">
        <label>variantes <input type="number" id="n-\${name}" value="3" min="1" max="8"></label>
        <label>duração(s) <input type="number" id="d-\${name}" value="\${meta.dur}" step="0.1" min="0.5" max="10"></label>
        <button onclick="gen('\${name}', this)">🎲 Gerar</button>
        <div class="msg" id="m-\${name}"></div>
      </div>
      <div class="cands" id="c-\${name}"></div>\`;
    grid.appendChild(card);
    renderCands(name, state[name] || []);
  }
}
function renderCands(name, files) {
  const box = document.getElementById('c-' + name); box.innerHTML = '';
  for (const f of files) {
    const div = document.createElement('div'); div.className = 'cand';
    div.innerHTML = \`<div class="row"><b>\${f}</b><span>
      <button class="discard" title="apagar candidato" onclick="discard('\${name}','\${f}', this)">🗑</button>
      <button class="install" onclick="install('\${name}','\${f}', this)">⬇ Instalar no mod</button></span></div>
      <audio controls preload="none" src="/audio/\${name}/\${f}"></audio>\`;
    box.appendChild(div);
  }
}
async function gen(name, btn) {
  const msg = document.getElementById('m-' + name);
  btn.disabled = true; msg.className = 'msg'; msg.textContent = 'gerando…';
  try {
    const body = { name, prompt: document.getElementById('p-'+name).value,
      n: +document.getElementById('n-'+name).value, dur: +document.getElementById('d-'+name).value };
    const r = await fetch('/api/gen', { method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify(body) });
    const j = await r.json();
    if (!r.ok) throw new Error(j.error || r.status);
    renderCands(name, j.files);
    msg.className = 'msg ok'; msg.textContent = \`+\${body.n} candidatos\`;
  } catch (e) { msg.className = 'msg err'; msg.textContent = 'erro: ' + e.message; }
  btn.disabled = false;
}
async function discard(name, file, btn) {
  const msg = document.getElementById('m-' + name);
  btn.disabled = true;
  try {
    const r = await fetch('/api/discard', { method:'POST', headers:{'Content-Type':'application/json'},
      body: JSON.stringify({ name, file }) });
    const j = await r.json();
    if (!r.ok) throw new Error(j.error || r.status);
    btn.closest('.cand').remove();
    msg.className = 'msg'; msg.textContent = \`\${file} descartado\`;
  } catch (e) { msg.className = 'msg err'; msg.textContent = 'erro: ' + e.message; btn.disabled = false; }
}
async function install(name, file, btn) {
  const msg = document.getElementById('m-' + name);
  btn.disabled = true;
  try {
    const r = await fetch('/api/install', { method:'POST', headers:{'Content-Type':'application/json'},
      body: JSON.stringify({ name, file }) });
    const j = await r.json();
    if (!r.ok) throw new Error(j.error || r.status);
    msg.className = 'msg ok'; msg.textContent = \`✓ \${file} instalado — F3+T no jogo\`;
    document.querySelector(\`audio[src^="/current/\${name}"]\`).src = \`/current/\${name}?t=\${Date.now()}\`;
  } catch (e) { msg.className = 'msg err'; msg.textContent = 'erro: ' + e.message; }
  btn.disabled = false;
}
refresh();
</script></body></html>`;

Bun.serve({
  port: PORT,
  idleTimeout: 120,
  async fetch(req) {
    const url = new URL(req.url);
    const p = url.pathname;

    if (p === "/") return new Response(HTML.replace("__SOUNDS__", JSON.stringify(SOUNDS)),
      { headers: { "Content-Type": "text/html; charset=utf-8" } });

    if (p === "/favicon.ico") return new Response(null, { status: 204 });

    if (p === "/api/state") {
      const state: Record<string, string[]> = {};
      for (const name of Object.keys(SOUNDS)) state[name] = candidates(name);
      return Response.json(state);
    }

    if (p === "/api/gen" && req.method === "POST") {
      const { name, prompt, n = 3, dur = 2.0 } = await req.json();
      if (!SOUNDS[name]) return Response.json({ error: "nome inválido" }, { status: 400 });
      if (!prompt?.trim()) return Response.json({ error: "prompt vazio" }, { status: 400 });
      const dir = join(AUDITIONS, name);
      mkdirSync(dir, { recursive: true });
      const start = nextVersion(name);
      try {
        await Promise.all(Array.from({ length: Math.min(n, 8) }, async (_, i) => {
          const res = await fetch("https://api.elevenlabs.io/v1/sound-generation", {
            method: "POST",
            headers: { "xi-api-key": apiKey(), "Content-Type": "application/json" },
            body: JSON.stringify({ text: prompt, duration_seconds: dur, prompt_influence: 0.6 }),
          });
          if (!res.ok) throw new Error(`ElevenLabs HTTP ${res.status}: ${await res.text()}`);
          await Bun.write(join(dir, `v${start + i}.mp3`), await res.arrayBuffer());
        }));
      } catch (e: any) {
        return Response.json({ error: e.message }, { status: 502 });
      }
      return Response.json({ files: candidates(name) });
    }

    if (p === "/api/discard" && req.method === "POST") {
      const { name, file } = await req.json();
      if (!SOUNDS[name]) return Response.json({ error: "nome inválido" }, { status: 400 });
      if (!/^v\d+\.mp3$/.test(file)) return Response.json({ error: "arquivo inválido" }, { status: 400 });
      const target = join(AUDITIONS, name, file);
      if (!existsSync(target)) return Response.json({ error: "candidato não existe" }, { status: 404 });
      unlinkSync(target);
      return Response.json({ ok: true });
    }

    if (p === "/api/install" && req.method === "POST") {
      const { name, file } = await req.json();
      if (!SOUNDS[name]) return Response.json({ error: "nome inválido" }, { status: 400 });
      if (!/^v\d+\.mp3$/.test(file)) return Response.json({ error: "arquivo inválido" }, { status: 400 });
      const src = join(AUDITIONS, name, file);
      if (!existsSync(src)) return Response.json({ error: "candidato não existe" }, { status: 404 });
      const dest = join(MOD_SOUNDS, `${name}.ogg`);
      // loudnorm: ElevenLabs entrega ~-12 LUFS com picos clipando; jogo pede ~-18
      await $`ffmpeg -y -loglevel error -i ${src} -af ${"loudnorm=I=-18:TP=-2:LRA=7"} -c:a libvorbis -q:a 4 -ar 44100 -ac 1 ${dest}`;
      return Response.json({ ok: true });
    }

    const audio = p.match(/^\/audio\/([a-z_]+)\/(v\d+\.mp3)$/);
    if (audio && SOUNDS[audio[1]]) {
      const f = Bun.file(join(AUDITIONS, audio[1], audio[2]));
      return (await f.exists()) ? new Response(f) : new Response("404", { status: 404 });
    }

    const current = p.match(/^\/current\/([a-z_]+)$/);
    if (current && SOUNDS[current[1]]) {
      const f = Bun.file(join(MOD_SOUNDS, `${current[1]}.ogg`));
      return (await f.exists()) ? new Response(f) : new Response("404", { status: 404 });
    }

    return new Response("404", { status: 404 });
  },
});

console.log(`SoundLab no ar → http://localhost:${PORT}`);
