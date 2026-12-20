# Emea Marine Lineslip

The emea marine lineslip is created when the broker binds cover and is closed once the final settlement is posted.
Underwriting authority limits apply to the emea marine lineslip; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| lineslip no | str | 12 |
| marine ref | str | 12 |
| broker ref | str | 14 |
| created by | str | 12 |
| country code | code | 2 |
| container count | int | 5 |
| settlement date | date | 8 |
| net amount | dec | 15 |
| quantity | int | 9 |
| peril code | code | 4 |
| cancelled flag | bool | 1 |
| insured name | str | 60 |
| lien flag | bool | 1 |

Owner: Claims team.
