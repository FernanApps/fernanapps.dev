## Contexto

Una empresa mexicana de refrigeración comercial necesitaba que sus técnicos leyeran en campo los datos de coolers y compresores conectados por Bluetooth, de distintos fabricantes, y los enviaran al backend.

## Mi rol

Desarrollé y mantuve la app Android entre noviembre de 2023 y noviembre de 2024, con más de 200 commits propios, hasta la versión 1.9.41.

## Qué construí

- Integración de varios SDKs BLE de fabricantes para escanear, activar e intercambiar datos con los equipos.
- Escaneos automáticos y manuales con WorkManager.
- Almacenamiento local de las lecturas pendientes y un SynchronizerWorker que las envía al backend cada hora.
- Apps de prueba previas para validar cada SDK y el manejo de permisos en tiempo de ejecución.

## Stack

Kotlin · Jetpack Compose · Hilt · Room · WorkManager · Retrofit · Bluetooth Low Energy
