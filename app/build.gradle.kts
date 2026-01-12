plugins {
    kotlin("jvm")
    application
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("mysql:mysql-connector-java:8.0.33")
    implementation("org.knowm.xchart:xchart:3.8.3")
    implementation("org.jfree:jfreechart:1.5.4")
}

application {
    mainClass.set("app.AppKt")
}

tasks.withType<Jar> {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.register<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>("fatJar") {
    archiveBaseName.set("MeteranApp")
    archiveClassifier.set("")
    archiveVersion.set("1.0")
    from(sourceSets.main.get().output)
    configurations = listOf(project.configurations.runtimeClasspath.get())
    manifest {
        attributes["Main-Class"] = "app.AppKt"
    }
}