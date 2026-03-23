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
    date_demande DATE,
    FOREIGN KEY (id_client) REFERENCES clients(id),
    FOREIGN KEY (id_district) REFERENCES districts(id)
);

CREATE TABLE devis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    montant DECIMAL(15,2),
    id_type INT,
    id_demande INT,
    date_devis DATE,
    FOREIGN KEY (id_type) REFERENCES types(id),
    FOREIGN KEY (id_demande) REFERENCES demandes(id)
);

CREATE TABLE details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    montant DECIMAL(15,2),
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
    date_status DATE,
    FOREIGN KEY (id_demande) REFERENCES demande(id),
    FOREIGN KEY (id_status) REFERENCES status(id)
);


INSERT INTO clients (nom, contact) VALUES
('Client1', 'contact@gmail.com'),
('Client2', '+261 34 12 345 67');

INSERT INTO types (nom) VALUES
('Etude'),
('Forage'),
('Test Sanitaire');

INSERT INTO districts (nom) VALUES
('Antananarivo'),
('Ivandry'),
('Ankorondrano');

INSERT INTO demandes (id_client, id_district, date_demande) VALUES
(1, 1, '2026-04-15'),
(2, 2, '2026-04-20');

INSERT INTO devis (montant, id_type, id_demande, date_devis) VALUES
(15000.00, 1, 1, '2026-04-18'),
(8500.50, 2, 2, '2026-04-25');

INSERT INTO details (montant, nom, id_devis, date_detail) VALUES
(5000.00, 'Fondations', 1, '2026-01-18'),
(6000.00, 'Murs porteurs', 1, '2026-01-18'),
(4000.00, 'Toiture', 1, '2026-04-18'),
(3500.00, 'Peinture', 2, '2026-04-25'),
(5000.50, 'Carrelage', 2, '2026-04-25');

INSERT INTO status (nom) VALUES
('En attente'),
('En cours'),
('Validé'),
('Refusé'),
('Terminé');

INSERT INTO status_demande (id_demande, id_status, date_status) VALUES
(1, 1, '2026-04-15'),
(1, 2, '2026-04-18'),
(2, 1, '2026-04-20'),
(2, 3, '2026-04-25');