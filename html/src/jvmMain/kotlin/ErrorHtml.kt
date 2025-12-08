import kotlinx.html.*

fun HTML.errorHtml(error: String) {
    head {
        title { +"Error" }
    }
    body {
        h1 { +"$error Error Html" }
        script(type = "module") {
            unsafe {
                +"""
                    import {errorJs} from '/js/xiaosuli-auth-html/ErrorJs.export.mjs';
                    errorJs();
                """.trimIndent()
            }
        }
    }
}