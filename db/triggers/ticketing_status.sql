-- Status change capture for the ticketing tables.
CREATE OR REPLACE FUNCTION fn_ticketing_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_booking_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_ticketing_enqueue(NEW.id, 'booking:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_booking_status
  AFTER UPDATE OF status ON vts_booking
  FOR EACH ROW EXECUTE FUNCTION fn_vts_booking_capture();

CREATE OR REPLACE FUNCTION fn_vts_fare_quote_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_ticketing_enqueue(NEW.id, 'fare_quote:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_fare_quote_status
  AFTER UPDATE OF status ON vts_fare_quote
  FOR EACH ROW EXECUTE FUNCTION fn_vts_fare_quote_capture();
