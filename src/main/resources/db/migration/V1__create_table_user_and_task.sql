CREATE TABLE tb_user
(
    id         SERIAL PRIMARY KEY ,
    name       VARCHAR(100) NOT NULL,
    email      TEXT         NOT NULL UNIQUE,
    password   VARCHAR(100) NOT NULL,
    date_birth TIMESTAMP    NOT NULL,
    age        INT
);
CREATE TABLE tb_task
(
    id          SERIAL PRIMARY KEY ,
    user_id     INT       NOT NULL,
    name        TEXT      NOT NULL,
    description TEXT,
    start_date  TIMESTAMP NOT NULL,
    end_date    TIMESTAMP NOT NULL,
    CONSTRAINT fk_user_task
        FOREIGN KEY (user_id)
            REFERENCES tb_user (id)
            ON DELETE CASCADE
);