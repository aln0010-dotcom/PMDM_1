-- Base de datos de la lista de videojuegos (Tarea 8)
-- En phpMyAdmin: pestaña Importar, elige este archivo y pulsa Importar.

SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS pmdm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS videojuegos;
CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    plataforma VARCHAR(50) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO videojuegos (titulo, plataforma, imagen) VALUES
('Zelda: Breath of the Wild', 'Nintendo Switch', 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/88/Nintendo-Switch-wJoyCons-BlRd-Standing-FL.jpg/500px-Nintendo-Switch-wJoyCons-BlRd-Standing-FL.jpg'),
('FIFA 23', 'PlayStation 5', 'https://upload.wikimedia.org/wikipedia/commons/thumb/7/77/Black_and_white_Playstation_5_base_edition_with_controller.png/500px-Black_and_white_Playstation_5_base_edition_with_controller.png'),
('Minecraft', 'PC', 'https://upload.wikimedia.org/wikipedia/commons/thumb/0/0a/QWERTY_keyboard.jpg/500px-QWERTY_keyboard.jpg'),
('Halo Infinite', 'Xbox Series X', 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/82/Microsoft-Xbox-One-S-Console-wController-L.jpg/500px-Microsoft-Xbox-One-S-Console-wController-L.jpg'),
('Super Mario Odyssey', 'Nintendo Switch', 'https://upload.wikimedia.org/wikipedia/commons/thumb/7/76/Nintendo-Switch-Console-Docked-wJoyConRB.jpg/500px-Nintendo-Switch-Console-Docked-wJoyConRB.jpg'),
('EA Sports FC 24', 'PlayStation 5', 'https://upload.wikimedia.org/wikipedia/commons/thumb/5/59/DualShock_4.jpg/500px-DualShock_4.jpg'),
('Terraria', 'PC', 'https://upload.wikimedia.org/wikipedia/commons/thumb/f/f9/Gamers_Mouse.jpg/500px-Gamers_Mouse.jpg'),
('Call of Duty', 'Xbox Series X', 'https://upload.wikimedia.org/wikipedia/commons/thumb/6/67/Microsoft-Xbox-One-controller.jpg/500px-Microsoft-Xbox-One-controller.jpg');