# Offshore Limit

Every change to a offshore limit is written to the audit table with the user id and a timestamp.
Underwriting authority limits apply to the offshore limit; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| offshore ref | str | 12 |
| effective date | date | 8 |
| country code | code | 2 |
| approved flag | bool | 1 |
| reserve amount | dec | 15 |
| updated ts | ts | 26 |
| contact email | str | 80 |
| peril code | code | 4 |
| settlement date | date | 8 |

Owner: Operations team.
