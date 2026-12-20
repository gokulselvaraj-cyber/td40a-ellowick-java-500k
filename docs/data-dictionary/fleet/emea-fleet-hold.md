# Emea Fleet Hold

Finance reconciles the emea fleet hold totals against the ledger at the end of each period.
The nightly batch picks up open emea fleet hold records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| fleet ref | str | 12 |
| gross amount | dec | 15 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| treaty ref | str | 12 |
| tax amount | dec | 13 |
| updated ts | ts | 26 |
| contact email | str | 80 |
| status code | code | 3 |
| peril code | code | 4 |

Owner: Underwriting team.
