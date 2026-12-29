# UI Decisions

Settled on 2026-12-30. Complements `habit-tracker-design.md`; where they differ, this file wins.

## Decisions

| Topic | Decision |
|-------|----------|
| Scope | Fully working app: design system, screens, ViewModels, navigation, Koin wiring |
| Spec conflicts | The HTML mockup wins over the requirements (e.g. dark checkbox tick `#0F0F15`, 22dp picker icons) |
| Editing habits not scheduled today | Tapping a row in the Stats "Streaks" list opens Edit |
| Wide layouts | Used from 600dp window width (landscape phones and tablets) |
| Today, wide | Header and progress full width, habit cards in a two-column grid |
| Stats, wide | Two panes: summary cards and heatmap left, streaks right |
| Create/Edit, wide | Two panes: icon and picker left, name, days and buttons right |
| Rest day (habits exist, none today) | "Nothing scheduled today" / "Enjoy your day off", progress section hidden |
| Icon picker | Initially open in create, closed in edit. Tapping the icon toggles it, picking an icon closes it |
| New habit defaults | Run icon, all seven days selected |
| Validation | Live errors on touched fields. Save is disabled until the form is valid |
| Name limit | Input stops at 50 characters, longer pastes are cut, "x / 50" counter shown |
| Unsaved changes | Back arrow and system back show a confirmation dialog, only if something changed |
| "Discard Habit" button | Leaves immediately, no confirmation |
| Heatmap color | Opacity interpolated between the five points in the requirements |
| Heatmap days with nothing scheduled | No fill, 1dp solid `#333350` border |
| Streaks list order | Newest habit first |
| Database errors | Snackbar; the user stays on the screen and form input is kept |

## Defaults

- Heatmap W4 is the current Monday-Sunday week. The mockup's single `#A855F7`-filled cell is sample data.
- Ticking a habit doesn't change its position in the list.
- Today and Stats move to the new date at midnight, even while the app is open.
- Save, delete and back in Edit return to the screen it was opened from.
- Names are trimmed; a blank name counts as empty.
- Unsaved form input survives process death.
- Without habits, Today hides the progress section and Stats hides the Streaks section.
- Small controls have a 48dp touch area and screen-reader labels.

## Out of scope

Tests, notifications, light theme, translations, custom animations.
