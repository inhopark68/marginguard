# MarginGuard

MarginGuard is an Android futures risk manager focused on available margin, survival score, scenario alerts, and action history.

## Included

- Jetpack Compose UI
- Navigation Compose
- Hilt DI
- Room local database
- Binance Futures mark price WebSocket skeleton
- Scenario alerts with notification actions
- Survival score engine and dashboard
- Strategy CRUD screens
- Alert history screen

## Open in Android Studio

1. Open this folder in Android Studio.
2. Let Gradle sync.
3. Build and run on an Android device or emulator.

## Notes

- Binance WebSocket uses the public futures stream endpoint for mark price.
- Notification permissions are required on Android 13+.
- API keys and authenticated exchange syncing are intentionally not included yet.
- This package is a strong MVP foundation. You will still want to test, refine, and harden it before production use.

## Main package

`com.marginguard`

## Suggested next steps

- Add authenticated exchange sync
- Add more accurate liquidation and maintenance margin formulas
- Add work/background reliability improvements
- Add settings for alert thresholds, quiet hours, and channels
