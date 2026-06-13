---
project: artifarts
task: Aplicar renames aprovados + regenerar 8 sons no ElevenLabs
effort: E3
phase: complete
progress: 83/83
mode: algorithm
started: 2026-06-12T17:30:00-03:00
updated: 2026-06-12T17:50:00-03:00
iteration: 3
---

# ISA — Artifarts

## Problem

O mod está funcional (9 itens, slot Seat, sons tocando), mas o lineup foi gerado sem curadoria: `squeaky_cushion` e `toy_cushion` são o mesmo conceito (squeak), `slide_whistle` é efeito de cartoon e não um tipo de pum, os display names são genéricos ("Wet Cushion") em vez de referências culturais reconhecíveis, e alguns sons ElevenLabs ficaram fracos.

## Vision

Abrir o inventário criativo e dar risada lendo os nomes — cada cushion é um tipo de pum CLÁSSICO que qualquer pessoa reconhece (Silent But Deadly, Machine Gun…), com som que entrega exatamente o que o nome promete. Euphoric surprise: "como eu não pensei nesses nomes antes, são óbvios e perfeitos".

## Out of Scope

Nesta rodada: nenhuma regeneração de som (Abe escolhe quais depois), nenhuma renomeação aplicada em código/assets antes da aprovação, sem novos comportamentos de gameplay (pum ao agachar etc. ficam pra depois), sem texturas novas.

## Constraints

- Registry ids existentes não podem sumir sem nota de migração (mundos salvos referenciam `artifarts:*`)
- Sons: ElevenLabs SFX, formato final OGG Vorbis 44.1kHz
- Lineup fixo em 8 variantes + 1 master (recipe 3x3 depende de exatamente 8 + diamante)

## Goal

Proposta consolidada de 8+1 cushions — cada uma com registry id, display name baseado em taxonomia clássica de puns (pesquisada em fontes reais), e brief de som de 1 linha pro ElevenLabs — apresentada pra aprovação item a item do Abe, sem nada aplicado antes do veredito.

## Criteria

- [x] ISC-1: ≥2 fontes externas de taxonomia de puns consultadas, URLs registradas em ## Verification
- [x] ISC-2: Taxonomia sintetizada com ≥10 tipos clássicos nomeados e descritos
- [x] ISC-3: Cada uma das 8 variantes atuais marcada keep/rename/replace com justificativa de 1 linha
- [x] ISC-4: Colisão squeaky_cushion × toy_cushion identificada e resolvida na proposta
- [x] ISC-5: slide_whistle avaliado contra a taxonomia com recomendação explícita
- [x] ISC-6: Proposta final contém exatamente 8 variantes + 1 master
- [x] ISC-7: Cada item proposto tem registry id + display name + brief de som de 1 linha
- [x] ISC-8: ≥6 dos 9 display names referenciam taxonomia clássica/cultural reconhecível
- [x] ISC-9: Tabela de mapeamento atual→proposto cobre todos os 9 itens atuais
- [x] ISC-10: Sons candidatos a regen sinalizados na proposta (decisão final do Abe)
- [x] ISC-11: Proposta apresentada em PT com opções alternativas onde há empate criativo
- [x] ISC-12: Anti: nenhum arquivo de código/asset do mod modificado nesta rodada
- [x] ISC-13: Anti: nenhum som regenerado nesta rodada
- [x] ISC-14: Anti: nenhum registry id removido sem nota de migração de save
- [x] ISC-15: Antecedent: proposta em formato tabular aprovável item a item
- [x] ISC-16: Decisões de curadoria registradas em ## Decisions

### Ciclo 2 — aplicação (aprovada 2026-06-12)

- [x] ISC-17: ArtifactsItems.java registra "trumpet_cushion" (era slide_cushion)
- [x] ISC-18: ArtifactsItems.java registra "siren_cushion" (era toy_cushion)
- [x] ISC-19: ArtifartsSounds.java registra "trouser_trumpet" (era slide_whistle)
- [x] ISC-20: ArtifartsSounds.java registra "alarm_fart" (era squeaky_toy)
- [x] ISC-21: sounds.json sem slide_whistle/squeaky_toy; com trouser_trumpet/alarm_fart
- [x] ISC-22: sounds.json master lista os 8 arquivos atuais (incl. trouser_trumpet, alarm_fart)
- [x] ISC-23: en_us.json com os 9 display names novos (The Wet One … Master Blaster)
- [x] ISC-24: en_us.json subtitles para trouser_trumpet e alarm_fart
- [x] ISC-25: models trumpet_cushion.json e siren_cushion.json existem; slide/toy removidos
- [x] ISC-26: textures trumpet_cushion.png e siren_cushion.png existem; slide/toy removidos
- [x] ISC-27: curios tag seat.json com trumpet_cushion e siren_cushion no lugar de slide/toy
- [x] ISC-28: recipe master_cushion.json com refs atualizadas
- [x] ISC-29: Anti: registry ids dos 7 keeps inalterados
- [x] ISC-30: 8 prompts SFX escritos fiéis aos briefs aprovados
- [x] ISC-31: wet_fart.ogg regenerado (OGG Vorbis 44.1kHz mono)
- [x] ISC-32: silent_deadly.ogg regenerado
- [x] ISC-33: high_pitched_squeak.ogg regenerado
- [x] ISC-34: deep_rumble.ogg regenerado
- [x] ISC-35: rapid_fire.ogg regenerado
- [x] ISC-36: trouser_trumpet.ogg gerado (novo)
- [x] ISC-37: alarm_fart.ogg gerado (novo)
- [x] ISC-38: thunder_crack.ogg regenerado
- [x] ISC-39: slide_whistle.ogg e squeaky_toy.ogg removidos
- [x] ISC-40: compileJava BUILD SUCCESSFUL
- [x] ISC-41: runClient sobe sem crash com mod carregado (log)
- [x] ISC-42: Anti: rg por slide_cushion|toy_cushion|slide_whistle|squeaky_toy em src/ retorna vazio

### Ciclo 3 — iteração de sons (2026-06-12)

- [x] ISC-43: en_us.json siren_cushion = "The Alarm"
- [x] ISC-44: soundgen gen produz mp3 real em auditions/ (testado, 1 geração)
- [x] ISC-45: soundgen install converte pra OGG mono 44.1kHz no path do mod (testado, original restaurado)
- [x] ISC-46: ferramenta commitada (6b7113a); auditions/ no .gitignore

### Ciclo 9 — refatoração total de nomes (2026-06-12)

Mapa de verdade (OLD id | OLD sound/ogg → NEW id | NEW base | label | subtitle key):

| OLD id | OLD sound | NEW id | base | label | subtitle |
|--------|-----------|--------|------|-------|----------|
| wet_cushion | wet_fart | wet_cushion | wet | Wet One | subtitles.artifarts.wet |
| silent_cushion | silent_deadly | ninja_cushion | ninja | Silent but Deadly | subtitles.artifarts.ninja |
| squeaky_cushion | high_pitched_squeak | squeaky_cushion | squeaky | Cheek Squeak | subtitles.artifarts.squeaky |
| rumble_cushion | deep_rumble | **thunder_cushion** | thunder | Thunder from Down Under | subtitles.artifarts.thunder |
| rapid_cushion | rapid_fire | smg_cushion | smg | Machine Gun | subtitles.artifarts.smg |
| trumpet_cushion | trouser_trumpet | trumpet_cushion | trumpet | Trouser Trumpet | subtitles.artifarts.trumpet |
| siren_cushion | alarm_fart | alarm_cushion | alarm | Alarm | subtitles.artifarts.alarm |
| **thunder_cushion** | thunder_crack | hindenburg_cushion | hindenburg | Hindenburg | subtitles.artifarts.hindenburg |
| master_cushion | master | allthefartium_cushion | allthefartium | Allthefartium | subtitles.artifarts.allthefartium |

**COLISÃO:** `thunder_cushion` é OLD#8→hindenburg E NEW#4←rumble. Renomear `thunder→hindenburg` ANTES de `rumble→thunder`. Por isso: full-file rewrite + git mv ordenado, NUNCA sed global em `thunder`/`rumble`.

- [x] ISC-69: ArtifactsItems.java — 9 itens com novos ids + field names + sound refs
- [x] ISC-70: ArtifartsSounds.java — 9 sound events por base name
- [x] ISC-71: Artifarts.java — creative tab com 9 refs novas
- [x] ISC-72: sounds.json — 9 keys = base; allthefartium lista os 8 .ogg base
- [x] ISC-73: en_us.json — 9 labels novos + 9 subtitle keys normalizadas (subtitles.artifarts.<base>)
- [x] ISC-74: 8 .ogg renomeados pra <base>.ogg (sem colisão de sobrescrita)
- [x] ISC-75: 9 .png item renomeados pra <newid>.png (thunder→hindenburg antes de rumble→thunder)
- [x] ISC-76: 9 models renomeados + texture ref interna = artifarts:item/<newid>
- [x] ISC-77: curios tag seat.json com os 9 ids novos
- [x] ISC-78: recipe renomeada allthefartium_cushion.json, 8 ingredientes + result novos
- [x] ISC-79: compileJava BUILD SUCCESSFUL
- [x] ISC-80: runClient sobe, 11 curio slots, zero "Missing sound for event: artifarts"
- [x] ISC-81: Anti: rg por nomes antigos (silent_cushion|rumble_cushion|rapid_cushion|siren_cushion|master_cushion|wet_fart|silent_deadly|high_pitched_squeak|deep_rumble|rapid_fire|trouser_trumpet|alarm_fart|thunder_crack|"master") em src/ retorna vazio
- [x] ISC-82: Anti: nenhum .png/.ogg perdido na colisão (9 png + 8 ogg + 9 models contados)
- [x] ISC-83: Anti: nenhum arquivo com nome OLD sobrevive (ls não mostra rumble_cushion/siren_cushion/etc)

## Test Strategy

| isc | type | check | threshold | tool |
|-----|------|-------|-----------|------|
| 1-2 | research | URLs + tipos listados | ≥2 fontes, ≥10 tipos | WebSearch/WebFetch output |
| 3-11,15 | content | proposta na resposta final | todos os campos presentes | inspeção da resposta |
| 12-14 | anti | working tree limpo pós-run | git status sem mudança em src/ | Bash git status |
| 16 | record | entradas em ## Decisions | ≥2 decisões | Read ISA |

## Features

| name | satisfies | depends_on | parallelizable |
|------|-----------|------------|----------------|
| research-taxonomy | ISC-1,2 | — | yes |
| evaluate-current-lineup | ISC-3,4,5 | research-taxonomy | no |
| build-proposal | ISC-6..11,15 | evaluate-current-lineup | no |
| (deferred) regen-sounds | — | aprovação Abe | yes |
| (deferred) apply-renames | — | aprovação Abe | no |

## Decisions

- 2026-06-12: Classifier E2 honrado; ISA de projeto criado (artifarts tem identidade persistente — o ISA vive no repo).
- 2026-06-12: Delegation floor (soft ≥1) relaxado — show-your-math: pesquisa são 2 WebSearch + 1 WebFetch inline (<60s); um agente de research adicionaria latência de spawn sem ganho de qualidade num budget E2 de 3min.
- 2026-06-12: Curadoria — squeaky vence a colisão com toy (high_pitched_squeak é o som melhor); toy → REPLACE por siren (Alarm Fart, da taxonomia real); slide_whistle → REPLACE por trumpet (Trouser Trumpet; slide whistle é sfx de cartoon, não pum).
- 2026-06-12: Display names migram pra taxonomia clássica anglófona (SBD, Machine Gun, Master Blaster — este último vem do subtítulo do livro "The Fart Tootorial"); registry ids mantidos onde possível.
- 2026-06-12: Migração de save: trumpet_cushion/siren_cushion são ids NOVOS; slide_cushion/toy_cushion somem → itens viram ar em saves antigos. Aceitável: único mundo existente é o de dev. Nota registrada (ISC-14).

## Changelog

- conjectured: lineup gerado na criação do mod já era bom o suficiente | refuted_by: colisão squeaky×toy e slide_whistle não-pum achados na curadoria contra taxonomia real | learned: geração criativa sem fonte externa de referência produz redundância; pesquisar o cânone do domínio ANTES de nomear | criterion_now: ISC-8 (≥6/9 nomes ancorados em taxonomia reconhecível)

## Verification

- ISC-1: research — huffpost.com/entry/different-words-for-fart_b_3498191, wattpad.com/251970266 (Types of Farts), fodmapeveryday.com fart names, namorae.com fart nicknames ✓
- ISC-2: research — 18 tipos extraídos do Wattpad (Alarm, Amplified, Atom Bomb, Barking Spider, Barn Owl…) + SBD/Cheek Squeak/Thunder from Down Under/Master Blaster das demais fontes ✓
- ISC-3..11,15: content — tabela completa na resposta final (keep/replace por item, ids, displays, briefs, candidatos a regen, opções nos empates) ✓
- ISC-12,13: anti — git status: working tree sem mudanças fora de ISA.md; nenhuma chamada ElevenLabs nesta rodada ✓
- ISC-14: anti — nota de migração registrada em Decisions ✓
- ISC-16: record — 5 entradas em Decisions ✓
- ISC-17..29,42: Forge sweep — 11 arquivos; rg nomes antigos = 0 matches (re-verificado independente); compile SUCCESSFUL ✓
- ISC-30..39: 8 MP3s ElevenLabs únicos (md5 distintos) → OGG Vorbis mono 44.1kHz via ffmpeg; slide_whistle/squeaky_toy.ogg removidos ✓
- ISC-40: ./gradlew compileJava BUILD SUCCESSFUL ✓
- ISC-41: runClient 18:43 — "Artifarts mod initializing", "Loaded 11 curio slots", zero Missing sound artifacts:* ✓

## Verification — Ciclo 9

- ISC-69..78: Forge sweep + verificação independente (re-rodei os 3 gates): rg nomes antigos=0 em src/ e tools/; 8 ogg + 9 png + 9 models com basenames exatos; cada model layer0 = artifarts:item/<próprio id>.
- ISC-79: ./gradlew compileJava BUILD SUCCESSFUL.
- ISC-80: runClient 23:43 — "Artifarts mod initializing", "Loaded 11 curio slots", "Dev joined the game", zero "Missing sound for event: artifarts" no log.
- ISC-81/83 (Anti): rg + fd por 13 tokens antigos em src/main/resources/ e tools/ = vazio; nenhum filename antigo.
- ISC-82 (Anti): colisão thunder↔hindenburg sem perda — 9 png + 9 models + 8 ogg contados.
- Advisor (Rule 2): consultado antes de done; flags resolvidos — 8/9 ogg é by-design (allthefartium agrega os 8 via sounds.json), sem loot/advancements, seat tag com 9 ids, resources coberto.

## Decisions — Ciclo 9

- 2026-06-12: Esquema final <base>_cushion / sound <base> / <base>.ogg / subtitles.artifarts.<base>. Bases: wet ninja squeaky thunder smg trumpet alarm hindenburg allthefartium.
- 2026-06-12: Backward-compat — rename de registry id QUEBRA cushions em mundos salvos (viram ar). Assumido aceitável: mod NÃO-RELEASED, só existe o mundo de dev. Sem MissingMappingsEvent. Se publicar depois, adicionar remap old→new.
- 2026-06-12: Escopo — Forge sinalizou que soundgen.ts/soundlab.ts (fora de src/) tinham nomes antigos; incluídos no rename pois "troca em tudo" os abrange e o SoundLab é usado pra iterar. auditions/ (gitignored, candidatos antigos) NÃO migrado — pastas com nome velho ficam órfãs mas inofensivas.

## Decisions — Ciclo 10

- 2026-06-12: hindenburg_cushion → booty_cushion (label "Booty Bomb"). Motivo: a textura final lê como bomba-cartoon, não dirigível. Rename de token único sem colisão (booty inexistia): git mv dos 3 assets + sed hindenburg→booty / HINDENBURG→BOOTY / "Hindenburg"→"Booty Bomb". Forge dispensado (E2, sem colisão, contexto todo em mãos). Compile SUCCESSFUL. Backward-compat: mesmo caso — mod não-released, mundo de dev only.

## Decisions — Ciclo 11

- 2026-06-13: Gatilho do som mudou de EQUIPAR (CurioChangeEvent) → SNEAK-PRESS, igual o Whoopee Cushion do Artifacts. Pesquisei a fonte real (ochotonida/artifacts, branch 1.21.1, mixin/attribute/flatulence/EntityMixin.java): hook em setShiftKeyDown na transição not→down, server-side, chance = atributo FLATULENCE (0.12 default), playSound com pitch 0.9+rand*0.2 + gameEvent FART.
- 2026-06-13: Implementação sem mixin — FartHandler escuta PlayerTickEvent.Post, detecta transição via player.isShiftKeyDown() vs flag em getPersistentData("artifarts:was_sneaking"), consulta CuriosApi.findCurios("seat"), toca o som do cushion equipado. Chance 0.20 (acima dos 0.12 do Artifacts; é mod de comédia). Removido EquipmentSoundHandler.
- 2026-06-13: gameEvent(FART) do Artifacts (vibração p/ sculk sensor) NÃO replicado — fora de escopo; só o som importa aqui.

## Decisions — Ciclo 12 (crafting recipes)

- 2026-06-13: Cada cushion tem 2 receitas shapeless: base + 1 item temático. Base = artifacts:whoopee_cushion (com Artifacts) OU leather+wind_charge (alternativa). Variantes Artifacts gateadas por neoforge:mod_loaded(artifacts) — sem o mod, não carregam (zero erro), só vale a alternativa.
- 2026-06-13: Itens temáticos — wet=water_bucket (balde volta via crafting remainder vanilla), ninja=phantom_membrane, squeaky=piston, thunder=lightning_rod, smg=repeater, trumpet=note_block (bell/goat_horn descartados: não-craftáveis), alarm=clock, booty=tnt.
- 2026-06-13: Allthefartium reescrita: shapeless dos 8 cushions, diamante REMOVIDO (era shaped 3x3+diamante).
- 2026-06-13: Verificação — "Loaded 1299 recipes" sem erro/warn de parse; 9 receitas nossas carregam no dev (8 alt + master), 8 Artifacts gateadas fora. Teste de craft in-game é do Abe; variantes Artifacts não testáveis no dev (sem o mod).

## Decisions — Ciclo 13 (limpeza + kit de publicação)

- 2026-06-13: Removida cruft stale: whoopee_original.png (placeholder não-usado), DESIGN.md (plano inicial obsoleto — dizia 1.21.2/Master Cushion/render na cabeça), docs/superpowers/plans/ (plano com nomes antigos), tools/soundgen.ts (redundante com soundlab.ts).
- 2026-06-13: neoforge.mods.toml — descrição atualizada pra refletir o real (sneak trigger, Allthefartium); declarada dependência OPCIONAL em artifacts. gradle.properties idem.
- 2026-06-13: Branding gerado via ImageMagick a partir das texturas reais (pixel-crisp, -filter point): icon.png 512×512 (allthefartium em gradiente roxo) + lineup.png 360×360 (grade 3×3 dos 9). Autêntico ao pixel art do mod, sem IA.
- 2026-06-13: Docs de publicação: LICENSE (MIT, © Abe), README.md (repo), PUBLISHING.md (textos prontos CurseForge/Modrinth, summary/descrição/deps obrigatórias=Curios opcionais=Artifacts, categorias, checklist). build SUCCESSFUL → Artifarts.jar 127k.

## Decisions — Ciclo 14 (4 passos pós-mod)

- 2026-06-13: #1 Crossover Artifacts testado — adicionado Artifacts 13.2.1 (Modrinth maven) como runtimeOnly (dev-only, fora do jar). runClient: 1299→1310 recipes sem erro de parse, 12 curio slots, `artifacts:whoopee_cushion` resolve → as 8 receitas gateadas ativam corretamente quando Artifacts presente. VERIFICADO.
- 2026-06-13: #3 GitHub — auto-mode classifier bloqueou repo PÚBLICO (aprovação vaga p/ ação irreversível, correto). Perguntei explicitamente; Abe escolheu PRIVADO. Criado github.com/abensur/artifarts (privado, branch main, push ok), topics minecraft/minecraft-mod/neoforge/curios. Scan de segurança pré-push limpo (sem key/paths/dados pessoais).
- 2026-06-13: #2 (testar jar em instância real) e #4 (publicar CurseForge/Modrinth) = handoff pro Abe — exigem launcher gráfico e contas/credenciais das plataformas. Tudo preparado: Artifarts.jar, icon.png, lineup.png, PUBLISHING.md.

## Decisions — Ciclo 15 (tooltip estilo Artifacts + atributo Flatulence)

- 2026-06-13: Replicar o tooltip do Whoopee Cushion do Artifacts: nome colorido, linha "Slot:" (auto do Curios), descrição cinza, "When equipped: +X Flatulence" (modifier renderizado pelo Curios). Auto-contido: atributo próprio artifarts:flatulence (não depende do Artifacts).
- 2026-06-13: Atributo FLATULENCE (RangedAttribute 0..1) anexado ao player via EntityAttributeModificationEvent. WhoopeeItem fornece modifier (Curios) por item. FartHandler passa a usar getAttributeValue(FLATULENCE) como chance (antes fixo 0.20) — número do tooltip = chance real, igual Artifacts.
- 2026-06-13: Valores por item (0.08–0.16): wet .12, ninja .08, squeaky .10, thunder .14, smg .16, trumpet .12, alarm .10, booty .16, allthefartium .16. Cor do nome: BLUE pros 8, LIGHT_PURPLE (raridade vanilla mais alta) pra allthefartium.

## Decisions — Ciclo 15 (cont.) — robustez do tooltip + comportamentos

- 2026-06-13: Forge usou getDefaultInstance()+CuriosApi.addModifier (só cobre criativo/getDefaultInstance; item CRAFTADO via new ItemStack não carregava o component → tooltip "When equipped" faltaria). Corrigido: modifier vira DEFAULT data component via Item.Properties().component(CuriosRegistry.CURIO_ATTRIBUTE_MODIFIERS.get(), ...) — vale em todo stack (craftado, criativo, /give). Removidos os overrides getDefaultInstance/getAttributeModifiers. Nota: CuriosRegistry é pacote common (interno) — não há acessor no api; aceitável pinado no Curios 9.5.1.
- 2026-06-13: Comportamentos adicionados (pedido do Abe): som ao equipar (EquipmentSoundHandler/CurioChangeEvent) + pum handheld no right-click (WhoopeeItem.use()); canEquipFromUse=false (equipar = arrastar). Verificado: compileJava OK, runClient 12 curio slots sem crash de registro. Tooltip/sons = confirmação visual in-game do Abe.

## Verification — Ciclo 15 (final, confirmado por Abe in-game)

- Tooltip: nome cyan (AQUA; allthefartium LIGHT_PURPLE), "Slot: Seat" (Curios auto), descrição cinza, ÚNICO "When equipped: +0.XX Flatulence" cinza+azul. Confirmado visualmente.
- Causa raiz do dourado/duplicado: Curios ClientEventHandler renderiza qualquer modifier de getAttributeModifiers em GOLD, ignorando showInTooltip. Resolvido removendo o atributo/modifier do Curios; FartHandler lê cushion.getFlatulence() direto; tooltip desenhado à mão em cinza.
- Comportamentos confirmados: pum no sneak (chance = flatulence), som ao equipar (CurioChangeEvent), pum handheld no right-click; equipar = arrastar (canEquipFromUse=false).
- Itens não-stackáveis (stacksTo 1), confirmado in-game.
- Curios.modifiers.seat + attribute.name.artifarts.flatulence + tooltip.artifarts.increases_flatulence no lang.
