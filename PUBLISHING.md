# Publishing kit — Artifarts

Copy-paste-ready text and assets for CurseForge, Modrinth, and similar platforms.
Update the version/links before each release.

---

## Assets

| File | Use |
|------|-----|
| `icon.png` (512×512) | Project icon / logo (CurseForge & Modrinth both accept square PNG) |
| `lineup.png` (360×360) | Gallery image showing all nine cushions for the description |

---

## One-line summary (≤ 80 chars)

> Eight whoopee-cushion variants that fart when you sneak. One plays them all.

Alternates:
> A whoopee cushion for every occasion — sneak and let one rip.
> Comedic fart cushions with a custom Curios slot and an Artifacts crossover.

---

## Short description (CurseForge "Summary" / Modrinth "Summary")

> Artifarts adds eight comedic fart cushions you wear in a custom Curios slot. Each has a chance to go off every time you sneak — wet, silent-but-deadly, machine-gun, and more — plus the Allthefartium Cushion that plays them all.

---

## Full description (Markdown — works on both platforms)

```markdown
# Artifarts 💨

A loving parody of the **Artifacts** mod's Whoopee Cushion. Where Artifacts gives you *one* cushion with *one* fart, Artifarts gives you a whole wardrobe.

## How it works

Equip a cushion in the **Seat** slot (added through **Curios**). After that, every time you press sneak there's a chance you let one rip — same trigger as the original Whoopee Cushion, but each cushion has its own sound at a randomized pitch, so the comedy never gets stale.

## The lineup

| Cushion | What you hear |
|---------|---------------|
| **Wet One** | a wet, bubbly raspberry |
| **Silent but Deadly** | a faint, sneaky hiss |
| **Cheek Squeak** | a tiny high-pitched squeak |
| **Thunder from Down Under** | a deep, rolling rumble |
| **Machine Gun** | a rapid burst of toots |
| **Trouser Trumpet** | a brassy honking blat |
| **Alarm** | a wailing siren |
| **Booty Bomb** | a huge explosive boom |
| **Allthefartium Cushion** | randomly plays one of all eight |

## Crafting

Every cushion is a simple shapeless recipe — **a base plus one themed item**:

- **Base:** the Artifacts *Whoopee Cushion* (if you have Artifacts installed), **or** `Leather + Wind Charge` as a fallback that always works.
- **Themed item:** Wet One = Water Bucket (you keep the bucket) · Silent but Deadly = Phantom Membrane · Cheek Squeak = Piston · Thunder from Down Under = Lightning Rod · Machine Gun = Repeater · Trouser Trumpet = Note Block · Alarm = Clock · Booty Bomb = TNT.
- **Allthefartium Cushion:** all eight cushions together.

## Requirements

- **NeoForge** for Minecraft **1.21.1**
- **Curios API** (required — provides the equipment slot)
- **Artifacts** (optional — unlocks the Whoopee Cushion crafting variants)
```

---

## Dependencies (set these in the platform's dependency UI)

### Required
| Mod | Platform slug | Notes |
|-----|---------------|-------|
| NeoForge 21.1+ | (loader) | Minecraft 1.21.1 |
| Curios API | CurseForge: `curios` · Modrinth: `curios` | Provides the custom Seat slot — the mod will not function without it |

### Optional
| Mod | Platform slug | Notes |
|-----|---------------|-------|
| Artifacts | CurseForge: `artifacts` · Modrinth: `artifacts` | Enables crafting cushions from the Whoopee Cushion; without it, the `Leather + Wind Charge` recipes are used |

---

## Platform metadata

- **Minecraft versions:** 1.21.1
- **Mod loaders:** NeoForge
- **Environment:** Client and server (`side = BOTH`)
- **License:** MIT
- **Categories / tags:** Cosmetic, Equipment, Fun / Memes, Curios-compatible

### Suggested CurseForge categories
`Cosmetic` · `Armor, Tools, and Weapons` (for the wearable) · `Server Utility` (loads server-side)

### Suggested Modrinth tags
`decoration` · `equipment` · `social` · `utility`

---

## Pre-release checklist

- [ ] Bump `mod_version` in `gradle.properties` and the version in `neoforge.mods.toml`
- [ ] `./gradlew build` → grab the jar from `build/libs/`
- [ ] Test the jar in a real instance with Curios installed (and once more with Artifacts added)
- [ ] Upload `icon.png` as the project icon and `lineup.png` to the gallery
- [ ] Set the required (Curios) and optional (Artifacts) dependencies
- [ ] Tag the Minecraft version (1.21.1) and loader (NeoForge)
