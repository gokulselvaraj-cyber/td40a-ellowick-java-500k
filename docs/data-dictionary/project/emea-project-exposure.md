# Emea Project Exposure

Every change to a emea project exposure is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea project exposure records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| exposure no | str | 12 |
| project ref | str | 16 |
| sum insured | dec | 15 |
| rate pct | dec | 7 |
| country code | code | 2 |
| settlement date | date | 8 |
| status code | code | 3 |
| container count | int | 5 |
| lien flag | bool | 1 |
| expiry date | date | 8 |
| gross amount | dec | 15 |

Owner: Reinsurance team.
