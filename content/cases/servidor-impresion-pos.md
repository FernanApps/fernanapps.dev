## Contexto

Un punto de venta necesitaba imprimir tickets en una impresora térmica desde una tablet Android, recibiendo las ventas desde otro sistema.

## Mi rol

Proyecto freelance desarrollado entre junio y septiembre de 2026.

## Qué construí

- App para tablet que expone una **API HTTP embebida** (con CORS) y recibe las ventas.
- Impresión por ESC/POS con descubrimiento y consulta de estado de la impresora antes de imprimir.
- Historial de envíos y un simulador para probar sin impresora.
- Servicio en primer plano con watchdog y reinicio automático, para sobrevivir a las paradas del sistema.
- Versiones completa y de prueba (con caducidad), diseño del ticket con QR y rediseño para tablet.
- Documentación técnica de la API y manual de usuario.

## Stack

Kotlin 2.0 · Jetpack Compose (Material 3) · NanoHTTPD · ESC/POS · WorkManager · DataStore · ZXing · Coroutines
