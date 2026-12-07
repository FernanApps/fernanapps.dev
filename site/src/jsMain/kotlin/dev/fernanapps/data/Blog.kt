package dev.fernanapps.data

import dev.fernanapps.content.SiteContent

data class BlogPost(
    val slug: String,
    val title: String,
    val excerpt: String,
    val date: String,
    val tag: String,
    val readTime: String
)

object Blog {
    val posts: List<BlogPost> get() = SiteContent.blogPosts
}
