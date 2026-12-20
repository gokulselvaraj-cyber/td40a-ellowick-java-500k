# Emea Liability Voyage

Every change to a emea liability voyage is written to the audit table with the user id and a timestamp.
Finance reconciles the emea liability voyage totals against the ledger at the end of each period.

| Field | Type | Length |
|---|---|---|
| voyage no | str | 12 |
| liability ref | str | 10 |
| approved flag | bool | 1 |
| remarks | str | 120 |
| currency code | code | 3 |
| created by | str | 12 |
| quantity | int | 9 |
| port of discharge | str | 5 |
| country code | code | 2 |
| treaty ref | str | 12 |
| port of loading | str | 5 |
| lien flag | bool | 1 |
| insured name | str | 60 |

Owner: Underwriting team.
