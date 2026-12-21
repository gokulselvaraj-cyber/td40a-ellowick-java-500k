-- Status change capture for the loungecargo tables.
CREATE OR REPLACE FUNCTION fn_loungecargo_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_cargo_lounge_visit_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_loungecargo_enqueue(NEW.id, 'cargo_lounge_visit:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_cargo_lounge_visit_status
  AFTER UPDATE OF status ON vts_cargo_lounge_visit
  FOR EACH ROW EXECUTE FUNCTION fn_vts_cargo_lounge_visit_capture();

CREATE OR REPLACE FUNCTION fn_vts_cargo_special_assistance_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_loungecargo_enqueue(NEW.id, 'cargo_special_assistance:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_cargo_special_assistance_status
  AFTER UPDATE OF status ON vts_cargo_special_assistance
  FOR EACH ROW EXECUTE FUNCTION fn_vts_cargo_special_assistance_capture();
