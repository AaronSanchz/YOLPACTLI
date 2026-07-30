-- Migracion: agrega nombre y apellidos a la tabla usuario.
-- Necesaria porque el modelo Java (clase Persona) ya los usa.
-- Correr esto UNA VEZ, despues de haber creado la base con el script original.

USE yolpactli;

ALTER TABLE usuario
  ADD COLUMN nombre    VARCHAR(100) NOT NULL DEFAULT '' AFTER id_usuario,
  ADD COLUMN apellidos VARCHAR(100) NOT NULL DEFAULT '' AFTER nombre;

-- Si prefieren que sean opcionales en vez de obligatorios, quiten NOT NULL DEFAULT ''.
