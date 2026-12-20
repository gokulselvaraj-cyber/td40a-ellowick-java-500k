# Fleet Reconciliation

The nightly batch picks up open fleet reconciliation records and carries them into the bordereau extract.
The nightly batch picks up open fleet reconciliation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| reconciliation no | str | 12 |
| fleet ref | str | 10 |
| effective date | date | 8 |
| insured name | str | 60 |
| expiry date | date | 8 |
| created ts | ts | 26 |
| currency code | code | 3 |
| port of loading | str | 5 |
| cancelled flag | bool | 1 |

Owner: Finance team.
