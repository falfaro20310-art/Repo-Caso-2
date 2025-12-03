# Plataforma Académica - Versión Final

Proyecto completo listo para importar en NetBeans y ejecutar.

## Pasos rápidos

1. Importar como proyecto Maven (pom.xml incluido).
2. Crear la base de datos MySQL `plataforma_academica`.
3. Editar `src/main/resources/application.properties` con usuario y contraseña de MySQL.
4. Ejecutar la aplicación (Run). Abrir: http://localhost:78/login

## Datos iniciales
- DataInitializer crea roles: ADMIN, PROFESOR, ESTUDIANTE
- Usuario admin creado: admin@example.com / admin123 (contraseña encriptada)

## Notas
- CSRF está deshabilitado para simplificar la prueba.
- Asegúrate de cambiar configuraciones de seguridad para producción.
