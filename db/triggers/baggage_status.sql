-- Status change capture for the baggage tables.
CREATE OR REPLACE FUNCTION fn_baggage_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_baggage_item_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_baggage_enqueue(NEW.id, 'baggage_item:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_baggage_item_status
  AFTER UPDATE OF status ON vts_baggage_item
  FOR EACH ROW EXECUTE FUNCTION fn_vts_baggage_item_capture();

CREATE OR REPLACE FUNCTION fn_vts_claim_ticket_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_baggage_enqueue(NEW.id, 'claim_ticket:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_claim_ticket_status
  AFTER UPDATE OF status ON vts_claim_ticket
  FOR EACH ROW EXECUTE FUNCTION fn_vts_claim_ticket_capture();
