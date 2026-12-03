USE cinema;

SHOW TABLES;

CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    telefone VARCHAR(20)
);


CREATE TABLE filme (
    id_filme INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    genero VARCHAR(50),
    classificacao VARCHAR(20),
    duracao INT
);



CREATE TABLE sala (
    id_sala INT AUTO_INCREMENT PRIMARY KEY,
    numero INT NOT NULL,
    capacidade INT NOT NULL,
    tipo VARCHAR(50)
);

INSERT INTO filme (titulo, genero, classificacao, duracao) VALUES
('Divertida Mente 2', 'Animacao', 'Livre', 96),
('Vingadores Ultimato', 'Acao', '12 anos', 181),
('Titanic', 'Romance', '12 anos', 194),
('Minha Mae e uma Peca', 'Comedia', '12 anos', 84),
('Jurassic World', 'Aventura', '12 anos', 124);

INSERT INTO sala (numero, capacidade, tipo) VALUES
(1, 100, 'Tradicional'),
(2, 80, '3D'),
(3, 60, 'VIP'),
(4, 120, 'Tradicional'),
(5, 90, '3D');


INSERT INTO sessao (data, horario, id_filme, id_sala) VALUES
('2026-12-04', '14:00:00', 1, 1),
('2026-12-04', '16:30:00', 2, 2),
('2026-12-04', '18:00:00', 3, 3),
('2026-12-04', '19:30:00', 4, 4),
('2026-12-04', '21:00:00', 5, 5);


INSERT INTO ingresso (valor, tipo, id_cliente, id_sessao) VALUES
(30.00, 'Inteira', 1, 1),
(15.00, 'Meia-entrada', 2, 2),
(30.00, 'Inteira', 3, 3),
(15.00, 'Meia-entrada', 4, 4),
(30.00, 'Inteira', 5, 5);

SELECT * FROM cliente;
SELECT * FROM filme;
SELECT * FROM sala;
SELECT * FROM sessao;
SELECT * FROM ingresso;
SELECT * FROM pagamento;

INSERT INTO pagamento (valor, forma_pagamento, status, id_ingresso) VALUES
(30.00, 'Pix', 'Aprovado', 1),
(15.00, 'Cartao', 'Aprovado', 2),
(30.00, 'Dinheiro', 'Aprovado', 3),
(15.00, 'Pix', 'Aprovado', 4),
(30.00, 'Cartao', 'Aprovado', 5);


