# Liability Manifest

Underwriting authority limits apply to the liability manifest; amounts above the limit go to a referral queue.
Underwriting authority limits apply to the liability manifest; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| manifest no | str | 12 |
| liability ref | str | 12 |
| port of loading | str | 5 |
| priority | int | 3 |
| country code | code | 2 |
| vessel name | str | 40 |
| approved flag | bool | 1 |
| cargo class | code | 4 |
| peril code | code | 4 |
| deductible amount | dec | 15 |

Owner: Finance team.
