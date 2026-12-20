# Inland Tariff

Underwriting authority limits apply to the inland tariff; amounts above the limit go to a referral queue.
The nightly batch picks up open inland tariff records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| tariff no | str | 12 |
| inland ref | str | 10 |
| treaty ref | str | 12 |
| port of loading | str | 5 |
| effective date | date | 8 |
| insured name | str | 60 |
| lien flag | bool | 1 |
| gross weight kg | dec | 11 |
| contact email | str | 80 |
| priority | int | 3 |

Owner: Finance team.
