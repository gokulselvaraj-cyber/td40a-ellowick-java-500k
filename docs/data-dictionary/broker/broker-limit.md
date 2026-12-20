# Broker Limit

The nightly batch picks up open broker limit records and carries them into the bordereau extract.
The nightly batch picks up open broker limit records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| broker ref | str | 10 |
| reserve amount | dec | 15 |
| rate pct | dec | 7 |
| tax amount | dec | 13 |
| quantity | int | 9 |
| cargo class | code | 4 |
| status code | code | 3 |
| vessel name | str | 40 |
| country code | code | 2 |
| priority | int | 3 |

Owner: Reinsurance team.
