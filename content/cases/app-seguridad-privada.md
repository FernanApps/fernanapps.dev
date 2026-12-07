## Contexto

Una empresa de seguridad privada necesitaba una app para que sus agentes y supervisores registren su trabajo en campo: asistencia, rondas, visitas, ocurrencias y alertas. La app debía funcionar en equipos Android de gama media, con la pantalla apagada y sin depender de que el usuario la tenga abierta.

## Mi rol

Desarrollé la app completa (315 commits, de agosto a octubre de 2026), dentro de un estudio de software. El backend (.NET + SQL Server) lo construyó otro desarrollador; la integración se coordinó con un contrato de API documentado y rondas de preguntas por escrito.

## Qué construí

- Marcación de asistencia con selfie, aceptada solo si el rostro está bien encuadrado, y detección de ubicación simulada.
- Rondas por código QR con GPS, visitas, control vehicular y ocurrencias con fotos y evidencias.
- Boletas, planilla, comunicados y notificaciones push por canales (FCM).
- Cargo y relevo de turno, y modos de solo alertas para centro de control, administrador y cliente.
- Botón de pánico.
- Auto-actualización de la APK desde GitHub Releases, publicada por CI.

## Decisiones técnicas

- **Cinco módulos nativos en Kotlin** (Expo Modules) para lo que React Native no resuelve bien:
  - seguimiento GPS en segundo plano con cola en disco y envío por lotes, con la cadencia definida por el servidor;
  - pánico por triple pulsación de volumen mediante AccessibilityService;
  - detección de rostro;
  - estampado de logo, fecha, hora y GPS sobre las fotos;
  - bloqueo de capturas de pantalla.
- Arquitectura por capas (core, domain, data, presentation) y un design system propio.
- Dependencias con versiones exactas y verificación de la cadena de suministro.
- Pruebas de campo en dispositivos reales, con un servidor auxiliar para simular GPS.

## Cómo lo trabajé

El proyecto se construyó con un flujo agéntico (Claude Code, documentación de sesión y planes por fase). Yo definí la arquitectura, descompuse el trabajo, revisé cada entrega y corregí al agente cuando el resultado parecía correcto pero no lo era, sobre todo en el comportamiento nativo en segundo plano.

## Stack

React Native 0.85 · Expo 56 · TypeScript estricto · Kotlin (Expo Modules) · expo-camera · expo-location · FCM · GitHub Actions
