-- Status change capture for the controlcharter tables.
CREATE OR REPLACE FUNCTION fn_controlcharter_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_charter_flight_plan_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_controlcharter_enqueue(NEW.id, 'charter_flight_plan:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_flight_plan_status
  AFTER UPDATE OF status ON vts_charter_flight_plan
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_flight_plan_capture();

CREATE OR REPLACE FUNCTION fn_vts_charter_weather_brief_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_controlcharter_enqueue(NEW.id, 'charter_weather_brief:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_weather_brief_status
  AFTER UPDATE OF status ON vts_charter_weather_brief
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_weather_brief_capture();
