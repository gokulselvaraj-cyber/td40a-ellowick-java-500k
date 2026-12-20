# Emea Marine Port

Finance reconciles the emea marine port totals against the ledger at the end of each period.
The nightly batch picks up open emea marine port records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| port no | str | 12 |
| marine ref | str | 10 |
| contact email | str | 80 |
| created ts | ts | 26 |
| vessel name | str | 40 |
| expiry date | date | 8 |
| container count | int | 5 |
| cancelled flag | bool | 1 |
| settlement date | date | 8 |
| updated ts | ts | 26 |

Owner: Finance team.
