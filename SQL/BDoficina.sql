
create database oficina_mecanica;
use oficina_mecanica;

create table cliente (
    cliente_id int auto_increment primary key,
    nome varchar(100) not null,
    cpf varchar(14) unique not null,
    telefone varchar(20),
    estado varchar(50),
    cidade varchar(50),
    rua varchar(100),
    data_cadastro date
);

create table veiculo (
    veiculo_id int auto_increment primary key,
    placa varchar(10) unique not null,
    marca varchar(50),
    modelo varchar(50),
    ano int,
    cliente_id int not null,
    foreign key (cliente_id) references cliente(cliente_id)
);

create table mecanico (
    mecanico_id int auto_increment primary key,
    nome varchar(100) not null,
    cpf varchar(14) unique not null,
    telefone varchar(20),
    especialidade varchar(100)
);

create table ordem_servico (
    ordem_id int auto_increment primary key,
    data_abertura date not null,
    status varchar(50),
    valor_total decimal(10,2),
    veiculo_id int not null,
    mecanico_id int not null,
    foreign key (veiculo_id) references veiculo(veiculo_id),
    foreign key (mecanico_id) references mecanico(mecanico_id)
);

create table peca (
    peca_id int auto_increment primary key,
    nome varchar(100) not null,
    descricao text,
    preco decimal(10,2) not null,
    quantidade_estoque int not null
);

create table servico (
    servico_id int auto_increment primary key,
    nome varchar(100) not null,
    descricao text,
    preco decimal(10,2) not null,
    tempo_estimado varchar(50)
);

create table ordem_peca (
    ordem_id int not null,
    peca_id int not null,
    quantidade int not null,
    primary key (ordem_id, peca_id),
    foreign key (ordem_id) references ordem_servico(ordem_id),
    foreign key (peca_id) references peca(peca_id)
);

create table ordem_servico_item (
    ordem_id int not null,
    servico_id int not null,
    primary key (ordem_id, servico_id),
    foreign key (ordem_id) references ordem_servico(ordem_id),
    foreign key (servico_id) references servico(servico_id)
);

-- Cliente
select * from cliente;

-- Veiculo
select * from veiculo;

-- Mecânico
select * from mecanico;

-- Ordem Serviço
select * from ordem_servico;

-- Peça
select * from peca;

-- Serviço
select * from servico;

-- Ordem Peça
select * from ordem_peca;

-- Ordem Serviço Peça
select * from ordem_servico_item;


