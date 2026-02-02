DROP TABLE IF EXISTS clinic_members;
CREATE TABLE clinic_members (
    id INTEGER PRIMARY KEY,
    name VARCHAR(100) NOT NULL, 
    specialization VARCHAR(100),
    phone VARCHAR(20),
    number_of_pets INTEGER, 
    type VARCHAR(20) NOT NULL
);