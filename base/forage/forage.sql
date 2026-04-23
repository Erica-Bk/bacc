DROP TABLE IF EXISTS details;
DROP TABLE IF EXISTS devis;
DROP TABLE IF EXISTS status_demande;
DROP TABLE IF EXISTS demandes;
DROP TABLE IF EXISTS clients;
DROP TABLE IF EXISTS districts;
DROP TABLE IF EXISTS types;
DROP TABLE IF EXISTS status;

CREATE TABLE clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100),
    contact VARCHAR(100)
);

CREATE TABLE types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);

CREATE TABLE districts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);

CREATE TABLE demandes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_client INT,
    id_district INT,
    date_demande DATETIME,
    FOREIGN KEY (id_client) REFERENCES clients(id),
    FOREIGN KEY (id_district) REFERENCES districts(id)
);

CREATE TABLE devis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_type INT,
    id_demande INT,
    date_devis DATE,
    FOREIGN KEY (id_type) REFERENCES types(id),
    FOREIGN KEY (id_demande) REFERENCES demandes(id)
);

CREATE TABLE details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    montant DECIMAL(15,2),
    quantite INT,
    nom VARCHAR(100),
    id_devis INT,
    date_detail DATE,
    FOREIGN KEY (id_devis) REFERENCES devis(id)
);

CREATE TABLE status (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);

CREATE TABLE status_demande (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_demande INT,
    id_status INT,
    date_status DATETIME,
    observation VARCHAR(100),
    FOREIGN KEY (id_demande) REFERENCES demandes(id),
    FOREIGN KEY (id_status) REFERENCES status(id)
);

INSERT INTO status (nom) VALUES
('Crée'),
('Devis Etude Crée'),
('Devis Etude Validé'),
('Devis Etude Refusé'),
('Devis Forage Crée'),
('Devis Forage Validé'),
('Devis Forage Refusé'),
('Terminé');

INSERT INTO clients (nom, contact) VALUES
('RABE Jean', '0341030001'),
('RAZAFY Desire', '0341030000');

INSERT INTO types (nom) VALUES
('Etude'),
('Forage'),
('Test Sanitaire');

INSERT INTO districts (nom) VALUES
('Antsirabe II'),
('Ivandry'),
('Ankorondrano');







INSERT INTO demandes (id_client, id_district, date_demande) VALUES
(1, 1, '2026-04-15'),
(2, 1, '2026-04-15');

INSERT INTO devis (id_type, id_demande, date_devis) VALUES
(1, 1, '2026-04-18'),
(1, 2, '2026-04-25');

-- Details for devis id 1
INSERT INTO details (montant, nom, id_devis, date_detail, quantite) VALUES
(1300000.00, 'Etude geophysique', 1, '2026-01-18', 1),
(160000.00, 'Forage terrain mixte', 1, '2026-01-18', 80),
(1000000.00, 'Essai de pompage 4h', 1, '2026-04-18', 3),
(450000.00, 'Dalle sanitaire', 1, '2026-04-25', 1),
(2400000.00, 'Pompe immergee 2 CV', 1, '2026-04-25', 4);

-- Details for devis id 2
INSERT INTO details (montant, nom, id_devis, date_detail, quantite) VALUES
(1500000.00, 'Mobilisation materiel', 2, '2026-01-18', 2),
(2400000.00, 'Pompe immergee 2 CV', 2, '2026-01-18', 4),
(18000.00, 'Tuyau PEHD', 2, '2026-04-18', 60),
(8000.00, 'Transport', 2, '2026-04-25', 85),
(180000.00, 'Main doeuvre complementaire', 2, '2026-04-25', 15);