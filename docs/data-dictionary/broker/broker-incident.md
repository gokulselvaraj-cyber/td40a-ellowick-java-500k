# Broker Incident

The nightly batch picks up open broker incident records and carries them into the bordereau extract.
The nightly batch picks up open broker incident records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| broker ref | str | 10 |
| created ts | ts | 26 |
| expiry date | date | 8 |
| effective date | date | 8 |
| currency code | code | 3 |
| status code | code | 3 |
| settlement date | date | 8 |
| tax amount | dec | 13 |
| deductible amount | dec | 15 |
| country code | code | 2 |

Owner: Reinsurance team.
