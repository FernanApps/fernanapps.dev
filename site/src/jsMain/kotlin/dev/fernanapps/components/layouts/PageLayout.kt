package dev.fernanapps.components.layouts

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.ColumnScope
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.PageContext
import com.varabyte.kobweb.core.data.getValue
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import kotlinx.browser.document
import dev.fernanapps.content.SiteContent
import dev.fernanapps.strings.Strings
import dev.fernanapps.components.common.NeuralCanvas
import dev.fernanapps.components.common.SplashScreen
import dev.fernanapps.components.sections.Footer
import dev.fernanapps.components.sections.NavHeader
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.Position
import org.jetbrains.compose.web.css.fr
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.Div

val PageContentStyle = CssStyle {
    base { Modifier.fillMaxSize() }
}

class PageLayoutData(val title: String)

@Composable
private fun AmbientGlow() {
    val palette = ColorMode.current.toSitePalette()
    Div(
        Modifier
            .position(Position.Fixed)
            .top(0.px)
            .left(0.px)
            .fillMaxWidth()
            .height(100.vh)
            .zIndex(-2)
            .opacity(0.04)
            .styleModifier {
                property("background", "linear-gradient(120deg, ${palette.accent} 0%, transparent 50%)")
                property("pointer-events", "none")
            }
            .toAttrs()
    )
}

@Composable
@Layout
fun PageLayout(ctx: PageContext, content: @Composable ColumnScope.() -> Unit) {
    val data = ctx.data.getValue<PageLayoutData>()
    LaunchedEffect(data.title) {
        document.title = "${SiteContent.profile.brand} - ${data.title}"
    }

    Box(
        Modifier
            .fillMaxWidth()
            .minHeight(100.vh)
            .gridTemplateRows { size(1.fr); size(minContent) },
        contentAlignment = Alignment.Center
    ) {
        SplashScreen()
        AmbientGlow()
        NeuralCanvas()
        Column(
            Modifier.fillMaxSize().gridRow(1),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            NavHeader()
            Column(
                PageContentStyle.toModifier(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                content()
            }
        }
        Footer(Modifier.fillMaxWidth().gridRow(2))
    }
}
