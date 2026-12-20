# Broker Salvage

Every change to a broker salvage is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the broker salvage; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| broker ref | str | 10 |
| peril code | code | 4 |
| effective date | date | 8 |
| line count | int | 5 |
| country code | code | 2 |
| port of discharge | str | 5 |
| treaty ref | str | 12 |
| cancelled flag | bool | 1 |
| gross weight kg | dec | 11 |
| priority | int | 3 |
| reserve amount | dec | 15 |

Owner: Underwriting team.
