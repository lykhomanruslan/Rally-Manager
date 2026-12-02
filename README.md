# Rally Manager

**Java · Command line · Object-oriented design · Self-practice**

Follow a sample rally championship from race results to the final leaderboard. The program awards points, identifies the championship leader, and reports race placements, aggregate statistics, and car performance ratings for gravel and asphalt.

| Explore | Source |
| --- | --- |
| Sample drivers and championship entry point | [RallyChampionship.java](src/main/java/main/RallyChampionship.java) |
| Driver registration and standings | [ChampionshipManager.java](src/main/java/main/ChampionshipManager.java) |
| Surface-specific car models | [GravelCar.java](src/main/java/main/GravelCar.java) and [AsphaltCar.java](src/main/java/main/AsphaltCar.java) |

## Run from the repository root

With a JDK installed, compile the Java sources and run the championship.

```sh
javac -encoding UTF-8 -d out src/main/java/main/*.java
java -cp out main.RallyChampionship
```
