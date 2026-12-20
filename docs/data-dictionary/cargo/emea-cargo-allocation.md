# Emea Cargo Allocation

Every change to a emea cargo allocation is written to the audit table with the user id and a timestamp.
The nightly batch picks up open emea cargo allocation records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| allocation no | str | 12 |
| cargo ref | str | 16 |
| status code | code | 3 |
| rate pct | dec | 7 |
| gross amount | dec | 15 |
| broker ref | str | 14 |
| surveyor ref | str | 12 |
| sum insured | dec | 15 |
| container count | int | 5 |

Owner: Reinsurance team.
