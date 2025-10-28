plugins {
    java
    id("org.springframework.boot") version "3.5.5"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "be.kdg.sa"
version = "0.0.1-SNAPSHOT"
description = "backend"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-amqp")
    compileOnly("org.projectlombok:lombok")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    annotationProcessor("org.projectlombok:lombok")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("org.jmolecules:jmolecules-ddd:1.8.0")
    testImplementation ("org.springframework.amqp:spring-rabbit-test")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("org.postgresql:postgresql")
    implementation("me.paulschwarz:spring-dotenv:4.0.0")
    }

tasks.withType<Test> {
    useJUnitPlatform()
}

//val webAppDir = "./src/main/resources/static"
//
//tasks.register<Copy>("installWebApp"){
//    group="build"
//    dependsOn(":frontend:build")
//    from("../frontend/dist")
//    into(webAppDir)
//}
//
//tasks.processResources{
//    dependsOn("installWebApp")
//}
//
//tasks.register<Delete>("cleanWebApp"){
//    group="build"
//    description="Cleans the web app from resource/static"
//    delete(webAppDir)
//}
//
//tasks.clean {
//    dependsOn("cleanWebApp")
//}