package dev.fernanapps.components.sections

import dev.fernanapps.theme.Colors
import dev.fernanapps.theme.Typography
import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextTransform
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.foundation.layout.Spacer
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.navigation.UndecoratedLinkVariant
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.hover
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import dev.fernanapps.components.common.SectionHeader
import dev.fernanapps.data.Blog
import dev.fernanapps.data.BlogPost
import dev.fernanapps.strings.Strings
import dev.fernanapps.theme.Spacing
import dev.fernanapps.toSitePalette
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div

val BlogSectionStyle = CssStyle {
    base {
        Modifier
            .fillMaxWidth()
            .padding(topBottom = Spacing.section, leftRight = Spacing.sectionSideMobile)
            .maxWidth(Spacing.contentMaxWidth)
            .borderTop(1.px, LineStyle.Solid, colorMode.toSitePalette().border)
    }
    Breakpoint.MD {
        Modifier.padding(topBottom = Spacing.section, leftRight = Spacing.sectionSide)
    }
}

val BlogCardStyle = CssStyle {
    base {
        Modifier
            .padding(28.px)
            .borderRadius(4.px)
            .styleModifier { property("background", Colors.Gradients.card160) }
            .border(1.px, LineStyle.Solid, Colors.cardBorder)
            .display(DisplayStyle.Flex)
            .flexDirection(FlexDirection.Column)
            .cursor(Cursor.Pointer)
            .transition(Transition.of("border-color", 0.3.s), Transition.of("transform", 0.3.s))
    }
    hover {
        Modifier
            .border(1.px, LineStyle.Solid, colorMode.toSitePalette().accent)
            .translateY((-2).px)
    }
    cssRule(":hover .blog-arrow") {
        Modifier
            .translateX(4.px)
            .color(colorMode.toSitePalette().accent)
    }
}

@Composable
fun BlogCard(post: BlogPost) {
    val palette = ColorMode.current.toSitePalette()

    Link("/blog/${post.slug}", variant = UndecoratedLinkVariant) {
        Column(BlogCardStyle.toModifier().fillMaxWidth().height(100.percent)) {
            Row(
                Modifier.gap(12.px).margin(bottom = 16.px),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    post.date,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.72.cssRem)
                        .color(palette.textDim)
                )
                Box(
                    Modifier
                        .backgroundColor(palette.accentDim)
                        .padding(leftRight = 8.px, topBottom = 3.px)
                        .borderRadius(2.px)
                ) {
                    SpanText(
                        post.tag,
                        Modifier
                            .fontFamily(Typography.mono, "monospace")
                            .fontSize(0.65.cssRem)
                            .color(palette.accent)
                            .textTransform(TextTransform.Uppercase)
                            .letterSpacing(1.px)
                    )
                }
            }

            SpanText(
                post.title,
                Modifier
                    .fontFamily(Typography.display, "sans-serif")
                    .fontSize(1.15.cssRem)
                    .fontWeight(FontWeight.Bold)
                    .lineHeight(1.3)
                    .color(palette.text)
                    .margin(bottom = 12.px)
            )

            SpanText(
                post.excerpt,
                Modifier
                    .fontSize(0.9.cssRem)
                    .lineHeight(1.6)
                    .color(palette.textSecondary)
                    .flexGrow(1)
                    .margin(bottom = 20.px)
            )

            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 16.px)
                    .borderTop(1.px, LineStyle.Solid, palette.border),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SpanText(
                    post.readTime,
                    Modifier
                        .fontFamily(Typography.mono, "monospace")
                        .fontSize(0.72.cssRem)
                        .color(palette.textDim)
                )
                Spacer()
                SpanText(
                    Strings.Article.arrow,
                    Modifier
                        .classNames("blog-arrow")
                        .fontSize(1.2.cssRem)
                        .color(palette.textDim)
                        .transition(Transition.of("transform", 0.2.s), Transition.of("color", 0.2.s))
                )
            }
        }
    }
}

@Composable
fun BlogSection() {
    val palette = ColorMode.current.toSitePalette()

    Column(BlogSectionStyle.toModifier().id("blog").gap(64.px)) {
        SectionHeader(Strings.Sections.blogNumber, Strings.Sections.blogTitle, Strings.Sections.blogSubtitle, Modifier.margin(bottom = 0.px))

        Div(
            Modifier
                .fillMaxWidth()
                .display(DisplayStyle.Grid)
                .gridTemplateColumns { repeat(autoFit) { minmax(280.px, 1.fr) } }
                .gap(24.px)
                .toAttrs()
        ) {
            Blog.posts.forEach { post ->
                BlogCard(post)
            }
        }
    }
}
