# Haunted Halifax
An Android app that shows famous haunted places around Halifax on an interactive map, providing users with information about each location.

## Technologies
- Kotlin
- Jetpack Compose
- Mapbox
- Room Database

## Architecture
The application follows a layered MVVM architecture.
- **UI Layer:** Jetpack Compose screens and ViewModels.
- **Data Layer:** Repositories, Room database, DAOs, and entities.
- **Map Layer:** Mapbox integration and geographical markers.

## Features
- Interactive city map
- Location markers
- Location information and descriptions
- Local database integration
- Save favourite locations

## Getting Started
1. Clone the repository and open in Android Studio.
2. Add `app/src/main/res/values/developer-config.xml` to your `.gitignore` file if it is not already there.
3. Navigate to the project's `src/main/res/values` folder and make a new file titled `developer-config.xml`.
4. Log in to Mapbox and create a `mapbox_access_token`.
5. Paste the following into your `developer-config.xml`, inserting your token into the `<string>` resource:
    ```xml
    <resources xmlns:tools="http://schemas.android.com/tools">
        <string name="mapbox_access_token" translatable="false" tools:ignore="UnusedResources">PASTE_YOUR_TOKEN_HERE</string>
    </resources>
    ```
6. Test that it worked by entering `git check-ignore ABSOLUTE_PATH`, replacing `ABSOLUTE_PATH` with the absolute path to your `developer-config.xml`. If there is no return, you probably have a typo and should restart from step 3. If it echos the path back to you, it worked.
7. Save and Sync Gradle.
8. Build and run the application.

## Branch Naming Convention
- `main`: Stable application code.
- `develop`: Integration branch.
- `feature/*`: Developing new functionality.
- `task/*`: Improvements or maintenance.
- `docs/*`: Updating documentation or code comments.
- `bug/*`: Bug fixes.

## Contribute to the Repository
- Pull the latest `develop` branch
  - `git checkout develop`
  - `git pull origin develop`
- Create new branch, following the naming convention above
  - `git checkout -b feature/name-of-feature`
- Code, commit, push to your branch
  - `git add .`
  - `git commit -m "commit message here"`
  - `git push -u origin feature/name-of-feature`
- Open pull request to `develop`
  - on GitHub, create a PR from `feature/name-of-feature` into `develop`
  - describe what you changed and state what needs testing
- I'll review changes before you merge
  - check the code, test it, and either approve it or ask you to change something
  - once approved and all tests pass, merge the PR

All changes must be submitted through pull requests and reviewed before merging.

## Contributors
Dev | Role
--- | ---:
Joey |	Project lead, repository owner
Matt B |	Design, UI, Navigation
Matt D |	Database lead
Alex |	Mapbox Integration
Safaa |	Testing & QA

