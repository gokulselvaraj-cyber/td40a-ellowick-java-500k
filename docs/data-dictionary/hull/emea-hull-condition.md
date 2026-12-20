# Emea Hull Condition

The nightly batch picks up open emea hull condition records and carries them into the bordereau extract.
Underwriting authority limits apply to the emea hull condition; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| condition no | str | 12 |
| hull ref | str | 12 |
| broker ref | str | 14 |
| peril code | code | 4 |
| port of discharge | str | 5 |
| status code | code | 3 |
| created by | str | 12 |
| voyage ref | str | 16 |
| expiry date | date | 8 |

Owner: Finance team.
