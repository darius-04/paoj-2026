DROP TABLE IF EXISTS articole_comanda;
DROP TABLE IF EXISTS comenzi;
DROP TABLE IF EXISTS produse;
DROP TABLE IF EXISTS localuri;
DROP TABLE IF EXISTS soferi;
DROP TABLE IF EXISTS clienti;

CREATE TABLE clienti (
                         id INTEGER PRIMARY KEY AUTOINCREMENT,
                         nume VARCHAR(100) NOT NULL,
                         email VARCHAR(100) UNIQUE NOT NULL,
                         adresa_livrare VARCHAR(255) NOT NULL
);

CREATE TABLE soferi (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        nume VARCHAR(100) NOT NULL,
                        email VARCHAR(100) UNIQUE NOT NULL,
                        nr_inmatriculare VARCHAR(20) NOT NULL,
                        disponibil BOOLEAN DEFAULT 1
);

CREATE TABLE localuri (
                          id INTEGER PRIMARY KEY AUTOINCREMENT,
                          nume VARCHAR(100) NOT NULL,
                          specific VARCHAR(50) NOT NULL
);

CREATE TABLE produse (
                         id INTEGER PRIMARY KEY AUTOINCREMENT,
                         id_local INTEGER,
                         nume VARCHAR(100) NOT NULL,
                         pret DECIMAL(10,2) NOT NULL,
                         FOREIGN KEY (id_local) REFERENCES localuri(id) ON DELETE CASCADE
);

CREATE TABLE comenzi (
                         id INTEGER PRIMARY KEY AUTOINCREMENT,
                         id_client INTEGER,
                         id_sofer INTEGER NULL,
                         status VARCHAR(20) DEFAULT 'PENDING',
                         cod_tracking VARCHAR(10) NOT NULL,
                         timestamp_generare BIGINT NOT NULL,
                         FOREIGN KEY (id_client) REFERENCES clienti(id) ON DELETE CASCADE,
                         FOREIGN KEY (id_sofer) REFERENCES soferi(id) ON DELETE SET NULL
);

CREATE TABLE articole_comanda (
                                  id_comanda INTEGER,
                                  id_produs INTEGER,
                                  cantitate INTEGER NOT NULL,
                                  PRIMARY KEY (id_comanda, id_produs),
                                  FOREIGN KEY (id_comanda) REFERENCES comenzi(id) ON DELETE CASCADE,
                                  FOREIGN KEY (id_produs) REFERENCES produse(id) ON DELETE CASCADE
);