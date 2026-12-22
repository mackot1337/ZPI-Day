CREATE TABLE osoba (
    id_osoby bigserial PRIMARY KEY,
    imie varchar(255) NOT NULL,
    nazwisko varchar(255) NOT NULL,
    tytul_naukowy varchar(255)
);

CREATE TABLE konto (
    id_konta bigserial PRIMARY KEY,
    id_osoby bigint NOT NULL UNIQUE,
    login varchar(255) NOT NULL UNIQUE,
    haslo varchar(255) NOT NULL,
    rola varchar(255) NOT NULL,
    FOREIGN KEY (id_osoby) REFERENCES osoba (id_osoby)
);

CREATE TABLE zpiday (
    id_zpiday bigserial PRIMARY KEY,
    data date NOT NULL
);

CREATE TABLE koordynatorzpiday (
    id_koordynatora bigserial PRIMARY KEY,
    id_osoby bigint NOT NULL UNIQUE,
    FOREIGN KEY (id_osoby) REFERENCES osoba (id_osoby)
);

CREATE TABLE program (
    id_programu bigserial PRIMARY KEY,
    id_zpiday bigint NOT NULL UNIQUE,
    id_koordynatora bigint UNIQUE,
    FOREIGN KEY (id_zpiday) REFERENCES zpiday (id_zpiday),
    FOREIGN KEY (id_koordynatora) REFERENCES koordynatorzpiday (id_koordynatora)
);

CREATE TABLE terminoddania (
    id_terminu bigserial PRIMARY KEY,
    id_zpiday bigint NOT NULL,
    data_oddania timestamp NOT NULL,
    rodzaj_materialu varchar(255) NOT NULL,
    UNIQUE (id_zpiday, rodzaj_materialu),
    FOREIGN KEY (id_zpiday) REFERENCES zpiday (id_zpiday)
);

CREATE TABLE zasada (
    id_zasady bigserial PRIMARY KEY,
    id_zpiday bigint NOT NULL,
    tresc text NOT NULL,
    FOREIGN KEY (id_zpiday) REFERENCES zpiday (id_zpiday)
);

CREATE TABLE gruparecenzentow (
    id_grupy bigserial PRIMARY KEY,
    id_zpiday bigint NOT NULL UNIQUE,
    FOREIGN KEY (id_zpiday) REFERENCES zpiday (id_zpiday)
);

CREATE TABLE lidergrupyrecenzentow (
    id_lidera bigserial PRIMARY KEY,
    id_osoby bigint NOT NULL UNIQUE,
    id_grupy bigint NOT NULL UNIQUE,
    FOREIGN KEY (id_osoby) REFERENCES osoba (id_osoby),
    FOREIGN KEY (id_grupy) REFERENCES gruparecenzentow (id_grupy)
);

CREATE TABLE czlonekgrupyrecenzentow (
    id_czlonka bigserial PRIMARY KEY,
    id_osoby bigint NOT NULL UNIQUE,
    id_grupy bigint NOT NULL,
    FOREIGN KEY (id_osoby) REFERENCES osoba (id_osoby),
    FOREIGN KEY (id_grupy) REFERENCES gruparecenzentow (id_grupy)
);

CREATE TABLE opiekun (
    id_opiekuna bigserial PRIMARY KEY,
    id_osoby bigint NOT NULL UNIQUE,
    FOREIGN KEY (id_osoby) REFERENCES osoba (id_osoby)
);

CREATE TABLE zespol (
    id_zespolu bigserial PRIMARY KEY,
    nazwa varchar(255) NOT NULL
);

CREATE TABLE student (
    id_studenta bigserial PRIMARY KEY,
    id_osoby bigint NOT NULL UNIQUE,
    id_zespolu bigint NOT NULL,
    FOREIGN KEY (id_osoby) REFERENCES osoba (id_osoby),
    FOREIGN KEY (id_zespolu) REFERENCES zespol (id_zespolu)
);

CREATE TABLE projekt (
    id_projektu bigserial PRIMARY KEY,
    id_zespolu bigint NOT NULL UNIQUE,
    id_zpiday bigint NOT NULL,
    id_opiekuna bigint NOT NULL,
    temat varchar(255) NOT NULL,
    FOREIGN KEY (id_zespolu) REFERENCES zespol (id_zespolu),
    FOREIGN KEY (id_zpiday) REFERENCES zpiday (id_zpiday),
    FOREIGN KEY (id_opiekuna) REFERENCES opiekun (id_opiekuna)
);

CREATE TABLE wydarzenieprogramu (
    id_wydarzenia bigserial PRIMARY KEY,
    id_programu bigint NOT NULL,
    id_projektu bigint,
    nazwa varchar(255) NOT NULL,
    lokalizacja varchar(255),
    data_rozpoczecia timestamp NOT NULL,
    data_zakonczenia timestamp NOT NULL,
    forma_pokazu varchar(255) NOT NULL,
    UNIQUE (id_projektu, forma_pokazu),
    FOREIGN KEY (id_programu) REFERENCES program (id_programu),
    FOREIGN KEY (id_projektu) REFERENCES projekt (id_projektu)
);

CREATE TABLE material (
    id_materialu bigserial PRIMARY KEY,
    id_projektu bigint NOT NULL,
    id_studenta bigint NOT NULL,
    rodzaj varchar(255) NOT NULL,
    nazwa_pliku varchar(255) NOT NULL,
    data_przeslania timestamptz NOT NULL,
    UNIQUE (id_projektu, rodzaj),
    FOREIGN KEY (id_projektu) REFERENCES projekt (id_projektu),
    FOREIGN KEY (id_studenta) REFERENCES student (id_studenta)
);

CREATE TABLE fiszka (
    id_materialu bigint PRIMARY KEY,
    id_opiekuna bigint NOT NULL,
    status varchar(255) NOT NULL DEFAULT 'DO_WERYFIKACJI',
    FOREIGN KEY (id_materialu) REFERENCES material (id_materialu),
    FOREIGN KEY (id_opiekuna) REFERENCES opiekun (id_opiekuna)
);

CREATE TABLE decyzjalidera (
    id_decyzji bigserial PRIMARY KEY,
    id_lidera bigint NOT NULL,
    id_projektu bigint NOT NULL UNIQUE,
    wartosc varchar(255) NOT NULL,
    forma_pokazu varchar(255) NOT NULL,
    FOREIGN KEY (id_lidera) REFERENCES lidergrupyrecenzentow (id_lidera),
    FOREIGN KEY (id_projektu) REFERENCES projekt (id_projektu)
);

CREATE TABLE ocenaczlonka (
    id_oceny bigserial PRIMARY KEY,
    id_czlonka bigint NOT NULL,
    id_projektu bigint NOT NULL,
    wartosc varchar(255) NOT NULL,
    uzasadnienie text NOT NULL,
    UNIQUE (id_czlonka, id_projektu),
    FOREIGN KEY (id_czlonka) REFERENCES czlonekgrupyrecenzentow (id_czlonka),
    FOREIGN KEY (id_projektu) REFERENCES projekt (id_projektu)
);

INSERT INTO osoba (imie, nazwisko, tytul_naukowy) VALUES
    ('Anna', 'Wiśniewska', 'dr inż.'),
    ('Marek', 'Zieliński', NULL),
    ('Ewa', 'Mazur', 'dr inż.'),
    ('Jan', 'Nowak', 'dr hab. inż.'),
    ('Piotr', 'Lewandowski', 'dr'),
    ('Jan', 'Kowalski', NULL),
    ('Katarzyna', 'Wójcik', NULL),
    ('Anna', 'Król', NULL);

INSERT INTO konto (id_osoby, login, haslo, rola)
SELECT id_osoby, 'anna.wisniewska', 'opiekun', 'OPIEKUN' FROM osoba WHERE nazwisko = 'Wiśniewska';
INSERT INTO konto (id_osoby, login, haslo, rola)
SELECT id_osoby, 'marek.zielinski', 'opiekun', 'OPIEKUN' FROM osoba WHERE nazwisko = 'Zieliński';
INSERT INTO konto (id_osoby, login, haslo, rola)
SELECT id_osoby, 'ewa.mazur', 'koordynator', 'KOORDYNATOR' FROM osoba WHERE nazwisko = 'Mazur';
INSERT INTO konto (id_osoby, login, haslo, rola)
SELECT id_osoby, 'jan.nowak', 'lider', 'LIDER' FROM osoba WHERE nazwisko = 'Nowak';
INSERT INTO konto (id_osoby, login, haslo, rola)
SELECT id_osoby, 'piotr.lewandowski', 'czlonek', 'CZLONEK_GRUPY' FROM osoba WHERE nazwisko = 'Lewandowski';
INSERT INTO konto (id_osoby, login, haslo, rola)
SELECT id_osoby, 'jan.kowalski', 'student', 'STUDENT' FROM osoba WHERE nazwisko = 'Kowalski';

INSERT INTO zpiday (data) VALUES ('2026-06-12');

INSERT INTO koordynatorzpiday (id_osoby)
SELECT id_osoby FROM osoba WHERE nazwisko = 'Mazur';

INSERT INTO program (id_zpiday, id_koordynatora)
SELECT z.id_zpiday, k.id_koordynatora
FROM zpiday z, koordynatorzpiday k
WHERE z.data = '2026-06-12';

INSERT INTO terminoddania (id_zpiday, data_oddania, rodzaj_materialu)
SELECT id_zpiday, '2026-03-15 23:59:00', 'FISZKA' FROM zpiday WHERE data = '2026-06-12';
INSERT INTO terminoddania (id_zpiday, data_oddania, rodzaj_materialu)
SELECT id_zpiday, '2026-05-20 23:59:00', 'RAPORT' FROM zpiday WHERE data = '2026-06-12';

INSERT INTO zasada (id_zpiday, tresc)
SELECT id_zpiday, 'Fiszka opisuje temat, zespół i opiekuna.' FROM zpiday WHERE data = '2026-06-12';
INSERT INTO zasada (id_zpiday, tresc)
SELECT id_zpiday, 'Prezentacja na scenie trwa najwyżej 10 minut.' FROM zpiday WHERE data = '2026-06-12';

INSERT INTO gruparecenzentow (id_zpiday)
SELECT id_zpiday FROM zpiday WHERE data = '2026-06-12';

INSERT INTO lidergrupyrecenzentow (id_osoby, id_grupy)
SELECT o.id_osoby, g.id_grupy
FROM osoba o, gruparecenzentow g
WHERE o.nazwisko = 'Nowak';

INSERT INTO czlonekgrupyrecenzentow (id_osoby, id_grupy)
SELECT o.id_osoby, g.id_grupy
FROM osoba o, gruparecenzentow g
WHERE o.nazwisko = 'Lewandowski';

INSERT INTO opiekun (id_osoby)
SELECT id_osoby FROM osoba WHERE nazwisko = 'Wiśniewska';
INSERT INTO opiekun (id_osoby)
SELECT id_osoby FROM osoba WHERE nazwisko = 'Zieliński';

INSERT INTO zespol (nazwa) VALUES ('AirWatch'), ('FixIt'), ('SignAI');

INSERT INTO student (id_osoby, id_zespolu)
SELECT o.id_osoby, z.id_zespolu FROM osoba o, zespol z WHERE o.nazwisko = 'Kowalski' AND z.nazwa = 'AirWatch';
INSERT INTO student (id_osoby, id_zespolu)
SELECT o.id_osoby, z.id_zespolu FROM osoba o, zespol z WHERE o.nazwisko = 'Wójcik' AND z.nazwa = 'FixIt';
INSERT INTO student (id_osoby, id_zespolu)
SELECT o.id_osoby, z.id_zespolu FROM osoba o, zespol z WHERE o.nazwisko = 'Król' AND z.nazwa = 'SignAI';

INSERT INTO projekt (id_zespolu, id_zpiday, id_opiekuna, temat)
SELECT z.id_zespolu, d.id_zpiday, op.id_opiekuna, 'Mobilny monitor jakości powietrza'
FROM zespol z, zpiday d, opiekun op, osoba o
WHERE z.nazwa = 'AirWatch' AND d.data = '2026-06-12' AND o.nazwisko = 'Wiśniewska' AND op.id_osoby = o.id_osoby;

INSERT INTO projekt (id_zespolu, id_zpiday, id_opiekuna, temat)
SELECT z.id_zespolu, d.id_zpiday, op.id_opiekuna, 'Zgłaszanie usterek w akademikach'
FROM zespol z, zpiday d, opiekun op, osoba o
WHERE z.nazwa = 'FixIt' AND d.data = '2026-06-12' AND o.nazwisko = 'Wiśniewska' AND op.id_osoby = o.id_osoby;

INSERT INTO projekt (id_zespolu, id_zpiday, id_opiekuna, temat)
SELECT z.id_zespolu, d.id_zpiday, op.id_opiekuna, 'Asystent nauki języka migowego'
FROM zespol z, zpiday d, opiekun op, osoba o
WHERE z.nazwa = 'SignAI' AND d.data = '2026-06-12' AND o.nazwisko = 'Zieliński' AND op.id_osoby = o.id_osoby;

INSERT INTO wydarzenieprogramu (id_programu, id_projektu, nazwa, lokalizacja, data_rozpoczecia, data_zakonczenia, forma_pokazu)
SELECT pr.id_programu, p.id_projektu, 'Prezentacja AirWatch', 'Aula A', '2026-06-12 10:00:00', '2026-06-12 10:10:00', 'SCENA'
FROM program pr, projekt p, zespol z
WHERE z.nazwa = 'AirWatch' AND p.id_zespolu = z.id_zespolu;

INSERT INTO wydarzenieprogramu (id_programu, id_projektu, nazwa, lokalizacja, data_rozpoczecia, data_zakonczenia, forma_pokazu)
SELECT pr.id_programu, p.id_projektu, 'Sesja SignAI', 'Hol główny', '2026-06-12 12:00:00', '2026-06-12 13:00:00', 'SESJA_POSTEROWA'
FROM program pr, projekt p, zespol z
WHERE z.nazwa = 'SignAI' AND p.id_zespolu = z.id_zespolu;

INSERT INTO material (id_projektu, id_studenta, rodzaj, nazwa_pliku, data_przeslania)
SELECT p.id_projektu, s.id_studenta, 'FISZKA', 'airwatch.pdf', '2026-03-01 10:00:00+00'
FROM projekt p, zespol z, student s, osoba o
WHERE z.nazwa = 'AirWatch' AND p.id_zespolu = z.id_zespolu AND o.nazwisko = 'Kowalski' AND s.id_osoby = o.id_osoby;

INSERT INTO material (id_projektu, id_studenta, rodzaj, nazwa_pliku, data_przeslania)
SELECT p.id_projektu, s.id_studenta, 'RAPORT', 'fixit.pdf', '2026-05-01 10:00:00+00'
FROM projekt p, zespol z, student s, osoba o
WHERE z.nazwa = 'FixIt' AND p.id_zespolu = z.id_zespolu AND o.nazwisko = 'Wójcik' AND s.id_osoby = o.id_osoby;

INSERT INTO material (id_projektu, id_studenta, rodzaj, nazwa_pliku, data_przeslania)
SELECT p.id_projektu, s.id_studenta, 'FISZKA', 'signai.pdf', '2026-03-02 10:00:00+00'
FROM projekt p, zespol z, student s, osoba o
WHERE z.nazwa = 'SignAI' AND p.id_zespolu = z.id_zespolu AND o.nazwisko = 'Król' AND s.id_osoby = o.id_osoby;

INSERT INTO fiszka (id_materialu, id_opiekuna, status)
SELECT m.id_materialu, p.id_opiekuna, 'PRZYJETA'
FROM material m, projekt p, zespol z
WHERE m.rodzaj = 'FISZKA' AND m.id_projektu = p.id_projektu AND p.id_zespolu = z.id_zespolu AND z.nazwa = 'AirWatch';

INSERT INTO fiszka (id_materialu, id_opiekuna, status)
SELECT m.id_materialu, p.id_opiekuna, 'DO_POPRAWY'
FROM material m, projekt p, zespol z
WHERE m.rodzaj = 'FISZKA' AND m.id_projektu = p.id_projektu AND p.id_zespolu = z.id_zespolu AND z.nazwa = 'SignAI';

INSERT INTO decyzjalidera (id_lidera, id_projektu, wartosc, forma_pokazu)
SELECT l.id_lidera, p.id_projektu, 'OCENA_5_0', 'SCENA'
FROM lidergrupyrecenzentow l, projekt p, zespol z
WHERE z.nazwa = 'AirWatch' AND p.id_zespolu = z.id_zespolu;

INSERT INTO decyzjalidera (id_lidera, id_projektu, wartosc, forma_pokazu)
SELECT l.id_lidera, p.id_projektu, 'OCENA_4_5', 'SESJA_POSTEROWA'
FROM lidergrupyrecenzentow l, projekt p, zespol z
WHERE z.nazwa = 'SignAI' AND p.id_zespolu = z.id_zespolu;

INSERT INTO ocenaczlonka (id_czlonka, id_projektu, wartosc, uzasadnienie)
SELECT c.id_czlonka, p.id_projektu, 'DO_POPRAWY', 'Fiszka nie opisuje grupy docelowej.'
FROM czlonekgrupyrecenzentow c, projekt p, zespol z
WHERE z.nazwa = 'SignAI' AND p.id_zespolu = z.id_zespolu;
