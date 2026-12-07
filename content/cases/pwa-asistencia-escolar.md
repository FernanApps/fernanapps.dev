## Contexto

Una institución educativa necesitaba tomar asistencia de 800 a 2000 alumnos escaneando el QR del carnet, incluso con mala conexión.

## Mi rol

Proyecto freelance construido desde cero en 3 días (junio de 2026), a partir de un documento de requerimientos y un diseño en Figma.

## Qué construí

- Login con Google, habilitado solo con la app instalada como PWA.
- Escaneo continuo con anti-rebote, sonido y vibración; presente o tardanza según la hora límite de cada turno.
- Importación del padrón desde Excel o CSV con validación por fila.
- Carnets imprimibles y consulta de asistencias con ausentes calculados, justificaciones y exportación.

## Decisiones técnicas

- **QR con token firmado con Ed25519:** se firma en el servidor y se verifica sin conexión en el cliente, con pruebas de casos válidos y adulterados.
- **Offline-first:** cada escaneo entra primero en una cola de IndexedDB y se sincroniza sin duplicados.
- Arquitectura por features con un repositorio por entidad; seguridad a nivel de fila (RLS) en Supabase.
- Desarrollado con un flujo agéntico, usando los MCP de Figma y Supabase para leer el diseño y aplicar migraciones.

## Stack

Next.js 15 · React 19 · TypeScript · Tailwind · Supabase (PostgreSQL, RLS, Google OAuth) · Serwist (PWA) · IndexedDB
