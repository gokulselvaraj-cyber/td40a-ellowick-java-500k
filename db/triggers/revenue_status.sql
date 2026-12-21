-- Status change capture for the revenue tables.
CREATE OR REPLACE FUNCTION fn_revenue_enqueue(ref_id VARCHAR, note VARCHAR) RETURNS void AS $$
BEGIN
  INSERT INTO vts_change_outbox (entity_ref, change_note) VALUES (ref_id, note);
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION fn_vts_revenue_coupon_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_revenue_enqueue(NEW.id, 'revenue_coupon:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_revenue_coupon_status
  AFTER UPDATE OF status ON vts_revenue_coupon
  FOR EACH ROW EXECUTE FUNCTION fn_vts_revenue_coupon_capture();

CREATE OR REPLACE FUNCTION fn_vts_commission_statement_capture() RETURNS trigger AS $$
BEGIN
  IF NEW.status IS DISTINCT FROM OLD.status THEN
    PERFORM fn_revenue_enqueue(NEW.id, 'commission_statement:' || OLD.status || '>' || NEW.status);
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_vts_commission_statement_status
  AFTER UPDATE OF status ON vts_commission_statement
  FOR EACH ROW EXECUTE FUNCTION fn_vts_commission_statement_capture();
