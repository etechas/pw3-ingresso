# pw3-ingresso
## Marina Estrela Palma
## Thiago Cavalcante Lopes

CREATE TABLE TBL_SESSAO
(
	ID bigint primary key,
	DATA_SESSAO date,
	HORARIO time,
	ID_FILME bigint foreign key references TBL_FILME(ID_FILME),
	preco float,
	sala varchar(5)
);