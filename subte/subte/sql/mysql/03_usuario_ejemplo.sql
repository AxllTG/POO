-- Cambiar el marcador de contraseña antes de ejecutar con una cuenta administradora.
CREATE USER IF NOT EXISTS 'subte_app'@'localhost' IDENTIFIED BY 'CAMBIAR_ESTA_CLAVE';
GRANT SELECT ON subte.* TO 'subte_app'@'localhost';
-- Si el usuario ya existe, este script no cambia su contraseña.
