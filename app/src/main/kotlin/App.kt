package cn.xiaosuli.app

import errorHtml
import helloHtml
import io.ktor.server.engine.*
import io.ktor.server.html.*
import io.ktor.server.http.content.staticResources
import io.ktor.server.netty.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(Netty, 8077) {
        routing {
            staticResources("/", "static")
            get("/error") {
                call.respondHtml {
                    errorHtml("500")
                }
            }
            get("/hello") {
                call.respondHtml {
                    helloHtml()
                }
            }
        }
    }.start(wait = true)
}
