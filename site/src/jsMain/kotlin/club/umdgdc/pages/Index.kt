package club.umdgdc.pages

import androidx.compose.runtime.Composable
import club.umdgdc.components.layouts.PageLayoutData
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorPalettes
import org.jetbrains.compose.web.dom.Text

@InitRoute //makes sure this is run before the page is rendered
fun initHomePage(ctx: InitRouteContext) {
   ctx.data.add(PageLayoutData("Home"))
}

@Page //marks this as a new html page
@Layout(".components.layouts.PageLayout") // okay so this links to the .kt file it is talking about. it sets up a baseplate for the website. we can add this @layout to other kotlin @pages to setup the default cobweb, main area, and footer for every website using this annotation
@Composable
fun HomePage() {
   val ctx = rememberPageContext()
   Column {
      Box {
         Row {
            Button(onClick = { ctx.router.tryRoutingTo("/about") },
               colorPalette = ColorPalettes.Blue) { //button content starts after this
               Text("About Us")
            }
            Button(onClick = { ctx.router.tryRoutingTo("/about") },
               colorPalette = ColorPalettes.Blue) { //button content starts after this
               Text("Resources")
            }
            Button(onClick = { ctx.router.tryRoutingTo("/about") },
               colorPalette = ColorPalettes.Blue) { //button content starts after this
               Text("Calandar")
            }
            Button(onClick = { ctx.router.tryRoutingTo("/about") },
               colorPalette = ColorPalettes.Blue) { //button content starts after this
               Text("Hall of Games")
            }
            Button(onClick = { ctx.router.tryRoutingTo("/about") },
               colorPalette = ColorPalettes.Blue) { //button content starts after this
               Text("Join")
            }
         }
      }
      Box {
         Row {
            Column {
               SpanText("Meet the Officers")
               SpanText(" ALL OF THEM HERE YAYYY")
            }
            Box {
               SpanText("information about the officer")
            }
         }
      }
      Box {
         Row {
            SpanText("calandar")
            SpanText("meeting information")
         }
      }
   }
}
