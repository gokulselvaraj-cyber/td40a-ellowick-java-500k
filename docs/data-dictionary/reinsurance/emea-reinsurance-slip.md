# Emea Reinsurance Slip

The nightly batch picks up open emea reinsurance slip records and carries them into the bordereau extract.
Finance reconciles the emea reinsurance slip totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| reinsurance ref | str | 10 |
| country code | code | 2 |
| line count | int | 5 |
| reserve amount | dec | 15 |
| port of discharge | str | 5 |
| created by | str | 12 |
| quantity | int | 9 |
| status code | code | 3 |
| contact email | str | 80 |
| vessel name | str | 40 |
| peril code | code | 4 |
| port of loading | str | 5 |

Owner: Claims team.
