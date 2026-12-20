# Offshore Exclusion

The nightly batch picks up open offshore exclusion records and carries them into the bordereau extract.
Every change to a offshore exclusion is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| exclusion no | str | 12 |
| offshore ref | str | 12 |
| created by | str | 12 |
| contact email | str | 80 |
| deductible amount | dec | 15 |
| peril code | code | 4 |
| insured name | str | 60 |
| expiry date | date | 8 |
| container count | int | 5 |

Owner: Underwriting team.
