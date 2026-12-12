--
-- PostgreSQL database dump
--

\restrict 5YnIJCNZxMeO0xwXc3tqHN7DptkoKhipPyjYuL7p7SbkMOZT9lkHleiFbFqugrE

-- Dumped from database version 16.15 (Ubuntu 16.15-0ubuntu0.24.04.1)
-- Dumped by pg_dump version 16.15 (Ubuntu 16.15-0ubuntu0.24.04.1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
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
-- Name: taikhoan; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.taikhoan (
    id integer NOT NULL,
    username character varying(50) NOT NULL,
    password character varying(100) NOT NULL,
    path character varying(255) NOT NULL,
    per integer NOT NULL,
    CONSTRAINT taikhoan_per_check CHECK ((per = ANY (ARRAY[0, 1, 2])))
);


ALTER TABLE public.taikhoan OWNER TO postgres;

--
-- Name: taikhoan_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.taikhoan_id_seq
    AS integer
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.taikhoan_id_seq OWNER TO postgres;

--
-- Name: taikhoan_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.taikhoan_id_seq OWNED BY public.taikhoan.id;


--
-- Name: taikhoan id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.taikhoan ALTER COLUMN id SET DEFAULT nextval('public.taikhoan_id_seq'::regclass);


--
-- Data for Name: taikhoan; Type: TABLE DATA; Schema: public; Owner: postgres
--

INSERT INTO public.taikhoan VALUES (1, 'hien', 'hien123', 'dd', 1);


--
-- Name: taikhoan_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.taikhoan_id_seq', 1, true);


--
-- Name: taikhoan taikhoan_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.taikhoan
    ADD CONSTRAINT taikhoan_pkey PRIMARY KEY (id);


--
-- Name: taikhoan taikhoan_username_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.taikhoan
    ADD CONSTRAINT taikhoan_username_key UNIQUE (username);


--
-- PostgreSQL database dump complete
--

\unrestrict 5YnIJCNZxMeO0xwXc3tqHN7DptkoKhipPyjYuL7p7SbkMOZT9lkHleiFbFqugrE

