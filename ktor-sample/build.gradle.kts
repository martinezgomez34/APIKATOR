plugins {
    kotlin("jvm") version "2.1.0"
    // EL CAMBIO CLAVE: Usamos el plugin 3.0.1 que arregla el error de Gradle
    id("io.ktor.plugin") version "3.0.1" 
    id("org.jetbrains.kotlin.plugin.serialization") version "2.1.0"
}

group = "com.eduard034"
version = "0.0.1"

application {
    mainClass.set("io.ktor.server.netty.EngineMain")
}

repositories {
    mavenCentral()
}

dependencies {
    // Ktor 3.0.1
    implementation("io.ktor:ktor-server-core:3.0.1")
    implementation("io.ktor:ktor-server-netty:3.0.1")
    implementation("io.ktor:ktor-server-content-negotiation:3.0.1")
    implementation("io.ktor:ktor-serialization-kotlinx-json:3.0.1")
    implementation("io.ktor:ktor-server-config-yaml:3.0.1") // Para leer el yaml
    implementation("ch.qos.logback:logback-classic:1.4.14")

    // Exposed (Base de datos)
    implementation("org.jetbrains.exposed:exposed-core:0.56.0")
    implementation("org.jetbrains.exposed:exposed-jdbc:0.56.0")
    
    // Postgres
    implementation("org.postgresql:postgresql:42.7.2")
    implementation("com.zaxxer:HikariCP:5.1.0")

    // Corutinas
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
}