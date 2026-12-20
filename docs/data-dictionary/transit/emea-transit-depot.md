# Emea Transit Depot

The nightly batch picks up open emea transit depot records and carries them into the bordereau extract.
Underwriting authority limits apply to the emea transit depot; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| depot no | str | 12 |
| transit ref | str | 10 |
| gross amount | dec | 15 |
| remarks | str | 120 |
| insured name | str | 60 |
| quantity | int | 9 |
| lien flag | bool | 1 |
| updated ts | ts | 26 |
| country code | code | 2 |
| voyage ref | str | 16 |
| settlement date | date | 8 |

Owner: Reinsurance team.
