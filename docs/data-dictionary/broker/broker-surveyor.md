# Broker Surveyor

Finance reconciles the broker surveyor totals against the ledger at the end of each period.
The nightly batch picks up open broker surveyor records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| surveyor no | str | 12 |
| broker ref | str | 12 |
| gross weight kg | dec | 11 |
| rate pct | dec | 7 |
| country code | code | 2 |
| cancelled flag | bool | 1 |
| tax amount | dec | 13 |
| sum insured | dec | 15 |
| remarks | str | 120 |
| surveyor ref | str | 12 |
| created by | str | 12 |
| peril code | code | 4 |

Owner: Operations team.
