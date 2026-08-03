# YOLPACTLI - Backend

Plataforma de bienestar estudiantil. Proyecto en Java (POO puro) + MySQL.

## Requisitos

- JDK 17+
- Maven
- MySQL 8+

## Cómo correrlo

1. **Sin base de datos (solo el menú, para probar rápido):**
   ```bash
   mvn compile
   mvn exec:java -Dexec.mainClass="com.yolpactli.Main"
   ```
   `Main.java` usa listas en memoria, así que el menú funciona sin conectar a MySQL.

2. **Con base de datos real:**
   - Corre `sql/yolpactli.sql` (el script original) en tu MySQL.
   - Corre `sql/migracion_nombre_apellidos.sql` (agrega columnas que el modelo necesita).
   - Ajusta usuario/password en `util/Constantes.java`.
   - Usa las clases de `dao/` (`AlumnoDAO`, `RegistroEmocionalDAO`, etc.) desde el Main o donde gusten,
     en vez de las listas en memoria.

## Estructura

```
src/main/java/com/yolpactli/
├── Main.java          <- menu de consola
├── modelo/             <- 19 clases + enums (POO)
├── interfaces/         <- Autenticable, CRUD<T>
├── dao/                 <- acceso a MySQL (17 DAO)
├── conexion/            <- ConexionBD
├── util/                <- Validador, Fechas, Constantes
└── excepciones/         <- excepciones personalizadas
sql/                      <- scripts de base de datos
```

## Subir a GitHub

```bash
cd yolpactli-backend
git init
git add .
git commit -m "Proyecto YOLPACTLI: modelo, DAO, menu de consola"
git branch -M main
git remote add origin https://github.com/<usuario-o-equipo>/yolpactli.git
git push -u origin main
```

Agreguen a todos los integrantes del equipo como colaboradores del repositorio
(Settings → Collaborators) para que quede registrado quién participó.

## Integrantes del equipo

- (completar antes de entregar)
