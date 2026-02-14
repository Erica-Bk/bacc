CREATE TABLE hotel (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO hotel(nom) VALUES 
('TNR'),
('Carlton'),
('Ibis'),
('Colbert'),
('Panorama');

CREATE TABLE carburant (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO carburant(nom) VALUES 
('Essence'),
('Gasoil');

CREATE TABLE vehicule (
    id SERIAL PRIMARY KEY,
    numero VARCHAR(100),
    nbr_places INT,
    id_carburant INT REFERENCES carburant(id)
);
INSERT INTO vehicule(numero, nbr_places, id_carburant) VALUES 
('2409 TBJ', 4, 1),
('4076 TBK', 4, 2),
('1098 TBN', 7, 2);

CREATE TABLE distance (
    id SERIAL PRIMARY KEY,
    id_hotel1 INT REFERENCES hotel(id),
    id_hotel2 INT REFERENCES hotel(id),
    distance_km NUMERIC(10,2)
);
INSERT INTO distance (id_hotel1, id_hotel2, distance_km) VALUES
(1, 2, 3),
(1, 3, 4),
(1, 4, 7),
(1, 5, 12),
(2, 3, 2),
(3, 4, 5),
(4, 5, 8);
INSERT INTO distance(id_hotel1, id_hotel2, distance_km) VALUES
(2, 4, 6),  -- Carlton -> Colbert (ex)
(2, 5, 10), -- Carlton -> Panorama (ex)
(3, 5, 9);  -- Ibis -> Panorama (ex)

CREATE TABLE reservation (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100),
    prenom VARCHAR(100),
    nbr_personnes INT,
    date_heure_arrivee TIMESTAMP,
    id_hotel INT REFERENCES hotel(id)
);
INSERT INTO reservation (nom, prenom, nbr_personnes, date_heure_arrivee, id_hotel) VALUES
('Rakoto', 'Feno', 2, '2026-01-01 07:00:00', 2),
('Rasoa', 'Tiana', 2, '2026-01-01 08:10:00', 3),
('Rabe', 'Koto', 4, '2026-01-01 08:20:00', 4),
('Razafy', 'Davida', 1, '2026-01-01 09:00:00', 2),
('Randria', 'Lova', 1, '2026-01-01 09:35:00', 2),
('Rafeno', 'Solo', 2, '2026-01-01 09:10:00', 5);

CREATE TABLE parametre (
    id SERIAL PRIMARY KEY,
    vitesse_moyenne NUMERIC(10,2),
    temps_attente INT
);
INSERT INTO parametre (vitesse_moyenne, temps_attente) VALUES
(20.00, 30);



-- CREATE TABLE scenario_trajet (
--     id SERIAL PRIMARY KEY,
--     id_vehicule INT REFERENCES vehicule(id),
--     heure_depart TIMESTAMP,
--     duree_trajet_min INT,
--     heure_disponibilite TIMESTAMP
-- );

-- CREATE TABLE scenario_reservation (
--     id SERIAL PRIMARY KEY,
--     id_scenario_trajet INT REFERENCES scenario_trajet(id),
--     id_reservation INT REFERENCES reservation(id)
-- );



----


-- nbr personne izay ngeza aloha => (raha antonina) jerena rah mbola afaka asiana 