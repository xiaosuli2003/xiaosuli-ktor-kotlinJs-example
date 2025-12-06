import kotlinx.browser.document
import kotlinx.browser.window
import org.w3c.dom.HTMLElement
import org.w3c.dom.events.Event
import org.w3c.dom.events.EventTarget
import org.w3c.dom.events.MouseEvent

@OptIn(ExperimentalJsExport::class)
@JsExport
fun errorJs() {
    val h1 = document.querySelector("h1") as HTMLElement
    h1.addEventListener("click") {
        window.alert("Error Html")
    }
}