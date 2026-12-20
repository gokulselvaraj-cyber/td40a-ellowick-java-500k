# Emea Offshore Hold

The nightly batch picks up open emea offshore hold records and carries them into the bordereau extract.
Every change to a emea offshore hold is written to the audit table with the user id and a timestamp.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| offshore ref | str | 16 |
| peril code | code | 4 |
| insured name | str | 60 |
| rate pct | dec | 7 |
| status code | code | 3 |
| broker ref | str | 14 |
| effective date | date | 8 |
| contact email | str | 80 |
| port of loading | str | 5 |

Owner: Underwriting team.
