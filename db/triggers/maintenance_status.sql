-- Status change capture for the maintenance tables.
CREATE OR REPLACE FUNCTION fn_maintenance_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_work_package_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_maintenance_enqueue(NEW.id, 'work_package:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_work_package_status
  AFTER UPDATE OF status ON vts_work_package
  FOR EACH ROW EXECUTE FUNCTION fn_vts_work_package_capture();

CREATE OR REPLACE FUNCTION fn_vts_defect_report_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_maintenance_enqueue(NEW.id, 'defect_report:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_defect_report_status
  AFTER UPDATE OF status ON vts_defect_report
  FOR EACH ROW EXECUTE FUNCTION fn_vts_defect_report_capture();
