plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.ktor)
}

group = "cn.xiaosuli"
version = "0.0.1"

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(project(":html"))
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.ktor.server.html.builder)
    implementation(libs.logback.classic)
}

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

val copyKotlinStdlibToStatic by tasks.registering(Sync::class) {
    // 确保先构建 HTML 项目
    dependsOn(project(":html").tasks.named("jsBrowserDistribution"))
    // 来源：html 项目的 distributions 目录
    from(project(":html").layout.buildDirectory.dir("compileSync/js/main/productionExecutable/kotlin/kotlin-kotlin-stdlib"))
    // 目标：Ktor 静态资源目录
    into(layout.projectDirectory.dir("src/main/resources/static/kotlin-kotlin-stdlib"))
    // 可选：只复制 JS 和 HTML（避免 .map 或其他临时文件）
    include("**/*.js", "**/*.mjs")
}

val copyJsToStatic by tasks.registering(Sync::class) {
    // 确保先构建 HTML 项目
    dependsOn(tasks.named("copyKotlinStdlibToStatic"))
    // 来源：html 项目的 distributions 目录
    from(project(":html").layout.buildDirectory.dir("compileSync/js/main/productionExecutable/kotlin/multi-demo-html"))
    // 目标：Ktor 静态资源目录
    into(layout.projectDirectory.dir("src/main/resources/static/js"))
    // 可选：只复制 JS 和 HTML（避免 .map 或其他临时文件）
    include("**/*.js", "**/*.mjs")
}


tasks.processResources {
    dependsOn(copyJsToStatic)
}
