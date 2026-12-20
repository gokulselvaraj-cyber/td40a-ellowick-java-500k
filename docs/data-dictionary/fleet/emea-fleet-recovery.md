# Emea Fleet Recovery

Underwriting authority limits apply to the emea fleet recovery; amounts above the limit go to a referral queue.
The nightly batch picks up open emea fleet recovery records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| recovery no | str | 12 |
| fleet ref | str | 12 |
| peril code | code | 4 |
| container count | int | 5 |
| quantity | int | 9 |
| created ts | ts | 26 |
| surveyor ref | str | 12 |
| insured name | str | 60 |
| reserve amount | dec | 15 |
| country code | code | 2 |
| broker ref | str | 14 |
| net amount | dec | 15 |

Owner: Reinsurance team.
