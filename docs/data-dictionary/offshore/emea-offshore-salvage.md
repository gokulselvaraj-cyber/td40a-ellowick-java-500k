# Emea Offshore Salvage

Underwriting authority limits apply to the emea offshore salvage; amounts above the limit go to a referral queue.
The nightly batch picks up open emea offshore salvage records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| salvage no | str | 12 |
| offshore ref | str | 12 |
| effective date | date | 8 |
| expiry date | date | 8 |
| sum insured | dec | 15 |
| port of discharge | str | 5 |
| treaty ref | str | 12 |
| insured name | str | 60 |
| tax amount | dec | 13 |
| created by | str | 12 |
| priority | int | 3 |
| updated ts | ts | 26 |

Owner: Claims team.
