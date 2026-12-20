# Inland Hold

Underwriting authority limits apply to the inland hold; amounts above the limit go to a referral queue.
The nightly batch picks up open inland hold records and carries them into the bordereau extract.

| Field | Type | Length |
|---|---|---|
| hold no | str | 12 |
| inland ref | str | 16 |
| port of discharge | str | 5 |
| surveyor ref | str | 12 |
| deductible amount | dec | 15 |
| sum insured | dec | 15 |
| net amount | dec | 15 |
| remarks | str | 120 |
| created by | str | 12 |
| gross weight kg | dec | 11 |
| cancelled flag | bool | 1 |
| insured name | str | 60 |

Owner: Operations team.
