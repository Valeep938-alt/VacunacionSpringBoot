--
-- PostgreSQL database dump
--

\restrict Nb1MtQSQMgbUw1XbLATVZK9rpgBGD6KfeWP5sAw2WmVkXMGChXUEar3qqNpKz5N

-- Dumped from database version 18.3
-- Dumped by pg_dump version 18.2

-- Started on 2026-05-19 21:37:14

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 220 (class 1259 OID 16546)
-- Name: log_cambios; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.log_cambios (
    id integer NOT NULL,
    accion character varying(6) NOT NULL,
    id_registro integer NOT NULL,
    id_usuario integer NOT NULL,
    fecha timestamp without time zone NOT NULL,
    CONSTRAINT log_cambios_accion_check CHECK (((accion)::text = ANY ((ARRAY['INSERT'::character varying, 'UPDATE'::character varying, 'DELETE'::character varying])::text[])))
);


ALTER TABLE public.log_cambios OWNER TO postgres;

--
-- TOC entry 219 (class 1259 OID 16545)
-- Name: log_cambios_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.log_cambios_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.log_cambios_id_seq OWNER TO postgres;

--
-- TOC entry 5073 (class 0 OID 0)
-- Dependencies: 219
-- Name: log_cambios_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.log_cambios_id_seq OWNED BY public.log_cambios.id;


--
-- TOC entry 222 (class 1259 OID 16559)
-- Name: pacientes; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.pacientes (
    id bigint NOT NULL,
    nombres character varying(100) NOT NULL,
    apellidos character varying(100) NOT NULL,
    documento character varying(20) NOT NULL,
    fecha_nacimiento date NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.pacientes OWNER TO postgres;

--
-- TOC entry 221 (class 1259 OID 16558)
-- Name: pacientes_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.pacientes_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.pacientes_id_seq OWNER TO postgres;

--
-- TOC entry 5074 (class 0 OID 0)
-- Dependencies: 221
-- Name: pacientes_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.pacientes_id_seq OWNED BY public.pacientes.id;


--
-- TOC entry 228 (class 1259 OID 16613)
-- Name: registros_vacunacion; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.registros_vacunacion (
    id integer NOT NULL,
    id_paciente integer NOT NULL,
    id_vacuna integer NOT NULL,
    fecha_vacunacion timestamp without time zone NOT NULL,
    id_personal_medico integer NOT NULL,
    lugar_vacunacion character varying(200) NOT NULL,
    observaciones text,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.registros_vacunacion OWNER TO postgres;

--
-- TOC entry 227 (class 1259 OID 16612)
-- Name: registros_vacunacion_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.registros_vacunacion_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.registros_vacunacion_id_seq OWNER TO postgres;

--
-- TOC entry 5075 (class 0 OID 0)
-- Dependencies: 227
-- Name: registros_vacunacion_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.registros_vacunacion_id_seq OWNED BY public.registros_vacunacion.id;


--
-- TOC entry 226 (class 1259 OID 16589)
-- Name: usuarios; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.usuarios (
    id bigint NOT NULL,
    nombres character varying(100) NOT NULL,
    apellidos character varying(100) NOT NULL,
    documento character varying(20) NOT NULL,
    email character varying(100) NOT NULL,
    username character varying(50) NOT NULL,
    password character varying(100) NOT NULL,
    rol character varying(20) NOT NULL,
    especialidad character varying(100),
    institucion character varying(100) NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT usuarios_rol_check CHECK (((rol)::text = ANY (ARRAY[('MEDICO'::character varying)::text, ('ENFERMERO'::character varying)::text])))
);


ALTER TABLE public.usuarios OWNER TO postgres;

--
-- TOC entry 225 (class 1259 OID 16588)
-- Name: usuarios_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.usuarios_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.usuarios_id_seq OWNER TO postgres;

--
-- TOC entry 5076 (class 0 OID 0)
-- Dependencies: 225
-- Name: usuarios_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.usuarios_id_seq OWNED BY public.usuarios.id;


--
-- TOC entry 224 (class 1259 OID 16574)
-- Name: vacunas; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.vacunas (
    id bigint NOT NULL,
    nombre character varying(100) NOT NULL,
    lote character varying(50) NOT NULL,
    laboratorio character varying(100) NOT NULL,
    fecha_vencimiento date NOT NULL,
    created_at timestamp without time zone DEFAULT CURRENT_TIMESTAMP
);


ALTER TABLE public.vacunas OWNER TO postgres;

--
-- TOC entry 223 (class 1259 OID 16573)
-- Name: vacunas_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.vacunas_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.vacunas_id_seq OWNER TO postgres;

--
-- TOC entry 5077 (class 0 OID 0)
-- Dependencies: 223
-- Name: vacunas_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.vacunas_id_seq OWNED BY public.vacunas.id;


--
-- TOC entry 4876 (class 2604 OID 16549)
-- Name: log_cambios id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.log_cambios ALTER COLUMN id SET DEFAULT nextval('public.log_cambios_id_seq'::regclass);


--
-- TOC entry 4877 (class 2604 OID 16648)
-- Name: pacientes id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pacientes ALTER COLUMN id SET DEFAULT nextval('public.pacientes_id_seq'::regclass);


--
-- TOC entry 4883 (class 2604 OID 16616)
-- Name: registros_vacunacion id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.registros_vacunacion ALTER COLUMN id SET DEFAULT nextval('public.registros_vacunacion_id_seq'::regclass);


--
-- TOC entry 4881 (class 2604 OID 16662)
-- Name: usuarios id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios ALTER COLUMN id SET DEFAULT nextval('public.usuarios_id_seq'::regclass);


--
-- TOC entry 4879 (class 2604 OID 16687)
-- Name: vacunas id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vacunas ALTER COLUMN id SET DEFAULT nextval('public.vacunas_id_seq'::regclass);


--
-- TOC entry 5059 (class 0 OID 16546)
-- Dependencies: 220
-- Data for Name: log_cambios; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.log_cambios (id, accion, id_registro, id_usuario, fecha) FROM stdin;
\.


--
-- TOC entry 5061 (class 0 OID 16559)
-- Dependencies: 222
-- Data for Name: pacientes; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.pacientes (id, nombres, apellidos, documento, fecha_nacimiento, created_at) FROM stdin;
1	Juan	Pérez	1234567890	1985-06-15	2026-04-23 14:35:29
2	María	González	0987654321	1990-03-22	2026-04-23 14:35:29
3	Carlos	Rodríguez	2345678901	1978-11-05	2026-04-23 14:35:29
4	Ana	Martínez	3456789012	1995-09-30	2026-04-23 14:35:29
5	Pedro	Sánchez	4567890123	1980-02-18	2026-04-23 14:35:29
6	Naz	Botia	12345578	2012-03-01	2026-05-19 20:38:06.763495
\.


--
-- TOC entry 5067 (class 0 OID 16613)
-- Dependencies: 228
-- Data for Name: registros_vacunacion; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.registros_vacunacion (id, id_paciente, id_vacuna, fecha_vacunacion, id_personal_medico, lugar_vacunacion, observaciones, created_at) FROM stdin;
1	1	1	2023-05-10 09:30:00	1	Centro de Salud Norte	Primera dosis	2026-04-23 14:35:30
2	1	1	2023-05-31 10:15:00	1	Centro de Salud Norte	Segunda dosis	2026-04-23 14:35:30
3	2	2	2023-06-05 11:00:00	1	Hospital General	Dosis única	2026-04-23 14:35:30
4	3	3	2023-06-10 14:30:00	1	Centro de Vacunación	Vacunación anual	2026-04-23 14:35:30
5	4	4	2023-06-15 16:00:00	1	Clínica de Especialidades	Primera dosis de tres	2026-04-23 14:35:30
\.


--
-- TOC entry 5065 (class 0 OID 16589)
-- Dependencies: 226
-- Data for Name: usuarios; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.usuarios (id, nombres, apellidos, documento, email, username, password, rol, especialidad, institucion, created_at) FROM stdin;
1	Admin	Sistema	1000000000	admin@example.com	admin	$2a$10$kRPK3u4/eJmtlOvkwVMxw.VuK3qvKLdZDG48kxnkKcjix4rPiwb.S	MEDICO	Administración	Hospital General	2026-04-23 14:35:29
\.


--
-- TOC entry 5063 (class 0 OID 16574)
-- Dependencies: 224
-- Data for Name: vacunas; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.vacunas (id, nombre, lote, laboratorio, fecha_vencimiento, created_at) FROM stdin;
1	COVID-19 Pfizer	PF001	Pfizer	2026-12-31	2026-04-23 14:35:29
2	COVID-19 Moderna	MD001	Moderna	2026-10-15	2026-04-23 14:35:29
3	Influenza	IN001	Sanofi	2025-08-22	2026-04-23 14:35:29
4	Hepatitis B	HB001	GSK	2026-05-10	2026-04-23 14:35:29
5	Triple Viral (SRP)	TV001	Serum Institute	2025-11-30	2026-04-23 14:35:29
6	COVID	PF00066	Pfizer	2028-11-10	2026-05-19 20:38:46.415727
\.


--
-- TOC entry 5078 (class 0 OID 0)
-- Dependencies: 219
-- Name: log_cambios_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.log_cambios_id_seq', 1, false);


--
-- TOC entry 5079 (class 0 OID 0)
-- Dependencies: 221
-- Name: pacientes_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.pacientes_id_seq', 6, true);


--
-- TOC entry 5080 (class 0 OID 0)
-- Dependencies: 227
-- Name: registros_vacunacion_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.registros_vacunacion_id_seq', 1, false);


--
-- TOC entry 5081 (class 0 OID 0)
-- Dependencies: 225
-- Name: usuarios_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.usuarios_id_seq', 1, true);


--
-- TOC entry 5082 (class 0 OID 0)
-- Dependencies: 223
-- Name: vacunas_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.vacunas_id_seq', 6, true);


--
-- TOC entry 4888 (class 2606 OID 16557)
-- Name: log_cambios log_cambios_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.log_cambios
    ADD CONSTRAINT log_cambios_pkey PRIMARY KEY (id);


--
-- TOC entry 4890 (class 2606 OID 16572)
-- Name: pacientes pacientes_documento_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pacientes
    ADD CONSTRAINT pacientes_documento_key UNIQUE (documento);


--
-- TOC entry 4892 (class 2606 OID 16650)
-- Name: pacientes pacientes_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.pacientes
    ADD CONSTRAINT pacientes_pkey PRIMARY KEY (id);


--
-- TOC entry 4906 (class 2606 OID 16627)
-- Name: registros_vacunacion registros_vacunacion_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.registros_vacunacion
    ADD CONSTRAINT registros_vacunacion_pkey PRIMARY KEY (id);


--
-- TOC entry 4894 (class 2606 OID 16702)
-- Name: vacunas uk_lote_nombre; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vacunas
    ADD CONSTRAINT uk_lote_nombre UNIQUE (lote, nombre);


--
-- TOC entry 4900 (class 2606 OID 16609)
-- Name: usuarios usuarios_documento_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios
    ADD CONSTRAINT usuarios_documento_key UNIQUE (documento);


--
-- TOC entry 4902 (class 2606 OID 16664)
-- Name: usuarios usuarios_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios
    ADD CONSTRAINT usuarios_pkey PRIMARY KEY (id);


--
-- TOC entry 4904 (class 2606 OID 16611)
-- Name: usuarios usuarios_username_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.usuarios
    ADD CONSTRAINT usuarios_username_key UNIQUE (username);


--
-- TOC entry 4896 (class 2606 OID 16587)
-- Name: vacunas vacunas_lote_nombre_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vacunas
    ADD CONSTRAINT vacunas_lote_nombre_key UNIQUE (lote, nombre);


--
-- TOC entry 4898 (class 2606 OID 16689)
-- Name: vacunas vacunas_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.vacunas
    ADD CONSTRAINT vacunas_pkey PRIMARY KEY (id);


--
-- TOC entry 4907 (class 2606 OID 16671)
-- Name: log_cambios log_cambios_id_usuario_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.log_cambios
    ADD CONSTRAINT log_cambios_id_usuario_fkey FOREIGN KEY (id_usuario) REFERENCES public.usuarios(id);


--
-- TOC entry 4908 (class 2606 OID 16652)
-- Name: registros_vacunacion registros_vacunacion_id_paciente_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.registros_vacunacion
    ADD CONSTRAINT registros_vacunacion_id_paciente_fkey FOREIGN KEY (id_paciente) REFERENCES public.pacientes(id);


--
-- TOC entry 4909 (class 2606 OID 16666)
-- Name: registros_vacunacion registros_vacunacion_id_personal_medico_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.registros_vacunacion
    ADD CONSTRAINT registros_vacunacion_id_personal_medico_fkey FOREIGN KEY (id_personal_medico) REFERENCES public.usuarios(id);


--
-- TOC entry 4910 (class 2606 OID 16691)
-- Name: registros_vacunacion registros_vacunacion_id_vacuna_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.registros_vacunacion
    ADD CONSTRAINT registros_vacunacion_id_vacuna_fkey FOREIGN KEY (id_vacuna) REFERENCES public.vacunas(id);


-- Completed on 2026-05-19 21:37:14

--
-- PostgreSQL database dump complete
--

\unrestrict Nb1MtQSQMgbUw1XbLATVZK9rpgBGD6KfeWP5sAw2WmVkXMGChXUEar3qqNpKz5N

