-- BANCO OFICINA MECÂNICA
CREATE DATABASE oficina_db;
USE oficina_db;

-- ============================================
-- 1. TABELA: CLIENTES
-- ============================================
CREATE TABLE clientes (
    cliente_id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100),
    cpf VARCHAR(14),
    telefone VARCHAR(15),
    endereco VARCHAR(200),
    data_cadastro DATE
);

-- ============================================
-- 2. TABELA: VEICULOS
-- ============================================
CREATE TABLE veiculos (
    veiculo_id INT PRIMARY KEY AUTO_INCREMENT,
    placa VARCHAR(10),
    marca VARCHAR(50),
    modelo VARCHAR(50),
    ano INT,
    cliente_id INT,
    FOREIGN KEY (cliente_id) REFERENCES clientes(cliente_id)
);


-- 3. TABELA: MECANICOS
CREATE TABLE mecanicos (
    mecanico_id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100),
    cpf VARCHAR(14),
    telefone VARCHAR(15),
    especialidade VARCHAR(50)
);


-- 4. TABELA: PECAS
CREATE TABLE pecas (
    peca_id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100),
    descricao TEXT,
    preco DECIMAL(10,2),
    quantidade INT
);

-- ============================================
-- 5. TABELA: SERVICOS
-- ============================================
CREATE TABLE servicos (
    servico_id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100),
    descricao TEXT,
    preco DECIMAL(10,2),
    tempo_estimado INT
);

-- ============================================
-- 6. TABELA: ORDENS DE SERVIÇO
-- ============================================
CREATE TABLE ordens_servico (
    ordem_id INT PRIMARY KEY AUTO_INCREMENT,
    data_abertura DATE,
    status VARCHAR(20),
    veiculo_id INT,
    mecanico_id INT,
    valor_total DECIMAL(10,2),
    FOREIGN KEY (veiculo_id) REFERENCES veiculos(veiculo_id),
    FOREIGN KEY (mecanico_id) REFERENCES mecanicos(mecanico_id)
);

-- ============================================
-- 7. TABELA: ITENS DA ORDEM
-- ============================================
CREATE TABLE itens_ordem (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    ordem_id INT,
    peca_id INT NULL,
    servico_id INT NULL,
    quantidade INT,
    FOREIGN KEY (ordem_id) REFERENCES ordens_servico(ordem_id),
    FOREIGN KEY (peca_id) REFERENCES pecas(peca_id),
    FOREIGN KEY (servico_id) REFERENCES servicos(servico_id)
);

-- ============================================
-- INSERTS BÁSICOS PARA TESTE
-- ============================================

-- Clientes
INSERT INTO clientes (nome, cpf, telefone, endereco, data_cadastro) VALUES
('João Silva', '123.456.789-00', '(11) 9999-8888', 'Rua A, 100', '2024-01-01'),
('Maria Santos', '987.654.321-00', '(11) 9777-6666', 'Rua B, 200', '2024-01-02'),
('Pedro Oliveira', '456.789.123-00', '(11) 9888-7777', 'Rua C, 300', '2024-01-03'),
('Ana Costa', '321.654.987-00', '(11) 9666-5555', 'Rua D, 400', '2024-01-04');

-- Veículos
INSERT INTO veiculos (placa, marca, modelo, ano, cliente_id) VALUES
('ABC-1234', 'Ford', 'Fiesta', 2020, 1),
('XYZ-5678', 'Volkswagen', 'Gol', 2019, 2),
('DEF-9012', 'Chevrolet', 'Onix', 2021, 3),
('GHI-3456', 'Fiat', 'Argo', 2022, 4),
('JKL-7890', 'Honda', 'Civic', 2020, 1);

-- Mecânicos
INSERT INTO mecanicos (nome, cpf, telefone, especialidade) VALUES
('Carlos Souza', '111.222.333-44', '(11) 9555-4444', 'Motor'),
('Ana Lima', '555.666.777-88', '(11) 9444-3333', 'Freios'),
('Roberto Alves', '999.888.777-66', '(11) 9333-2222', 'Suspensão'),
('Fernanda Costa', '444.333.222-11', '(11) 9222-1111', 'Elétrica');

-- Peças
INSERT INTO pecas (nome, descricao, preco, quantidade) VALUES
('Filtro de Óleo', 'Filtro para motor 1.0', 25.90, 50),
('Pastilha de Freio', 'Pastilha dianteira', 120.00, 30),
('Óleo 5W30', 'Óleo sintético 1L', 35.00, 100),
('Disco de Freio', 'Disco de freio dianteiro', 180.00, 20),
('Velas de Ignição', 'Jogo com 4 velas', 85.00, 40),
('Filtro de Ar', 'Filtro de ar do motor', 45.00, 35);

-- Serviços
INSERT INTO servicos (nome, descricao, preco, tempo_estimado) VALUES
('Troca de Óleo', 'Troca de óleo e filtro', 80.00, 1),
('Alinhamento', 'Alinhamento 3D', 100.00, 1),
('Troca de Pastilhas', 'Troca de pastilhas de freio', 150.00, 2),
('Balanceamento', 'Balanceamento de rodas', 80.00, 1),
('Troca de Velas', 'Troca de velas de ignição', 120.00, 1),
('Diagnóstico Eletrônico', 'Leitura de códigos de erro', 90.00, 1);

-- Ordem de Serviço 1
INSERT INTO ordens_servico (data_abertura, status, veiculo_id, mecanico_id, valor_total) 
VALUES ('2024-01-10', 'CONCLUIDA', 1, 1, 245.90);

-- Itens da Ordem 1
INSERT INTO itens_ordem (ordem_id, peca_id, servico_id, quantidade) VALUES
(1, 1, NULL, 1),   -- Filtro de óleo
(1, 3, NULL, 4),   -- 4L de óleo
(1, NULL, 1, 1);   -- Serviço troca de óleo

-- Ordem de Serviço 2
INSERT INTO ordens_servico (data_abertura, status, veiculo_id, mecanico_id, valor_total) 
VALUES ('2024-01-15', 'EM ANDAMENTO', 2, 2, 270.00);

-- Itens da Ordem 2
INSERT INTO itens_ordem (ordem_id, peca_id, servico_id, quantidade) VALUES
(2, 2, NULL, 1),   -- Pastilha de freio
(2, NULL, 3, 1);   -- Serviço troca de pastilhas

-- Ordem de Serviço 3
INSERT INTO ordens_servico (data_abertura, status, veiculo_id, mecanico_id, valor_total) 
VALUES ('2024-01-20', 'ABERTA', 3, 3, 330.00);

-- Itens da Ordem 3
INSERT INTO itens_ordem (ordem_id, peca_id, servico_id, quantidade) VALUES
(3, 5, NULL, 1),   -- Velas de ignição
(3, NULL, 5, 1),   -- Serviço troca de velas
(3, NULL, 2, 1);   -- Alinhamento

-- Ordem de Serviço 4
INSERT INTO ordens_servico (data_abertura, status, veiculo_id, mecanico_id, valor_total) 
VALUES ('2024-01-22', 'AGUARDANDO', 4, 4, 90.00);

-- Itens da Ordem 4
INSERT INTO itens_ordem (ordem_id, peca_id, servico_id, quantidade) VALUES
(4, NULL, 6, 1);   -- Diagnóstico eletrônico

-- Mostrar dados inseridos
SELECT '=== CLIENTES ===' AS '';
SELECT * FROM clientes;

SELECT '=== VEÍCULOS ===' AS '';
SELECT * FROM veiculos;

SELECT '=== MECÂNICOS ===' AS '';
SELECT * FROM mecanicos;

SELECT '=== PEÇAS ===' AS '';
SELECT * FROM pecas;

SELECT '=== SERVIÇOS ===' AS '';
SELECT * FROM servicos;

SELECT '=== ORDENS DE SERVIÇO ===' AS '';
SELECT * FROM ordens_servico;

SELECT '=== ITENS DA ORDEM ===' AS '';
SELECT * FROM itens_ordem;