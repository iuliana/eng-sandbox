plugins {
    java
   jacoco
}

version = "1.0-SNAPSHOT"
group = "org.eng"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(27))
    }
}

dependencies {
    implementation("org.slf4j:slf4j-api:2.1.0-alpha1")
    implementation("ch.qos.logback:logback-classic:1.6.8")
    testImplementation(platform("org.junit:junit-bom:6.2.0-M1"))  // versions for all JUnit artifacts
    testImplementation("org.junit.jupiter:junit-jupiter") // API + params + engine
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")     // required by Gradle 9
}

// Do not generate reports for individual projects
tasks.jacocoTestReport {
    enabled = false
}

tasks.test {
    useJUnitPlatform()                                                // run tests on the JUnit Platform
}
