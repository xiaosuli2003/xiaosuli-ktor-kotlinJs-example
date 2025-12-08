import kotlinx.html.*

fun HTML.helloHtml() {
    head {
        title { +"Hello" }
    }
    body {
        h1 { +"Hello Html" }
        script(type = "module") {
            unsafe {
                +"""
                    import {helloJs} from '/js/xiaosuli-auth-html/HelloJs.export.mjs';
                    helloJs();
                """.trimIndent()
            }
        }
    }
}