-- Status change capture for the flightopscargo tables.
CREATE OR REPLACE FUNCTION fn_flightopscargo_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_cargo_flight_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_flightopscargo_enqueue(NEW.id, 'cargo_flight:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_cargo_flight_status
  AFTER UPDATE OF status ON vts_cargo_flight
  FOR EACH ROW EXECUTE FUNCTION fn_vts_cargo_flight_capture();

CREATE OR REPLACE FUNCTION fn_vts_cargo_rotation_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_flightopscargo_enqueue(NEW.id, 'cargo_rotation:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_cargo_rotation_status
  AFTER UPDATE OF status ON vts_cargo_rotation
  FOR EACH ROW EXECUTE FUNCTION fn_vts_cargo_rotation_capture();
