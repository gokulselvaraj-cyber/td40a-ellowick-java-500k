# Transit Premium

Every change to a transit premium is written to the audit table with the user id and a timestamp.
The nightly batch picks up open transit premium records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| premium no | str | 12 |
| transit ref | str | 16 |
| country code | code | 2 |
| created by | str | 12 |
| sum insured | dec | 15 |
| surveyor ref | str | 12 |
| created ts | ts | 26 |
| broker ref | str | 14 |
| status code | code | 3 |
| line count | int | 5 |
| priority | int | 3 |

Owner: Claims team.
