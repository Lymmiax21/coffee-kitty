SET TIME ZONE 'UTC';

CREATE TABLE balances (
    id uuid NOT NULL PRIMARY KEY,
    created_at timestamp NOT NULL,
    updated_at timestamp NOT NULL,
    user_id uuid NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    amount_in_cents bigint NOT NULL DEFAULT 0 CHECK (amount_in_cents >= 0),
    CONSTRAINT uq_balances_user UNIQUE (user_id)
);
