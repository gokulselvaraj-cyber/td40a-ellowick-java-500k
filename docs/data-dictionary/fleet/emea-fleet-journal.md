# Emea Fleet Journal

Every change to a emea fleet journal is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the emea fleet journal; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| journal no | str | 12 |
| fleet ref | str | 16 |
| expiry date | date | 8 |
| status code | code | 3 |
| cargo class | code | 4 |
| sum insured | dec | 15 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| gross weight kg | dec | 11 |
| country code | code | 2 |

Owner: Underwriting team.
