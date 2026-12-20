# Emea Broker Quote

The nightly batch picks up open emea broker quote records and carries them into the bordereau extract.
Underwriting authority limits apply to the emea broker quote; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| quote no | str | 12 |
| broker ref | str | 10 |
| status code | code | 3 |
| port of discharge | str | 5 |
| net amount | dec | 15 |
| updated ts | ts | 26 |
| peril code | code | 4 |
| insured name | str | 60 |
| country code | code | 2 |

Owner: Underwriting team.
