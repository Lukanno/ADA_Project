-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;
-- Garante que o H2 salve os ENUMs como STRINGS (VARCHAR)

-- Inserir as Salas iniciais
-- id, nome, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela

INSERT INTO Sala (id, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela) VALUES (1, 80, 10, 8, 'VIDEO_2D');
INSERT INTO Sala (id, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela) VALUES (2, 150, 12, 12, 'VIDEO_3D');
INSERT INTO Sala (id, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela) VALUES (3, 150, 12, 12, 'VIDEO_3D');
INSERT INTO Sala (id, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela) VALUES (4, 150, 12, 12, 'VIDEO_3D');
INSERT INTO Sala (id, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela) VALUES (5, 150, 12, 12, 'VIDEO_3D');
INSERT INTO Sala (id, capacidadeMaxima, numeroFileiras, numeroColunas, tipoTela) VALUES (6, 150, 12, 12, 'VIDEO_3D');
