# Emea Transit Limit

Underwriting authority limits apply to the emea transit limit; amounts above the limit go to a referral queue.
The nightly batch picks up open emea transit limit records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| limit no | str | 12 |
| transit ref | str | 10 |
| effective date | date | 8 |
| surveyor ref | str | 12 |
| status code | code | 3 |
| port of discharge | str | 5 |
| net amount | dec | 15 |
| rate pct | dec | 7 |
| quantity | int | 9 |

Owner: Operations team.
