---
title: "Cómo construí un MCP server desde cero para HTTP Toolkit"
subtitle: "El proceso de parchear la UI con un middleware en webpack dev-server, crear el puente con polling, y exponerlo como herramientas MCP."
date: "15 May 2026"
tag: "MCP"
readTime: "8 min lectura"
---

Cuando empecé a usar **Claude Code** para desarrollo, me di cuenta de que pasaba mucho tiempo alternando entre el terminal y HTTP Toolkit para depurar peticiones. La pregunta era obvia: ¿por qué no traer esa información directo al agente?

## El problema: HTTP Toolkit no expone una API

HTTP Toolkit es increíble para interceptar tráfico HTTP, pero está diseñado como una herramienta visual. No tiene API pública, no tiene CLI, no tiene forma de acceder a los datos capturados desde fuera de la UI.

Podría haber buscado otra herramienta. Pero tenía curiosidad: ¿qué tan difícil sería **parchear** HTTP Toolkit para exponerlo como MCP server?

> **Spoiler:** no fue trivial, pero tampoco imposible. El resultado son 7 tools que ahora uso a diario para depurar APIs sin salir del flujo con Claude.

## La solución: middleware + polling + MCP

La arquitectura final tiene tres partes:

1. **Middleware en webpack dev-server:** HTTP Toolkit usa webpack internamente. Inyecté un middleware que expone un endpoint `/api/exchanges` con los intercambios HTTP capturados.
2. **Polling desde el MCP server:** El servidor MCP hace polling cada 2 segundos al endpoint del middleware y mantiene un buffer de los últimos intercambios.
3. **7 tools MCP:** `get_recent_requests`, `get_request_details`, `filter_by_status`, `filter_by_method`, `search_body`, `clear_buffer`, `get_stats`.

### El middleware

Lo más delicado fue encontrar dónde inyectar el middleware sin romper la build de HTTP Toolkit. Después de varias horas leyendo su código, encontré el punto:

```javascript
// En el webpack.config.js de HTTP Toolkit UI
devServer: {
  setupMiddlewares: (middlewares, devServer) => {
    devServer.app.get('/api/exchanges', (req, res) => {
      res.json(capturedExchanges);
    });
    return middlewares;
  }
}
```

El truco es que `capturedExchanges` viene del store interno de Mobx que usa HTTP Toolkit. Tuve que exponerlo en el window y leerlo desde ahí.

### El polling

¿Por qué polling y no websockets? Simplicidad. Para un MCP server que corre localmente, polling cada 2 segundos es más que suficiente y evita complejidad innecesaria.

```javascript
async function pollExchanges() {
  try {
    const response = await fetch('http://localhost:8080/api/exchanges');
    const data = await response.json();
    buffer = data.slice(-100); // Últimos 100 intercambios
  } catch (e) {
    // HTTP Toolkit no está corriendo, ignorar
  }
}

setInterval(pollExchanges, 2000);
```

## Las tools

Definí 7 herramientas que cubren el 90% de lo que necesito al depurar:

- **get_recent_requests:** Lista los últimos N intercambios con método, URL, status y tiempo.
- **get_request_details:** Dado un ID, devuelve headers, body, timing completo.
- **filter_by_status:** Filtra por código de status (4xx, 5xx, específico).
- **filter_by_method:** Solo GETs, solo POSTs, etc.
- **search_body:** Busca texto en el body de request o response.
- **clear_buffer:** Limpia el buffer para empezar de cero.
- **get_stats:** Resumen: total de requests, distribución por status, endpoints más llamados.

## Lo que aprendí

Construir este MCP me enseñó varias cosas:

1. **No necesitas una API oficial.** Si puedes leer el código fuente, puedes encontrar cómo exponerlo.
2. **Polling está bien.** No todo necesita ser "real-time" con websockets. A veces simple es mejor.
3. **Los tests importan.** Escribí tests desde el principio y me salvaron de varios bugs tontos.
4. **Documentar el "por qué" es clave.** Cuando lo retomo después de semanas, el README me recuerda por qué tomé ciertas decisiones.

> El código está en [github.com/FernanApps/httptoolkit-mcp](https://github.com/FernanApps/httptoolkit-mcp). Si lo usas o tienes ideas para mejorarlo, escríbeme.
