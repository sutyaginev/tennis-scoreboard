CREATE TABLE players
(
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) UNIQUE NOT NULL,

    CHECK (TRIM(name) != '')
);

CREATE TABLE  matches
(
    id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    player1 BIGINT NOT NULL,
    player2 BIGINT NOT NULL,
    winner  BIGINT NOT NULL,

    CONSTRAINT fk_player1 FOREIGN KEY (player1) REFERENCES players (id),
    CONSTRAINT fk_player2 FOREIGN KEY (player2) REFERENCES players (id),
    CONSTRAINT fk_winner FOREIGN KEY (winner) REFERENCES players (id),
    CHECK (winner IN (player1, player2)),
    CHECK (player1 != player2)
);

