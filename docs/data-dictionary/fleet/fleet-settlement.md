# Fleet Settlement

Every change to a fleet settlement is written to the audit table with the user id and a timestamp.
Every change to a fleet settlement is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| settlement no | str | 12 |
| fleet ref | str | 10 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| port of loading | str | 5 |
| expiry date | date | 8 |
| effective date | date | 8 |
| updated ts | ts | 26 |
| lien flag | bool | 1 |
| country code | code | 2 |
| reserve amount | dec | 15 |
| broker ref | str | 14 |
| rate pct | dec | 7 |
| peril code | code | 4 |

Owner: Claims team.
