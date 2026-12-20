# Transit Vessel

The nightly batch picks up open transit vessel records and carries them into the bordereau extract.
The transit vessel is created when the broker binds cover and is closed once the final settlement is posted.

| Field | Type | Length |
|---|---|---|
| vessel no | str | 12 |
| transit ref | str | 10 |
| effective date | date | 8 |
| country code | code | 2 |
| peril code | code | 4 |
| reserve amount | dec | 15 |
| contact email | str | 80 |
| created ts | ts | 26 |
| cancelled flag | bool | 1 |

Owner: Operations team.
