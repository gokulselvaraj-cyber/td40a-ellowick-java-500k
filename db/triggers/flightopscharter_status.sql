-- Status change capture for the flightopscharter tables.
CREATE OR REPLACE FUNCTION fn_flightopscharter_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_charter_flight_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_flightopscharter_enqueue(NEW.id, 'charter_flight:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_flight_status
  AFTER UPDATE OF status ON vts_charter_flight
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_flight_capture();

CREATE OR REPLACE FUNCTION fn_vts_charter_rotation_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_flightopscharter_enqueue(NEW.id, 'charter_rotation:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_rotation_status
  AFTER UPDATE OF status ON vts_charter_rotation
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_rotation_capture();
