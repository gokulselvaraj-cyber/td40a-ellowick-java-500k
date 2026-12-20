# Emea Project Excess

Underwriting authority limits apply to the emea project excess; amounts above the limit go to a referral queue.
The nightly batch picks up open emea project excess records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| excess no | str | 12 |
| project ref | str | 12 |
| vessel name | str | 40 |
| deductible amount | dec | 15 |
| lien flag | bool | 1 |
| cancelled flag | bool | 1 |
| net amount | dec | 15 |
| gross amount | dec | 15 |
| approved flag | bool | 1 |

Owner: Underwriting team.
