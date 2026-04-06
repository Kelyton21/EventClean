ALTER TABLE event ADD COLUMN identificador VARCHAR(10);
UPDATE event SET identificador = 'EVT' || LPAD(id::text, 3, '0') WHERE identificador IS NULL;
ALTER TABLE event ALTER COLUMN identificador SET NOT NULL;
ALTER TABLE event ADD CONSTRAINT uk_event_identificador UNIQUE (identificador);