# Reinsurance Statement

The nightly batch picks up open reinsurance statement records and carries them into the bordereau extract.
The nightly batch picks up open reinsurance statement records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| statement no | str | 12 |
| reinsurance ref | str | 12 |
| port of discharge | str | 5 |
| insured name | str | 60 |
| vessel name | str | 40 |
| country code | code | 2 |
| status code | code | 3 |
| currency code | code | 3 |
| surveyor ref | str | 12 |
| cancelled flag | bool | 1 |

Owner: Operations team.
