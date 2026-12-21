-- Status change capture for the crewcharter tables.
CREATE OR REPLACE FUNCTION fn_crewcharter_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_charter_crew_pairing_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_crewcharter_enqueue(NEW.id, 'charter_crew_pairing:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_crew_pairing_status
  AFTER UPDATE OF status ON vts_charter_crew_pairing
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_crew_pairing_capture();

CREATE OR REPLACE FUNCTION fn_vts_charter_crew_member_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_crewcharter_enqueue(NEW.id, 'charter_crew_member:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_crew_member_status
  AFTER UPDATE OF status ON vts_charter_crew_member
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_crew_member_capture();
