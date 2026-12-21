-- Status change capture for the ticketingcharter tables.
CREATE OR REPLACE FUNCTION fn_ticketingcharter_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_charter_booking_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_ticketingcharter_enqueue(NEW.id, 'charter_booking:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_booking_status
  AFTER UPDATE OF status ON vts_charter_booking
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_booking_capture();

CREATE OR REPLACE FUNCTION fn_vts_charter_fare_quote_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_ticketingcharter_enqueue(NEW.id, 'charter_fare_quote:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_charter_fare_quote_status
  AFTER UPDATE OF status ON vts_charter_fare_quote
  FOR EACH ROW EXECUTE FUNCTION fn_vts_charter_fare_quote_capture();
