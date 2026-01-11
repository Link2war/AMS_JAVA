-- Léopold Belles L2 informatique

-- table box
CREATE TABLE box (
    id_box SERIAL PRIMARY KEY,
    type_animaux VARCHAR(10) CHECK (type_animaux IN ('chien', 'chat')),
    capacite_max INTEGER NOT NULL CHECK (capacite_max > 0)
);

-- table animal
CREATE TABLE animal (
    id_animal SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    date_arrivee DATE NOT NULL,
    type VARCHAR(10) CHECK (type IN ('chien', 'chat')),
    numero_identifiant VARCHAR(50),
    race VARCHAR(100),
    annee_naissance INTEGER,
    famille_officielle VARCHAR(200),
    statut VARCHAR(50) CHECK (statut IN ('adoptable', 'non_adoptable', 'attente_adoption')),
    compatible_humains BOOLEAN,
    compatible_chiens BOOLEAN,
    compatible_chats BOOLEAN,
    compatible_bebes BOOLEAN,
    id_box INTEGER REFERENCES box(id_box) ON DELETE SET NULL
);

-- table famille_accueil
CREATE TABLE famille_accueil (
    id_famille SERIAL PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    adresse TEXT,
    telephone VARCHAR(20)
);

-- table animal_famille_accueil
CREATE TABLE animal_famille_accueil (
    id_animal INTEGER REFERENCES animal(id_animal) ON DELETE CASCADE,
    date_debut DATE NOT NULL,
    date_fin DATE,
    id_famille_accueil INTEGER REFERENCES famille_accueil(id_famille) ON DELETE CASCADE,
    PRIMARY KEY (id_animal, date_debut)
);

-- table famille_adoption
CREATE TABLE famille_adoption (
    id_famille SERIAL PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    adresse TEXT,
    telephone VARCHAR(20)
);

-- table animal_adoption
CREATE TABLE animal_adoption (
    id_animal INTEGER REFERENCES animal(id_animal) ON DELETE CASCADE,
    date_adoption DATE NOT NULL,
    date_retour DATE,
    id_famille_adoption INTEGER REFERENCES famille_adoption(id_famille) ON DELETE CASCADE,
    PRIMARY KEY (id_animal, date_adoption)
);

-- table benevole
CREATE TABLE benevole (
    id_benevole SERIAL PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    prenom VARCHAR(150),
    telephone VARCHAR(20),
    email VARCHAR(150)
);

-- table creneau
CREATE TABLE creneau (
    id_creneau SERIAL PRIMARY KEY,
    heure_debut TIME NOT NULL,
    heure_fin TIME NOT NULL,
    nb_benevoles_min INTEGER NOT NULL CHECK (nb_benevoles_min >= 0)
);

-- table tache
CREATE TABLE tache (
    id_tache SERIAL PRIMARY KEY,
    type_tache VARCHAR(50) CHECK (type_tache IN ('soin', 'promenade', 'accueil_public', 'accompagnement_adoption')),
    id_animal INTEGER REFERENCES animal(id_animal) ON DELETE SET NULL,
    id_famille_adoption INTEGER REFERENCES famille_adoption(id_famille) ON DELETE SET NULL,
    description TEXT,
    id_creneau INTEGER NOT NULL REFERENCES creneau(id_creneau) ON DELETE CASCADE
);

-- table inscription_benevole
CREATE TABLE inscription_benevole (
    id_benevole INTEGER REFERENCES benevole(id_benevole) ON DELETE CASCADE,
    id_creneau INTEGER REFERENCES creneau(id_creneau) ON DELETE CASCADE,
    PRIMARY KEY (id_benevole, id_creneau)
);
