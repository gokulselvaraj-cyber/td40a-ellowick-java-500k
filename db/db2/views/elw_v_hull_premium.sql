-- View ELW.V_HULL_PREMIUM: read-only projection of hull premium for the portal and reporting
CREATE VIEW ELW.V_HULL_PREMIUM AS
  SELECT t.PREMIUM_NO,
         t.HULL_REF,
         t.SURVEYOR_REF,
         t.CONTACT_EMAIL,
         t.REMARKS,
         t.STATUS_CODE,
         t.PRIORITY,
         t.EFFECTIVE_DATE,
         CASE WHEN t.STATUS_CODE = 'C' THEN 'CLOSED' ELSE 'OPEN' END AS STATE_TEXT
    FROM ELW.HULL_PREMIUM t
   WHERE t.PREMIUM_NO IS NOT NULL
;

GRANT SELECT ON ELW.V_HULL_PREMIUM TO ELWREAD;
