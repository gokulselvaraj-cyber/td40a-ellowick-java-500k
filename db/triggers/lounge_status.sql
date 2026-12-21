-- Status change capture for the lounge tables.
CREATE OR REPLACE FUNCTION fn_lounge_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_lounge_visit_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_lounge_enqueue(NEW.id, 'lounge_visit:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_lounge_visit_status
  AFTER UPDATE OF status ON vts_lounge_visit
  FOR EACH ROW EXECUTE FUNCTION fn_vts_lounge_visit_capture();

CREATE OR REPLACE FUNCTION fn_vts_special_assistance_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_lounge_enqueue(NEW.id, 'special_assistance:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_special_assistance_status
  AFTER UPDATE OF status ON vts_special_assistance
  FOR EACH ROW EXECUTE FUNCTION fn_vts_special_assistance_capture();
