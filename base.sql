CREATE DATABASE bacc;
USE bacc; 

CREATE TABLE matieres (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO matieres(nom) VALUES 
('JAVA'),
('PHP');

CREATE TABLE candidats (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO candidats(nom) VALUES 
('Candidat1'),
('Candidat2');

CREATE TABLE correcteurs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO correcteurs(nom) VALUES 
('Correcteur1'),
('Correcteur2'),
('Correcteur3');

CREATE TABLE parametres (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO parametres(nom) VALUES 
('Petit'),
('Grand'),
('Moyenne');

CREATE TABLE operateurs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100)
);
INSERT INTO operateurs(nom) VALUES 
('>'),
('<'),
('<='),
('>=');

CREATE TABLE conditions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    chiffre INT,
    id_matiere INT,
    id_parametre INT,
    id_operateur INT,
    FOREIGN KEY (id_matiere) REFERENCES matieres(id),
    FOREIGN KEY (id_parametre) REFERENCES parametres(id),
    FOREIGN KEY (id_operateur) REFERENCES operateurs(id)
);

CREATE TABLE notes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    note DECIMAL(5,2),
    id_matiere INT,
    id_candidat INT,
    id_correcteur INT,
    FOREIGN KEY (id_matiere) REFERENCES matieres(id),
    FOREIGN KEY (id_candidat) REFERENCES candidats(id),
    FOREIGN KEY (id_correcteur) REFERENCES correcteurs(id)
);


---PART I
INSERT INTO conditions (id_matiere, id_operateur, chiffre, id_parametre) VALUES 
(1, 2, 3, 2),
(1, 4, 3, 3),
(2, 3, 2, 1),
(2, 1, 2, 2);

INSERT INTO notes(id_matiere, id_candidat, id_correcteur, note) VALUES 
(1, 1, 1, 12),
(1, 1, 2, 11),
(2, 1, 1, 7),
(2, 1, 2, 11);
INSERT INTO notes(id_matiere, id_candidat, id_correcteur, note) VALUES 
(1, 2, 1, 13),
(1, 2, 2, 10),
(2, 2, 1, 14),
(2, 2, 2, 16);


12 candidat 1 JAVA
candidat 1 11
candidat 2 java 11.5
candidat2 php 14


('>'),
('<'),
('<='),
('>=');


---PART II
INSERT INTO conditions (id_matiere, id_operateur, chiffre, id_parametre) VALUES 
(1, 2, 7, 2),
(1, 4, 7, 3),
(2, 3, 2, 1),
(2, 1, 2, 2);

INSERT INTO notes(id_matiere, id_candidat, id_correcteur, note) VALUES 
(1, 1, 1, 15),
(1, 1, 2, 10),
(1, 1, 3, 12),
(2, 1, 1, 10),
(2, 1, 2, 10);
INSERT INTO notes(id_matiere, id_candidat, id_correcteur, note) VALUES 
(1, 2, 1, 9),
(1, 2, 2, 8),
(1, 2, 3, 11),
(2, 2, 1, 13),
(2, 2, 2, 11);

