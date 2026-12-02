CREATE ROLE md_app LOGIN PASSWORD 'CAMBIAR_ESTA_CLAVE';
GRANT CONNECT ON DATABASE movilidad_digital TO md_app;
GRANT USAGE ON SCHEMA public TO md_app;
GRANT SELECT ON TABLE public.servicio, public.usuario, public.vehiculo, public.conductor_vehiculo TO md_app;