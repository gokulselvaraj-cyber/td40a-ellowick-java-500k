# Emea Transit Renewal

The nightly batch picks up open emea transit renewal records and carries them into the bordereau extract.
The nightly batch picks up open emea transit renewal records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| renewal no | str | 12 |
| transit ref | str | 12 |
| voyage ref | str | 16 |
| treaty ref | str | 12 |
| container count | int | 5 |
| updated ts | ts | 26 |
| effective date | date | 8 |
| deductible amount | dec | 15 |
| created by | str | 12 |
| expiry date | date | 8 |
| status code | code | 3 |
| quantity | int | 9 |

Owner: Finance team.
