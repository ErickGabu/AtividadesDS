CREATE TABLE alunos(
id_alunos serial PRIMARY KEY,
nome varchar(150),
cpf varchar(15)
);
SELECT * FROM alunos;
UPDATE alunos SET nome = 'plinio',
cpf = '22',
id_alunos = 1 WHERE id_alunos = 4;