# Transit Treaty

The nightly batch picks up open transit treaty records and carries them into the bordereau extract.
Every change to a transit treaty is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| transit ref | str | 16 |
| voyage ref | str | 16 |
| port of discharge | str | 5 |
| country code | code | 2 |
| priority | int | 3 |
| treaty ref | str | 12 |
| created by | str | 12 |
| container count | int | 5 |
| gross weight kg | dec | 11 |
| gross amount | dec | 15 |

Owner: Operations team.
