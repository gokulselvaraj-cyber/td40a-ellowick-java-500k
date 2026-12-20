# Liability Treaty

Every change to a liability treaty is written to the audit table with the user id and a timestamp.
The nightly batch picks up open liability treaty records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| treaty no | str | 12 |
| liability ref | str | 16 |
| surveyor ref | str | 12 |
| quantity | int | 9 |
| created by | str | 12 |
| rate pct | dec | 7 |
| port of loading | str | 5 |
| settlement date | date | 8 |
| sum insured | dec | 15 |
| contact email | str | 80 |
| tax amount | dec | 13 |
| effective date | date | 8 |

Owner: Operations team.
