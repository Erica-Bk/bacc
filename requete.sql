CREATE DATABASE kiraro;

CREATE TABLE user_backoffice (
    id_user SERIAL PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    birthdate DATE NOT NULL
);

INSERT INTO user_backoffice (name, email, password, birthdate) VALUES
('Brandy', 'brandy@gmail.com', 'azerty', '2002-11-12');

CREATE TABLE category (
    id_category SERIAL PRIMARY KEY,
    designation VARCHAR(255) NOT NULL
);

CREATE TABLE brand (
    id_brand SERIAL PRIMARY KEY,
    designation CHAR(100) NOT NULL
);

INSERT INTO category (designation) VALUES
('Homme'),
('Femme'),
('Mixte'),
('Fille'),
('Garçon');

INSERT INTO brand (designation) VALUES
('Nike'),
('Adidas'),
('Puma'),
('Reebok'),
('New Balance'),
('Converse'),
('Vans'),
('Fila'),
('Asics'),
('Jordan'),
('Under Armour'),
('Skechers');



CREATE TABLE item (
    id_item SERIAL PRIMARY KEY,

    category INT,
    brand INT,

    name CHAR(100) NOT NULL,
    photo CHAR(255) NOT NULL,
    description CHAR(255) NOT NULL,

    couleur INT,

    price INT NOT NULL,
    put_to_sale_date DATE NOT NULL,

    FOREIGN KEY (brand) REFERENCES brand(id_brand),
    FOREIGN KEY (category) REFERENCES category(id_category)
);

CREATE TABLE color (
    id_color SERIAL PRIMARY KEY,
    designation VARCHAR(50) NOT NULL UNIQUE
);

INSERT INTO color (designation) VALUES
('Noir'),
('Blanc'),
('Rouge'),
('Bleu'),
('Bleu marine'),
('Gris'),
('Marron'),
('Beige'),
('Vert'),
('Jaune'),
('Orange'),
('Rose'),
('Violet'),
('Bordeaux'),
('Kaki'),
('Crème'),
('Argent'),
('Or'),
('Multicolore'),
('Noir & Blanc');

CREATE TABLE client (
    id_client SERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    forename VARCHAR(100) NOT NULL,
    birthday DATE NOT NULL,
    password TEXT NOT NULL,
    record_date DATE NOT NULL
);

CREATE TABLE cart (
    id_cart SERIAL PRIMARY KEY,
    id_item INT,
    id_client INT,
    quantite INT NOT NULL,
    price_total DECIMAL(10) NOT NULL,
    statut INT DEFAULT 0,
    FOREIGN KEY (id_item) REFERENCES item(id_item),
    FOREIGN KEY (id_client) REFERENCES client(id_client)
);

CREATE TABLE promotion (
    id_item SERIAL PRIMARY KEY,
    begining_date DATE NOT NULL,
    ending_date DATE NOT NULL,
    reduction INT,
    FOREIGN KEY (id_item) REFERENCES item(id_item)
);

CREATE TABLE remise (
    id_remise SERIAL PRIMARY KEY,
    minimum_achat INT NOT NULL,
    reduction INT NOT NULL,
    type_remise CHAR(50) NOT NULL
);