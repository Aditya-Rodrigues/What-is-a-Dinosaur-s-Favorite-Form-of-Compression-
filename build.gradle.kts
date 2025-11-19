plugins {
    id("java")
    application
}

repositories {
    mavenCentral()
}

application {
    mainClass.set("huffman.Main")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}