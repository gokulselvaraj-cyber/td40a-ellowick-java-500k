# Transit Tariff

The nightly batch picks up open transit tariff records and carries them into the bordereau extract.
Underwriting authority limits apply to the transit tariff; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| transit ref | str | 12 |
| approved flag | bool | 1 |
| country code | code | 2 |
| expiry date | date | 8 |
| line count | int | 5 |
| quantity | int | 9 |
| priority | int | 3 |
| contact email | str | 80 |
| broker ref | str | 14 |
| port of loading | str | 5 |
| currency code | code | 3 |
| cargo class | code | 4 |

Owner: Operations team.
