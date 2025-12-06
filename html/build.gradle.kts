plugins {
    alias(libs.plugins.kotlinMultiplatform)
}


kotlin {
    jvm()

    js(IR) {
        // 选择编译目标（浏览器/Node.js）
        browser {
            webpackTask {
                enabled = false
            }
            /*@OptIn(ExperimentalDistributionDsl::class)
            distribution {
                val outputFile = rootDir.resolve("app/src/main/resources/static/js22")
                outputDirectory.set(outputFile)
            }*/
        }

        binaries.executable()

        compilerOptions {
            target = "es2015"
            // 关键：禁用编译器的代码合并，强制按文件输出
            freeCompilerArgs = listOf("-Xir-per-file")
        }
    }

    sourceSets {
        jvmMain.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-html-jvm:0.12.0")
        }
        jsMain.dependencies {
            implementation("org.jetbrains.kotlinx:kotlinx-browser:0.5.0")
        }
    }
}