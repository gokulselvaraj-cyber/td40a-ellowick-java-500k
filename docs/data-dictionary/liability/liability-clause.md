# Liability Clause

Underwriting authority limits apply to the liability clause; amounts above the limit go to a referral queue.
The liability clause is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| clause no | str | 12 |
| liability ref | str | 16 |
| sum insured | dec | 15 |
| treaty ref | str | 12 |
| reserve amount | dec | 15 |
| currency code | code | 3 |
| insured name | str | 60 |
| status code | code | 3 |
| rate pct | dec | 7 |

Owner: Claims team.
