# Fleet Vessel

The nightly batch picks up open fleet vessel records and carries them into the bordereau extract.
Underwriting authority limits apply to the fleet vessel; amounts above the limit go to a referral queue.

| Field | Type | Length |
|---|---|---|
| vessel no | str | 12 |
| fleet ref | str | 12 |
| effective date | date | 8 |
| sum insured | dec | 15 |
| insured name | str | 60 |
| gross weight kg | dec | 11 |
| port of discharge | str | 5 |
| approved flag | bool | 1 |
| contact email | str | 80 |
| broker ref | str | 14 |

Owner: Underwriting team.
