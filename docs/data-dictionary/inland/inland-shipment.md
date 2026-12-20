# Inland Shipment

The nightly batch picks up open inland shipment records and carries them into the bordereau extract.
The nightly batch picks up open inland shipment records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| shipment no | str | 12 |
| inland ref | str | 10 |
| lien flag | bool | 1 |
| priority | int | 3 |
| broker ref | str | 14 |
| cargo class | code | 4 |
| port of discharge | str | 5 |
| created ts | ts | 26 |
| quantity | int | 9 |
| cancelled flag | bool | 1 |
| country code | code | 2 |

Owner: Reinsurance team.
