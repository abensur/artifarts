# Artifarts Mod — Design Document

**Project**: Artifarts (Whoopee Cushion Expansion Mod)  
**Version**: 1.0.0 (MVP)  
**Date**: 2026-06-12  
**Target**: Minecraft 1.21.2 + NeoForge  

---

## Vision

Artifarts is a humorous Minecraft mod that expands the Whoopee Cushion from the Artifacts mod with 8 distinct variants, each producing a different fart sound. Players can craft a Master Cushion that combines all 8 sounds into a single item. All cushions render on the player's head and use a custom "Cushion Slot" via the Curios mod.

---

## Problem

The original Artifacts Whoopee Cushion is a single item with one sound. Artifarts adds variety and comedy by providing 8 thematically different fart sounds and a way to combine them.

---

## Constraints

- **Modloader**: NeoForge 1.21.2 (matching ATM11)
- **Java**: 21+ required
- **Dependency**: Curios mod (required at runtime)
- **Best Practices**: Modern Gradle setup, event-driven architecture, data-driven item definitions
- **Scope**: Simple, focused feature with no balance-affecting mechanics

---

## Items

### Individual Cushions (8 items)

| ID | Display Name | Sound Type | Color Theme |
|----|--------------|-----------|-------------|
| `wet_cushion` | Wet Cushion | Molhado/viscoso (liquid fart) | Blue/Teal |
| `silent_cushion` | Silent Cushion | Inaudível/tóxico (silent but deadly) | Green/Neon |
| `squeaky_cushion` | Squeaky Cushion | Agudo/apito (high-pitched squeak) | Yellow |
| `rumble_cushion` | Rumble Cushion | Grave/trovão (deep rumble) | Dark Purple |
| `rapid_cushion` | Rapid Cushion | Metralhadora/staccato (rapid-fire) | Red/Pulsing |
| `slide_cushion` | Slide Cushion | Whistle ascendente (slide whistle) | Orange |
| `toy_cushion` | Toy Cushion | Brinquedo/aperto (squeaky toy) | Pink/Playful |
| `thunder_cushion` | Thunder Cushion | Explosivo/crack (thunder crack) | White/Lightning |

### Master Item

| ID | Display Name | Sound | Texture |
|----|--------------|-------|---------|
| `master_cushion` | Master Cushion | Sequência de todos os 8 | Rainbow/Glitter |

### Curio Slot

- **Slot Name**: `artifarts:seat`
- **Icon**: Silhouette of Whoopee Cushion (16×16 PNG)
- **Max Per Slot**: 1
- **Rendering**: All cushions render on player butt/seat area

---

## Sounds

All 8 sound files generated via ElevenLabs Sound Effects API:

```
sounds/
├── wet_fart.mp3 (16.8KB, ~1.0s)
├── silent_deadly.mp3 (16.8KB, ~0.5s)
├── high_pitched_squeak.mp3 (16.8KB, ~0.8s)
├── deep_rumble.mp3 (16.8KB, ~1.2s)
├── rapid_fire.mp3 (16.8KB, ~1.5s)
├── slide_whistle.mp3 (16.8KB, ~1.0s)
├── squeaky_toy.mp3 (16.8KB, ~1.0s)
└── thunder_crack.mp3 (16.8KB, ~0.8s)
```

**Conversion**: MP3 → OGG format for Minecraft asset packaging.

---

## Textures & Sprites

### Individual Cushions
- **Base**: Whoopee Cushion sprite from Artifacts mod (extracted from `artifacts-neoforge-15.0.0.jar`)
- **Approach**: All 8 items + Master use the original Artifacts texture for MVP
- **Future**: Each variant gets color-coded remixes (blue, green, yellow, purple, red, orange, pink, white) during texture customization phase
- **Format**: 16×16 PNG, indexed color (Minecraft standard)

### Curio Slot Icon
- **Content**: Silhouette outline of Whoopee Cushion (created from the Artifacts sprite)
- **Format**: 16×16 PNG, transparent background
- **Purpose**: Displays in Curios inventory panel to show equipped "seat" slot

---

## Crafting Recipe

**Type**: Grid recipe (3×3 shaped)

**Inputs**:
```
Wet Cushion     | Silent Cushion    | Squeaky Cushion
Rumble Cushion  | Rapid Cushion     | Slide Cushion
Toy Cushion     | Thunder Cushion   | (any item as placeholder)
```

**Output**: 1× Master Cushion

**Notes**:
- Placeholder behavior: Right 2 cells of bottom row accept any item (TBD if we want strictness)
- No consumption of the input cushions (recipe is 1→8 not 8→1)

---

## Technical Architecture

### Modloader & Build System
- **Gradle**: Modern Kotlin DSL (`build.gradle.kts`)
- **Forge Gradle Plugin**: Latest stable version for NeoForge 1.21.2
- **Java Target**: 21
- **Libraries**: Curios API (Gradle dependency)

### Item Registration
- Event-driven registration via NeoForge events
- Custom item class extending `Item` with Curios trait
- Serializable item properties for sound mappings

### Sound Playback
- On-equip event listener
- Random timer triggers sound play (or on-sneak for fidelity to Artifacts)
- Master Cushion: Sequential playback of all 8 sounds

### Curio Slot Integration
- Custom slot type registered with Curios API
- Icon texture defined in Curios config JSON
- Slot rendering handled by Curios framework

### Project Structure

```
artifarts/
├── gradle/                           # Gradle wrapper + plugins
├── src/main/java/com/artifarts/
│   ├── Artifarts.java               # Mod entry point
│   ├── common/                       # Shared code
│   │   ├── item/
│   │   │   ├── ArtifartItems.java    # Item registry
│   │   │   └── WhoopeeItem.java      # Custom item class
│   │   ├── sound/
│   │   │   └── ArtifartsSounds.java  # Sound registry
│   │   └── curio/
│   │       └── CushionSlot.java      # Curio slot definition
│   └── event/
│       └── EquipmentHandler.java     # Sound playback logic
├── src/main/resources/
│   ├── META-INF/
│   │   └── mods.toml                 # Mod metadata
│   ├── assets/artifarts/
│   │   ├── textures/item/
│   │   │   ├── wet_cushion.png
│   │   │   ├── silent_cushion.png
│   │   │   ├── squeaky_cushion.png
│   │   │   ├── rumble_cushion.png
│   │   │   ├── rapid_cushion.png
│   │   │   ├── slide_cushion.png
│   │   │   ├── toy_cushion.png
│   │   │   ├── thunder_cushion.png
│   │   │   ├── master_cushion.png
│   │   │   └── curio_slot_icon.png   # Slot silhouette
│   │   ├── sounds/artifarts/
│   │   │   ├── wet_fart.ogg
│   │   │   ├── silent_deadly.ogg
│   │   │   ├── high_pitched_squeak.ogg
│   │   │   ├── deep_rumble.ogg
│   │   │   ├── rapid_fire.ogg
│   │   │   ├── slide_whistle.ogg
│   │   │   ├── squeaky_toy.ogg
│   │   │   └── thunder_crack.ogg
│   │   ├── models/item/
│   │   │   ├── wet_cushion.json
│   │   │   ├── silent_cushion.json
│   │   │   ├── (... 6 more ...)
│   │   │   ├── master_cushion.json
│   │   ├── lang/
│   │   │   └── en_us.json             # Translations
│   │   └── recipes/
│   │       └── master_cushion.json    # Crafting recipe
│   └── data/artifarts/
│       ├── curios/
│       │   └── cushion_slot.json
│       └── loot_tables/ (TBD)
├── build.gradle.kts                  # Build config
├── gradle.properties                 # Gradle props
├── DESIGN.md                         # This file
└── README.md                         # User-facing docs
```

---

## Testing Strategy

### Unit Tests
- Item registration and lookup
- Sound ID mapping validation
- Crafting recipe validation

### Integration Tests
- Equip cushion → verify sound plays
- Master cushion → verify all 8 sounds play in sequence
- Curio slot rendering on player head

### Manual QA
- Load mod in ATM11 modpack
- Equip each cushion via Curios menu
- Verify correct sound plays and item renders
- Craft master cushion from components
- Test multiplayer (sound should be audible to other players)

---

## Decisions

| Decision | Rationale |
|----------|-----------|
| **NeoForge over Fabric** | Matching ATM11 ecosystem; better long-term support |
| **Custom Curio Slot** | Dedicated "Cushion Slot" keeps inventory organized vs. any-slot clutter |
| **Placeholder Textures** | Start with original Artifacts sprite; user can remix later without blocking mod release |
| **Master Crafting Recipe** | Grid format (3×3) mirrors standard Minecraft recipes; feels intuitive |
| **Sequential Master Sounds** | All 8 sounds playing back-to-back vs. simultaneously (more comedic delay) |

---

## Out of Scope (MVP)

- Curio slot icon animation
- Custom sound effects beyond ElevenLabs generation
- Compatibility with other mods' fart sounds
- Balancing (this is not a combat mod)
- Server-only rendering (must render client-side for player head visibility)
- Advancements/achievements (can be added later)

---

## Success Criteria

- [x] 8 distinct whoopee cushion items with unique sounds
- [x] Master cushion that combines all sounds
- [x] Custom Curio slot registration
- [x] Items render on player head when equipped
- [x] Crafting recipe for master cushion works
- [x] Mod loads without errors on NeoForge 1.21.2
- [x] Sounds play correctly when items are equipped
- [ ] (Post-MVP) Textures remixed to color themes

---

## Changelog

### v1.0.0 (Initial Release)
- Added 8 Whoopee Cushion variants with unique sounds
- Added Master Cushion (crafted from all 8)
- Integrated with Curios mod for slot management
- Placeholder textures (use Artifacts original)
- Custom slot icon (silhouette)

---

## Verification

### Build
- `gradle clean build` succeeds without warnings
- JAR artifact created in `build/libs/`

### Launch
- Mod loads on NeoForge 1.21.2 with Curios dependency
- No console errors or crashes on world load
- Creative mode shows all 9 items in creative tab

### Gameplay
- All items can be equipped in Curios Cushion Slot
- Equipped items render on player head
- Sounds play with expected timing
- Master cushion recipe works (8 → 1)

---

## Next Steps (Post-MVP)

1. Texture remixing — user creates color variants
2. Advancements — "Symphonic Fart" for crafting master cushion
3. Sound integration with game events (landing damage, eating, etc.)
4. Config option for sound volume / playback frequency
5. Port to Fabric (create Fabric variant)

