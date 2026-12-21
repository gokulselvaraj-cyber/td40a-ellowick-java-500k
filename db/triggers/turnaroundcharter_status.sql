-- Status change capture for the turnaroundcharter tables.
CREATE OR REPLACE FUNCTION fn_turnaroundcharter_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_charter_turnaround_task_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_turnaroundcharter_enqueue(NEW.id, 'charter_turnaround_task:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_turnaround_task_status
  AFTER UPDATE OF status ON vts_charter_turnaround_task
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_turnaround_task_capture();

CREATE OR REPLACE FUNCTION fn_vts_charter_fuel_order_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_turnaroundcharter_enqueue(NEW.id, 'charter_fuel_order:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_fuel_order_status
  AFTER UPDATE OF status ON vts_charter_fuel_order
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_fuel_order_capture();
