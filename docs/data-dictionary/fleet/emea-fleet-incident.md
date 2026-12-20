# Emea Fleet Incident

Underwriting authority limits apply to the emea fleet incident; amounts above the limit go to a referral queue.
The nightly batch picks up open emea fleet incident records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| incident no | str | 12 |
| fleet ref | str | 10 |
| port of loading | str | 5 |
| deductible amount | dec | 15 |
| quantity | int | 9 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| effective date | date | 8 |
| cancelled flag | bool | 1 |
| net amount | dec | 15 |

Owner: Claims team.
