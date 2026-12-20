# Emea Liability Audit

Every change to a emea liability audit is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea liability audit; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| audit no | str | 12 |
| liability ref | str | 10 |
| peril code | code | 4 |
| lien flag | bool | 1 |
| settlement date | date | 8 |
| cancelled flag | bool | 1 |
| country code | code | 2 |
| rate pct | dec | 7 |
| port of discharge | str | 5 |
| sum insured | dec | 15 |
| tax amount | dec | 13 |
| cargo class | code | 4 |
| updated ts | ts | 26 |

Owner: Underwriting team.
