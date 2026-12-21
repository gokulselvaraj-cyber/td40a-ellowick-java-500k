-- Status change capture for the turnaroundcargo tables.
CREATE OR REPLACE FUNCTION fn_turnaroundcargo_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_cargo_turnaround_task_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_turnaroundcargo_enqueue(NEW.id, 'cargo_turnaround_task:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_cargo_turnaround_task_status
  AFTER UPDATE OF status ON vts_cargo_turnaround_task
  FOR EACH ROW EXECUTE FUNCTION fn_vts_cargo_turnaround_task_capture();

CREATE OR REPLACE FUNCTION fn_vts_cargo_fuel_order_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_turnaroundcargo_enqueue(NEW.id, 'cargo_fuel_order:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_cargo_fuel_order_status
  AFTER UPDATE OF status ON vts_cargo_fuel_order
  FOR EACH ROW EXECUTE FUNCTION fn_vts_cargo_fuel_order_capture();
