plugins {
    id("java")
    id("net.neoforged.gradle.userdev") version "7.0.106"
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
}

dependencies {
    implementation("net.neoforged:neoforge:${project.properties["neoforge_version"]}")

    // Curios API for custom equipment slots
    implementation("top.theillusivec4.curios:curios-neoforge:${project.properties["curios_version"]}")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.release.set(21)
}
