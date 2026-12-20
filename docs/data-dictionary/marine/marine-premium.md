# Marine Premium

The nightly batch picks up open marine premium records and carries them into the bordereau extract.
Every change to a marine premium is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| marine ref | str | 12 |
| port of discharge | str | 5 |
| gross amount | dec | 15 |
| lien flag | bool | 1 |
| surveyor ref | str | 12 |
| rate pct | dec | 7 |
| created by | str | 12 |
| voyage ref | str | 16 |
| status code | code | 3 |
| expiry date | date | 8 |
| remarks | str | 120 |
| country code | code | 2 |
| vessel name | str | 40 |

Owner: Reinsurance team.
