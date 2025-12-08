plugins {
    alias(libs.plugins.kotlinMultiplatform)
}


kotlin {
    jvm()

    js(IR) {
        // 选择编译目标（浏览器/Node.js）
        browser()
        /*browser {
            webpackTask {
                enabled = false
            }
            testTask {
                enabled = false
            }
            @OptIn(ExperimentalDistributionDsl::class)
            distribution {
                val outputFile = rootDir.resolve("app/src/main/resources/static/js22")
                outputDirectory.set(outputFile)
            }
        }*/

        binaries.executable()
        compilerOptions {
            target = "es2015"
            // TODO: 禁用编译器的代码合并，强制按文件输出
            freeCompilerArgs = listOf("-Xir-per-file")
        }
    }

    sourceSets {
        jvmMain.dependencies {
            implementation(libs.kotlinx.html.jvm)
        }
        jsMain.dependencies {
            implementation(libs.kotlinx.browser)
        }
    }
}

// 禁用 NPM 相关任务
/*tasks.withType<KotlinNpmInstallTask> {
    enabled = false
}
tasks.withType<KotlinNpmCachesSetup> {
    enabled = false
}
tasks.withType<KotlinPackageJsonTask> {
    enabled = false
}
tasks.withType<RootPackageJsonTask> {
    enabled = false
}*/
// 禁用 Yarn 相关任务
/*
tasks.withType<YarnLockCopyTask> {
    enabled = false
}
tasks.withType<YarnLockStoreTask> {
    enabled = false
}
tasks.withType<YarnLockUpgradeTask> {
    enabled = false
}
tasks.withType<YarnSetupTask> {
    enabled = false
}*/
