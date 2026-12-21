-- Status change capture for the control tables.
CREATE OR REPLACE FUNCTION fn_control_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_flight_plan_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_control_enqueue(NEW.id, 'flight_plan:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_flight_plan_status
  AFTER UPDATE OF status ON vts_flight_plan
  FOR EACH ROW EXECUTE FUNCTION fn_vts_flight_plan_capture();

CREATE OR REPLACE FUNCTION fn_vts_weather_brief_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_control_enqueue(NEW.id, 'weather_brief:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_weather_brief_status
  AFTER UPDATE OF status ON vts_weather_brief
  FOR EACH ROW EXECUTE FUNCTION fn_vts_weather_brief_capture();
