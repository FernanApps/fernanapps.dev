## Contexto

Una empresa en Colombia necesitaba registrar usuarios desde el móvil de forma más natural que un formulario largo: conversando con una IA, por texto o por voz.

## Mi rol

Trabajo en un equipo de 3 personas (diciembre de 2025 a enero de 2026). Hice cerca de la mitad del desarrollo (72 de 150 commits), en la app y en el backend.

## Qué construí

- Estructura base del backend y de la app: plataformas, i18n, logger, temas y pantalla de permisos.
- Chat con entrada multimodal: cámara, micrófono, grabación de voz y transcripción.
- Llamadas con **ElevenLabs Conversational AI** que prellenan el formulario, incluido un parche al SDK de Flutter y el mapeo de campos.
- Proveedor de IA configurable (Gemini u OpenAI) mediante una factoría.
- Autenticación por SMS con autollenado, rate limiting y validadores por campo centralizados en el backend.
- Guardado del progreso en tiempo real e integración con una API externa, con scraping como respaldo.
- Docker con base de datos y datos iniciales, firma de release Android y despliegue en AWS.

## Stack

Flutter (Riverpod, go_router, Dio, Freezed) · NestJS 11 · Prisma · PostgreSQL · ElevenLabs · Gemini · OpenAI · Docker · AWS
