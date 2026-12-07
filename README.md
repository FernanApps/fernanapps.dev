# fernanapps.dev — Portafolio en Kobweb

Portafolio personal construido con [Kobweb](https://github.com/varabyte/kobweb) (Kotlin/JS + Compose HTML).
Diseño oscuro con acento lima, animaciones de entrada, canvas neural de fondo y blog en Markdown.

**Todo el contenido vive en archivos JSON y Markdown** — puedes hacer fork y hacerlo tuyo sin tocar
código Kotlin.

## Personalizar (lo que vas a editar)

```
content/
  theme.json       ← color de acento, paleta base y tipografías (Google Fonts)
  profile.json     ← tu identidad, redes, hero, "sobre mí", stats, contacto, footer
  projects.json    ← tus proyectos (casos de estudio y open source)
  cases/<id>.md    ← caso de estudio de un proyecto sin repo público (opcional)
  experience.json  ← tu experiencia laboral (línea de tiempo)
  certs.json       ← tus certificaciones
  stack.json       ← tu stack, agrupado por categorías
  blog/<Post>.md   ← artículos del blog en Markdown con frontmatter
  images/          ← imágenes para casos y blog (en Markdown: /images/...)
```

Al compilar, Gradle lee `content/`, genera código Kotlin tipado (`SiteContent`) y copia los artículos
e imágenes al sitio. Como es build-time, **todo el contenido queda dentro del HTML exportado** (bueno
para SEO y para compartir enlaces). Editas en `content/` → recompilas → listo.

### `theme.json`

Colores y tipografías del sitio (incluye el color de acento del canvas neural y el link de Google Fonts):

```json
{
  "colors": {
    "accent": "#C6FD0E",
    "bg": "#0A0A0A",
    "surface": "#141414",
    "surfaceHover": "#1A1A1A",
    "border": "#2A2A2A",
    "text": "#F0F0EC",
    "textSecondary": "#9A9B95",
    "textDim": "#6B6C66"
  },
  "fonts": {
    "display": "Space Grotesk",
    "mono": "JetBrains Mono",
    "body": "Inter",
    "googleFontsUrl": "https://fonts.googleapis.com/css2?family=..."
  }
}
```

### `profile.json`

Identidad y textos del sitio. Campos principales:

| Campo | Qué es |
|-------|--------|
| `name`, `brand`, `role`, `logo` | Identidad. `logo` es el texto del logo (ej. `"FA"`). |
| `description` | Meta description del sitio (Google y vista previa al compartir). |
| `splash` | Texto del splash inicial (`top` / `bottom`). |
| `social` | `github`, `linkedin`, `email` (sin `mailto:`). |
| `hero` | Titular, subtítulo y textos de los botones. |
| `marquee` | Lista de tecnologías de la cinta bajo el hero. |
| `stats` | Las dos cards de "Lo que me diferencia". |
| `about` | Bio (párrafos) y cards de ubicación/idiomas/disponibilidad. |
| `contact`, `footer` | Textos de la sección de contacto y del pie. |

**Negritas dentro de un párrafo:** los textos con resaltado parcial son listas de fragmentos.
Cada fragmento es `{ "t": "texto" }`, y puedes marcar `"accent": true` (color de acento) o
`"strong": true` (color principal en negrita):

```json
"lead": [
  { "t": "Soy " },
  { "t": "Tu Nombre", "accent": true },
  { "t": ", desarrollador desde tu ciudad." }
]
```

### `projects.json`

Lista de proyectos. `group` es `"case"` (caso de estudio) u `"oss"` (open source, por defecto).
`badge`, `github` y `demo` son opcionales:

```json
{
  "id": "mi-proyecto",
  "group": "oss",
  "title": "Mi proyecto",
  "description": "Qué hace y por qué importa.",
  "tags": ["Kotlin", "MCP"],
  "badge": "Desde cero",
  "github": "https://github.com/tu-usuario/mi-proyecto"
}
```

- Con `github`, la card abre una página que muestra el README del repo.
- Si existe `content/cases/<id>.md`, la card abre ese caso de estudio (útil para proyectos de
  clientes cuyo código es privado). Las imágenes van en `content/images/` y se enlazan
  como `/images/...`.

### `experience.json` y `certs.json`

```json
[{ "role": "Desarrollador Android", "company": "Empresa", "period": "2024 – 2026",
   "summary": "Una línea.", "highlights": ["Logro 1", "Logro 2"], "tags": ["Kotlin"] }]
```

```json
[{ "title": "Curso", "issuer": "Academia", "date": "mar. 2026",
   "detail": "Qué cubre.", "url": "https://link-de-verificacion" }]
```

`date`, `detail` y `url` son opcionales (pueden ser `null`). Si `certs.json` está vacío, la sección no se muestra.

### `stack.json`

Categorías con items. `icon` es una **clave** que se resuelve a un SVG en
`components/common/TechIcons.kt`. `highlight: true` resalta el item en verde.

```json
{
  "title": "Mobile",
  "items": [
    { "name": "Kotlin", "icon": "kotlin" },
    { "name": "Claude Code", "icon": "claude", "highlight": true }
  ]
}
```

Iconos disponibles: `kotlin`, `compose`, `flutter`, `room`, `angular`, `csharp`, `sqlserver`,
`typescript`, `react`, `nodejs`, `nextjs`, `postgresql`, `supabase`, `firebase`, `bluetooth`,
`claude`, `mcp`, `hooks`, `prompt`, `terminal`. Para agregar uno, añade el SVG a
`TechIcons.kt` y regístralo en el mapa `byKey`.

### Blog

Cada artículo es un `.md` en `content/blog/` (nombre en PascalCase, ej. `MiArticulo.md`), con
frontmatter:

```markdown
---
title: "Título del artículo"
subtitle: "Bajada opcional."
date: "15 May 2026"
tag: "MCP"
readTime: "8 min lectura"
---

Contenido en **Markdown** normal. Los bloques de código salen con resaltado
de sintaxis y botón de copiar.
```

La ruta se genera a partir del nombre del archivo (`MiArticulo.md` → `/blog/mi-articulo`).

## Correr en local

```bash
cd site
kobweb run
```

Abre [http://localhost:8095](http://localhost:8095). Al editar los JSON o el código, Kobweb
recompila y recarga solo.

> Nota: cambios en `content/*.json` requieren recompilación (se leen en build-time).

## Exportar (producción)

```bash
kobweb export --layout static
kobweb run --env prod --layout static   # para probar el resultado
```

Genera un sitio estático compatible con GitHub Pages, Netlify, Firebase, etc.

## Estructura del código

- `content/` — **datos del sitio** (lo que personalizas).
- `site/src/jsMain/kotlin/dev/fernanapps/`
  - `data/` — modelos (`Project`, `StackItem`, `Profile`, `TextRun`…).
  - `content/SiteContent.kt` — **generado** desde los JSON (no editar a mano).
  - `theme/` — colores, tipografía y espaciados (`Colors.kt`, `Typography.kt`, `Spacing.kt`).
  - `strings/Strings.kt` — solo etiquetas de UI (nav, "Copiar", números de sección).
  - `components/` — secciones (`Hero`, `Stack`, `Blog`…), layouts y widgets reutilizables.
- `site/build.gradle.kts` — configuración y la tarea `generateSiteContent`.

## Licencia

Código bajo licencia MIT. El contenido personal (`content/`, artículos e imágenes) es del autor; si haces fork, reemplázalo por el tuyo. Ver [LICENSE](LICENSE).
