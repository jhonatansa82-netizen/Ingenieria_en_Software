# Sistema de Gestión de Biblioteca

### Objetivo del Proyecto
Automatizar, centralizar y optimizar los procesos operativos internos de una biblioteca física, facilitando el control de inventario y mejorando la experiencia de acceso a la lectura para la comunidad de usuarios.

### Problema que Resuelve
Sustituye el registro manual en hojas de cálculo o papel, el cual genera pérdida de información, falta de control en los tiempos de devolución, nula visibilidad del stock real de libros y dificultades para identificar de forma inmediata a los usuarios penalizados o con deudas pendientes.

### Funcionalidades Principales
* **Autenticación Segura (Módulo de Acceso):** Inicio de sesión diferenciado para Socios y Administradores.
* **Gestión de Catálogo (Módulo de Inventario):** Alta, baja, modificación y consulta en tiempo real de títulos, autores y disponibilidad de ejemplares.
* **Administración de Préstamos y Devoluciones:** Registro automatizado de salidas físicas con cálculo dinámico de fechas límite de entrega.
* **Control Automatizado de Sanciones:** Bloqueo preventivo de solicitudes a usuarios con multas vigentes o devoluciones retrasadas.

### Arquitectura Seleccionada
El sistema implementa un estilo arquitectónico **Cliente-Servidor basado en el patrón MVC (Modelo-Vista-Controlador)** con una separación estricta de responsabilidades entre el Frontend y el Backend.

### Organización Técnica (Frontend vs. Backend)
* **Frontend (Capa de Presentación / Cliente):** Desarrollado con tecnologías web estándar (HTML5, CSS3, JavaScript/React). Su única responsabilidad es renderizar las interfaces gráficas (catálogo, login, formularios) y capturar las acciones del usuario.
* **Backend (Capa de Lógica y Datos / Servidor):** Implementado en un entorno de servidor (Node.js/Python). Alberga las reglas de negocio (controladores) y se encarga de procesar las peticiones, verificar las penalizaciones y persistir los cambios en una **Base de Datos Relacional SQL**.
* **Mecanismo de Comunicación:** Ambas capas se comunican de forma asíncrona mediante un canal seguro utilizando peticiones **HTTP/REST (formato JSON)** y rutas protegidas por tokens de sesión (JWT).

### Herramientas Utilizadas
* **Modelado de Software:** Visual Paradigm Online (UML).
* **Gestión y Control Ágil:** GitHub Projects (Tablero Kanban) y GitHub Issues.
* **Documentación y Versionado:** Git y GitHub.

### Estado Actual del Proyecto
**Fase de Inicialización, Modelado y Arquitectura Concluida.** Repositorio estructurado y planificado en 10 tareas técnicas base, listos para arrancar con el desarrollo del código limpio.
