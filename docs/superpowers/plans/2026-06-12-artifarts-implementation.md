# Artifarts Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use `superpowers:subagent-driven-development` (recommended) or `superpowers:executing-plans` to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a functional NeoForge 1.21.2 mod that adds 8 whoopee cushion variants + 1 master item, each with unique fart sounds, equippable in a custom "seat" Curio slot that renders on the player's butt.

**Architecture:** Modern NeoForge structure with event-driven item/sound registration, Curios integration for slot management, and a simple event handler that plays sounds when items are equipped. All items use the Artifacts whoopee cushion sprite as placeholder. Crafting recipe combines all 8 into the master cushion.

**Tech Stack:** NeoForge 1.21.2, Gradle Kotlin DSL, Curios API, Java 21

---

## File Structure

```
~/zdev/experiments/artifarts/
├── build.gradle.kts                                    # Gradle build config
├── gradle.properties                                   # Gradle properties
├── src/main/java/com/artifarts/
│   ├── Artifarts.java                                 # Mod entry point
│   ├── item/
│   │   ├── ArtifactsItems.java                        # Item registry
│   │   └── WhoopeeItem.java                           # Custom item class
│   ├── sound/
│   │   └── ArtifartsSounds.java                       # Sound registry
│   ├── curio/
│   │   └── SeatSlotHandler.java                       # Seat slot registration
│   └── event/
│       └── EquipmentSoundHandler.java                 # Sound playback on equip
├── src/main/resources/META-INF/
│   └── mods.toml                                      # Mod metadata
└── src/main/resources/assets/artifarts/
    ├── lang/
    │   └── en_us.json                                 # Item names & descriptions
    ├── models/item/
    │   ├── wet_cushion.json
    │   ├── silent_cushion.json
    │   ├── squeaky_cushion.json
    │   ├── rumble_cushion.json
    │   ├── rapid_cushion.json
    │   ├── slide_cushion.json
    │   ├── toy_cushion.json
    │   ├── thunder_cushion.json
    │   └── master_cushion.json
    ├── recipes/
    │   └── master_cushion.json                        # Crafting recipe
    ├── sounds.json                                    # Sound definitions
    └── sounds/artifarts/
        ├── wet_fart.ogg
        ├── silent_deadly.ogg
        ├── high_pitched_squeak.ogg
        ├── deep_rumble.ogg
        ├── rapid_fire.ogg
        ├── slide_whistle.ogg
        ├── squeaky_toy.ogg
        └── thunder_crack.ogg
```

---

## Tasks

### Task 1: Initialize Gradle Project

**Files:**
- Create: `build.gradle.kts`
- Create: `gradle.properties`
- Create: `gradle/wrapper/gradle-wrapper.jar` (via gradle wrapper)
- Create: `gradle/wrapper/gradle-wrapper.properties`
- Create: `gradlew` and `gradlew.bat`

**Context:** First-time NeoForge mod. Need to set up Gradle with NeoForge 1.21.2, Java 21, and Curios dependency.

- [ ] Step 1: Create gradle.properties
- [ ] Step 2: Create build.gradle.kts
- [ ] Step 3: Initialize Gradle wrapper
- [ ] Step 4: Verify Gradle setup
- [ ] Step 5: Commit

---

### Task 2: Create Mod Entry Point

**Files:**
- Create: `src/main/java/com/artifarts/Artifarts.java`
- Create: `src/main/resources/META-INF/mods.toml`

**Context:** Main mod class and metadata. This registers the mod and initializes deferred registers.

- [ ] Step 1: Create mods.toml
- [ ] Step 2: Create Artifarts.java
- [ ] Step 3: Commit

---

### Task 3: Register Items

**Files:**
- Create: `src/main/java/com/artifarts/item/ArtifactsItems.java`
- Create: `src/main/java/com/artifarts/item/WhoopeeItem.java`

**Context:** Custom item class that holds sound ID, and registry for all 9 items (8 variants + master).

- [ ] Step 1: Create WhoopeeItem.java
- [ ] Step 2: Create ArtifactsItems.java
- [ ] Step 3: Commit

---

### Task 4: Register Sounds

**Files:**
- Create: `src/main/java/com/artifarts/sound/ArtifartsSounds.java`
- Create: `src/main/resources/assets/artifarts/sounds.json`

**Context:** Sound registry and sounds.json definition. MP3s need conversion to OGG first.

- [ ] Step 1: Convert MP3s to OGG
- [ ] Step 2: Create sounds.json
- [ ] Step 3: Create ArtifartsSounds.java
- [ ] Step 4: Commit

---

### Task 5: Create Item Models and Textures

**Files:**
- Textures: Already in `src/main/resources/assets/artifarts/textures/item/` (whoopee_original.png copied to all 9 items)
- Create: 9 JSON files in `src/main/resources/assets/artifarts/models/item/`

**Context:** Item models link items to textures. All use whoopee_original.png as placeholder.

- [ ] Step 1: Create wet_cushion.json
- [ ] Step 2: Create remaining 8 item models
- [ ] Step 3: Verify textures exist
- [ ] Step 4: Commit

---

### Task 6: Create Language File

**Files:**
- Create: `src/main/resources/assets/artifarts/lang/en_us.json`

**Context:** Item names, descriptions, subtitles for sounds.

- [ ] Step 1: Create en_us.json
- [ ] Step 2: Commit

---

### Task 7: Create Crafting Recipe

**Files:**
- Create: `src/main/resources/data/artifarts/recipes/master_cushion.json`

**Context:** 3x3 grid recipe: 8 cushions + 1 diamond → master cushion.

- [ ] Step 1: Create master_cushion.json
- [ ] Step 2: Commit

---

### Task 8: Register Curio Seat Slot

**Files:**
- Create: `src/main/java/com/artifarts/curio/SeatSlotHandler.java`
- Create: `src/main/resources/data/artifarts/curios/seat.json`

**Context:** Custom Curio slot called "seat" for rendering on player butt.

- [ ] Step 1: Create SeatSlotHandler.java
- [ ] Step 2: Create seat.json
- [ ] Step 3: Register handler in Artifarts.java
- [ ] Step 4: Commit

---

### Task 9: Create Sound Playback Handler

**Files:**
- Create: `src/main/java/com/artifarts/event/EquipmentSoundHandler.java`

**Context:** Event handler that plays sounds when cushions are equipped. Master plays all 8 in sequence.

- [ ] Step 1: Create EquipmentSoundHandler.java
- [ ] Step 2: Commit

---

### Task 10: Build and Test Compilation

**Files:**
- No new files; compiling existing code

**Context:** Ensure all Java code compiles without errors.

- [ ] Step 1: Compile the mod
- [ ] Step 2: Check for compilation errors
- [ ] Step 3: Commit successful build

---

### Task 11: Test in Game

**Files:**
- No files; testing running mod

**Context:** Launch client with mod, verify items, sounds, equipping, crafting all work.

- [ ] Step 1: Launch client
- [ ] Step 2: Verify mod loads
- [ ] Step 3: Test items in creative
- [ ] Step 4: Test equipping in Curio slot
- [ ] Step 5: Test sound playback
- [ ] Step 6: Test master cushion crafting
- [ ] Step 7: Final commit

---

## Current State

- ✅ Design spec written: `DESIGN.md`
- ✅ Placeholder textures created: whoopee_original.png (all 9 items) + silhouette slot icon
- ✅ Sounds generated: 8 MP3s in `/tmp/artifarts_sounds/` (need OGG conversion)
- ❌ Gradle not initialized yet
- ❌ No Java code written
- ❌ No JSON configs written

---

## Success Criteria

- [ ] All 11 tasks complete
- [ ] Gradle builds successfully
- [ ] Mod loads on NeoForge 1.21.2 with Curios
- [ ] All 9 items visible in creative
- [ ] All items equippable in seat slot
- [ ] Sounds play when equipped
- [ ] Master cushion recipe works
- [ ] No console errors in-game

