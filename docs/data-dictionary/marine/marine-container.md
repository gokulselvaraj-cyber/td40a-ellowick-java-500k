# Marine Container

Underwriting authority limits apply to the marine container; amounts above the limit go to a referral queue.
The nightly batch picks up open marine container records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| container no | str | 12 |
| marine ref | str | 12 |
| voyage ref | str | 16 |
| approved flag | bool | 1 |
| peril code | code | 4 |
| reserve amount | dec | 15 |
| quantity | int | 9 |
| gross amount | dec | 15 |
| broker ref | str | 14 |
| contact email | str | 80 |

Owner: Operations team.
