

CREATE SEQUENCE sq_usuario START 1;
CREATE SEQUENCE sq_skill START 1;
CREATE SEQUENCE sq_usuario_skill START 1;



CREATE TABLE usuario (
    id INTEGER PRIMARY KEY DEFAULT nextval('sq_usuario'),
    login VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL
);



CREATE TABLE skill (
    id INTEGER PRIMARY KEY DEFAULT nextval('sq_skill'),
    nome VARCHAR(100) UNIQUE NOT NULL,
    descricao VARCHAR(255),
    imagem_url VARCHAR(255)
);



CREATE TABLE usuario_skill (
    id INTEGER PRIMARY KEY DEFAULT nextval('sq_usuario_skill'),
    usuario_id INTEGER NOT NULL,
    skill_id INTEGER NOT NULL,
    level VARCHAR(50) NOT NULL,

    CONSTRAINT uk_usuario_skill
        UNIQUE (usuario_id, skill_id),

    CONSTRAINT fk_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuario(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_skill
        FOREIGN KEY (skill_id)
        REFERENCES skill(id)
        ON DELETE CASCADE
);




INSERT INTO skill (
    nome,
    descricao,
    imagem_url
) VALUES
(
    'Java',
    'Linguagem Java',
    'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg'
),
(
    'Spring Boot',
    'Framework Java',
    'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/spring/spring-original.svg'
),
(
    'React',
    'Biblioteca JavaScript',
    'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/react/react-original.svg'
),
(
    'PostgreSQL',
    'Banco de Dados Relacional',
    'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/postgresql/postgresql-original.svg'
),
(
    'Docker',
    'Containerização',
    'https://cdn.jsdelivr.net/gh/devicons/devicon/icons/docker/docker-original.svg'
);


