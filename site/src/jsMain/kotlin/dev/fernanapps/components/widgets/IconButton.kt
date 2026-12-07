package dev.fernanapps.components.widgets

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px

@Composable
fun IconButton(onClick: () -> Unit, content: @Composable () -> Unit) {
    val palette = ColorMode.current.toSitePalette()
    Button(
        onClick = { onClick() },
        Modifier
            .padding(8.px)
            .borderRadius(50.percent)
            .backgroundColor(palette.surface)
            .color(palette.text)
    ) {
        content()
    }
}
