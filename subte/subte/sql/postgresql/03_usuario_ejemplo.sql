-- Ejecutar como administrador conectado a subte.
-- Cambiar la contraseña de ejemplo antes de ejecutar. Si ya existe el rol, falla
-- explícitamente sin cambiarlo; revisar ese caso antes de repetir el script.
CREATE ROLE subte_app LOGIN PASSWORD 'CAMBIAR_ESTA_CLAVE';
GRANT CONNECT ON DATABASE subte TO subte_app;
GRANT USAGE ON SCHEMA public TO subte_app;
GRANT SELECT ON TABLE public.linea, public.estacion, public.tramo TO subte_app;
-- La aplicación actual solo consulta: no necesita permisos de escritura ni de secuencia.
