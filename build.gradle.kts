plugins {
    id("java")
    id("net.neoforged.gradle.userdev") version "7.1.37"
}

base {
    archivesName.set(project.properties["mod_name"].toString())
}

// Java 21 toolchain configuration
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

minecraft {
    accessTransformers.file("src/main/resources/META-INF/accesstransformer.cfg")
}

runs {
    create("client") {
        modSource(project.sourceSets.getByName("main"))
        systemProperty("forge.logging.console.level", "info")
    }
    create("server") {
        modSource(project.sourceSets.getByName("main"))
        programArgument("--nogui")
    }
}

repositories {
    mavenLocal()
    mavenCentral()
    maven {
        name = "NeoForged"
        url = uri("https://maven.neoforged.net/releases")
    }
    maven {
        name = "Curios"
        url = uri("https://maven.theillusivec4.com/")
    }
    // Fallback repositories for Curios if primary is unavailable
    maven {
        name = "ModMaven"
        url = uri("https://modmaven.dev/")
    }
    maven {
        name = "CurseForge"
        url = uri("https://curse.maven.dev/")
    }
    maven {
        name = "Modrinth"
        url = uri("https://api.modrinth.com/maven")
    }
}

dependencies {
    implementation("net.neoforged:neoforge:${project.properties["neoforge_version"]}")

    // Curios API for custom equipment slots
    compileOnly("top.theillusivec4.curios:curios-neoforge:${project.properties["curios_version"]}")
    runtimeOnly("top.theillusivec4.curios:curios-neoforge:${project.properties["curios_version"]}")

    // Dev-only: Artifacts, to test the Whoopee Cushion crafting crossover in-game.
    // runtimeOnly so it is NOT bundled into the published jar.
    runtimeOnly("maven.modrinth:artifacts:13.2.1")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.release.set(21)
}
