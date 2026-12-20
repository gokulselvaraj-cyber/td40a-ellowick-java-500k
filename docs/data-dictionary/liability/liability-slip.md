# Liability Slip

Underwriting authority limits apply to the liability slip; amounts above the limit go to a referral queue.
The nightly batch picks up open liability slip records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| slip no | str | 12 |
| liability ref | str | 16 |
| reserve amount | dec | 15 |
| expiry date | date | 8 |
| rate pct | dec | 7 |
| approved flag | bool | 1 |
| lien flag | bool | 1 |
| created by | str | 12 |
| updated ts | ts | 26 |
| tax amount | dec | 13 |
| line count | int | 5 |
| insured name | str | 60 |
| effective date | date | 8 |

Owner: Reinsurance team.
