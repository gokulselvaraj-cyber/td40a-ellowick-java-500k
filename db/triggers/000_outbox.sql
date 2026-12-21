-- Change outbox filled by the status triggers in this folder (PL/pgSQL).
CREATE TABLE vts_change_outbox (
  entity_ref VARCHAR(64) NOT NULL,
  change_note VARCHAR(200) NOT NULL,
  noted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
