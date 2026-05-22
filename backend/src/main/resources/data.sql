CREATE TABLE IF NOT EXISTS tb_usuarios (
id       BIGINT          NOT NULL AUTO_INCREMENT,
nome     VARCHAR(100) NOT NULL,
username VARCHAR(100) NOT NULL UNIQUE,
email    VARCHAR(150) NOT NULL UNIQUE,
senha    VARCHAR(255) NOT NULL,
perfil   VARCHAR(50)  NOT NULL,
ativo   BOOLEAN NOT NULL DEFAULT TRUE,
PRIMARY KEY (id)
);


CREATE TABLE IF NOT EXISTS tb_categorias (
id   BIGINT         NOT NULL AUTO_INCREMENT,
nome VARCHAR(100) NOT NULL,
PRIMARY KEY (id)
);


CREATE TABLE IF NOT EXISTS tb_produtos (
id            BIGINT            NOT NULL AUTO_INCREMENT,
id_categoria  BIGINT            NOT NULL,
nome          VARCHAR(150)   NOT NULL,
descricao     TEXT,
tensao        VARCHAR(50),
conectividade VARCHAR(100),
armazenamento VARCHAR(50),
dimensao     VARCHAR(100),
resolucao    VARCHAR(100),
quant_estoque BIGINT			NOT NULL DEFAULT 2,
estoque_min		BIGINT			NOT NULL DEFAULT 1,
ativo   BOOLEAN NOT NULL DEFAULT TRUE,
PRIMARY KEY (id),
CONSTRAINT chk_estoque_min CHECK(quant_estoque >= estoque_min),
CONSTRAINT fk_produto_categoria
FOREIGN KEY (id_categoria) REFERENCES tb_categorias(id)
);


CREATE TABLE IF NOT EXISTS tb_movimentacoes (
id                   BIGINT          NOT NULL AUTO_INCREMENT,
id_usuario           BIGINT          NOT NULL,
id_produto           BIGINT          NOT NULL,
quantidade			 BIGINT		  NOT NULL,
horario_movimentacao DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
tipo_movimentacao    ENUM('ENTRADA', 'SAIDA') NOT NULL,
PRIMARY KEY (id),
CONSTRAINT fk_mov_usuario
FOREIGN KEY (id_usuario) REFERENCES tb_usuarios(id),
CONSTRAINT fk_mov_produto
FOREIGN KEY (id_produto) REFERENCES tb_produtos(id)
);

INSERT IGNORE INTO tb_usuarios (nome, username, email, senha, perfil, ativo) VALUES
('admin', 'admin','admin@gmail.com',   '$2a$10$/d8znbkcE95ldvj7eAGDoO0UvGliIpWRycAR7UJW65Iy3pSsBdi8m', 'ADMIN', true),
('Bruno Costa', 'bruno.costa','bruno.costa@gmail.com', '$2a$10$/d8znbkcE95ldvj7eAGDoO0UvGliIpWRycAR7UJW65Iy3pSsBdi8m', 'OPERADOR', true),
('Carla Souza', 'carla.souza', 'carla.souza@gmail.com', '$2a$10$/d8znbkcE95ldvj7eAGDoO0UvGliIpWRycAR7UJW65Iy3pSsBdi8m', 'OPERADOR', true);

-- ---------------------------------------------

INSERT IGNORE INTO tb_categorias (nome) VALUES
('Eletrônicos'),
('Periféricos'),
('Acessórios');

-- ---------------------------------------------

INSERT IGNORE INTO tb_produtos (id_categoria, nome, descricao, tensao, conectividade, armazenamento, dimensao, resolucao, quant_estoque, estoque_min, ativo) VALUES
(1, 'Monitor LG 27"',   'Monitor Full HD IPS',         'Bivolt',  'HDMI, DisplayPort', NULL,    '614 x 364 x 52 mm', '1920x1080', 7, 2, true),
(2, 'Teclado Mecânico', 'Teclado mecânico switch blue', '5V USB',  'USB-A',             NULL,    '440 x 135 x 40 mm', NULL, 8, 2, true),
(3, 'Suporte Notebook', 'Suporte ajustável em alumínio', NULL,     NULL,                NULL,    '280 x 210 x 15 mm', NULL, 10, 2, true);

-- ---------------------------------------------

INSERT IGNORE INTO tb_movimentacoes (id_usuario, id_produto, quantidade, horario_movimentacao, tipo_movimentacao) VALUES
(1, 1, 5, '2026-05-10 08:30:00', 'ENTRADA'),
(2, 2, 6, '2026-05-11 14:00:00', 'ENTRADA'),
(3, 3, 2, '2026-05-12 09:45:00', 'SAIDA');