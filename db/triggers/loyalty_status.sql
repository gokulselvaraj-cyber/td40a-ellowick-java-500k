-- Status change capture for the loyalty tables.
CREATE OR REPLACE FUNCTION fn_loyalty_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_frequent_flyer_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_loyalty_enqueue(NEW.id, 'frequent_flyer:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_frequent_flyer_status
  AFTER UPDATE OF status ON vts_frequent_flyer
  FOR EACH ROW EXECUTE FUNCTION fn_vts_frequent_flyer_capture();

CREATE OR REPLACE FUNCTION fn_vts_mileage_accrual_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_loyalty_enqueue(NEW.id, 'mileage_accrual:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_mileage_accrual_status
  AFTER UPDATE OF status ON vts_mileage_accrual
  FOR EACH ROW EXECUTE FUNCTION fn_vts_mileage_accrual_capture();
