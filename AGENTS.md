# AGENTS.md — fernanapps.dev

Instrucciones y convenciones del repositorio del portafolio construido con Kotlin/JS y Kobweb.

## Reglas del proyecto

### 1. No hardcodear
- Colores -> `theme/Colors.kt`
- Tipografía -> `theme/Typography.kt`
- Espaciado -> `theme/Spacing.kt`
- Etiquetas de UI -> `strings/Strings.kt`
- Rutas -> `routes/Routes.kt`
- Modelos -> `data/`
- Contenido personal -> `content/*.json` y `content/cases/*.md` (genera `content/SiteContent.kt` en build-time; no editar el archivo generado a mano)

### 2. Estructura de componentes
- `components/common/` — componentes compartidos (Animations, NeuralCanvas, RichTextView, SectionHeader, SplashScreen, TechIcons)
- `components/layouts/` — PageLayout, MarkdownLayout
- `components/sections/` — Hero, Marquee, Diferenciador, Projects, Experience, Certifications, Stack, About, Blog, Contacto, NavHeader, Footer
- `components/widgets/` — controles y bloques reutilizables (IconButton, CodeBlock)

### 3. Estilos limpios
- Modifiers como extension functions cuando se repiten
- Breakpoints centralizados
- Un componente principal por archivo

### 4. Código conciso
- Archivos cortos y enfocados
- Nombres descriptivos
- Parámetros con valores por defecto cuando corresponda

### 5. Performance
- SVG inline para iconos (`TechIcons.kt`)
- Lazy loading en imágenes

### 6. Contenido y blog
- Todo el contenido personalizable vive en `content/`: datos en `content/*.json`, casos de estudio en `content/cases/*.md`, artículos del blog en `content/blog/*.md` e imágenes en `content/images/` (referenciadas como `/images/...`)
- Recursos estáticos del sitio (`favicon.ico`, `robots.txt`, `sitemap.xml`, `CNAME`) en `site/src/jsMain/resources/public/`

### 7. Commits
- Mensajes cortos y directos (ej. `add Hero`, `fix nav`, `feat: ...`)
- Sin `Co-Authored-By` ni referencias a herramientas de IA

### 8. Sin emojis
- Nunca usar emojis en código, textos, documentación ni commits

## Comandos útiles

```bash
# Desarrollo local (http://localhost:8095)
cd site
kobweb run

# Exportar sitio estático para producción
cd site
kobweb export --layout static
```
