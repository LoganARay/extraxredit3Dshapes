# 3D Mechanical Gear Simulator

**3D Mechanical Gear Simulator** is a JavaFX desktop application that renders a network of animated gears, imported OBJ models, and movable 3D primitives. The driving gear is controlled as a motor, and JavaFX property bindings rotate the connected gear chain automatically.

The project was developed for CSC311 Advanced Programming and demonstrates 3D coordinates, mesh importing, scene transforms, lighting, camera controls, mouse interaction, and animation.

## Features

- Twelve-position mechanical gear chain with perpendicular and diagonal orientations
- Tooth-based gear ratios and opposite-direction rotation
- Independently rotating components in the imported `gear.obj` model
- Live motor controls for pause, speed, and direction
- Drag-to-position support for selected objects
- Drag-to-rotate and scroll-to-zoom camera interaction
- Keyboard camera movement
- OBJ model previews and an animated 3D primitive display
- Ambient and point lighting
- X, Y, and Z coordinate axes

## Technology

| Component | Technology |
|---|---|
| Language | Java 23 |
| UI and 3D framework | JavaFX 17.0.6 |
| 3D model importer | FXyz 3D Importers 0.6.0 |
| Build tool | Apache Maven |
| Package manager wrapper | Maven Wrapper |
| Geometry | OBJ and MTL resources |

The project is configured as a modular Java application through `src/main/java/module-info.java`.

## Requirements

- JDK 23
- Maven 3.8 or newer, or the included Maven Wrapper
- A desktop environment with JavaFX and hardware 3D acceleration support
- Windows, macOS, or Linux

No separate JavaFX SDK installation is required when Maven dependencies and the JavaFX Maven plugin are available.

## Getting Started

### Clone

```text
git clone https://github.com/LoganARay/extraxredit3Dshapes.git
cd extraxredit3Dshapes
```

### Build

On Windows:

```powershell
.\mvnw.cmd clean package
```

On macOS or Linux:

```bash
./mvnw clean package
```

The Maven Wrapper downloads the configured Maven version if it is not already present.

### Run the 3D Simulator

The primary 3D application is `org.example.extraxredit3dshapes.ModelView`.

In IntelliJ IDEA:

1. Open the project.
2. Confirm that the project SDK is JDK 23.
3. Open `src/main/java/org/example/extraxredit3dshapes/ModelView.java`.
4. Run the `main` method or the `ModelView` run configuration.

Alternatively, compile the project and run the class through an IDE run configuration using the modular classpath.

The Maven plugin's configured main class is currently `HelloApplication`, so `mvn javafx:run` launches the small JavaFX starter screen rather than `ModelView`:

```powershell
.\mvnw.cmd clean javafx:run
```

To make Maven launch the 3D simulator, change `pom.xml` so the `mainClass` is:

```xml
<mainClass>org.example.extraxredit3dshapes/org.example.extraxredit3dshapes.ModelView</mainClass>
```

Then run:

```powershell
.\mvnw.cmd clean javafx:run
```

## Controls

### Motor Controls

| Key | Action |
|---|---|
| `P` | Pause or resume the motor |
| `Up Arrow` | Increase motor speed by 5 RPM |
| `Down Arrow` | Decrease motor speed by 5 RPM |
| `F` | Reverse motor direction |
| `R` | Reset the camera and model rotation |

The initial motor speed is 12 RPM. The negative-RPM value from `F` reverses the complete gear chain.

### Camera Controls

| Input | Action |
|---|---|
| `W` | Move the camera forward |
| `S` | Move the camera backward |
| `A` | Move the camera left |
| `D` | Move the camera right |
| `Space` | Move the camera up |
| `Shift` | Move the camera down |
| Mouse drag over empty scene | Rotate the scene |
| Mouse wheel | Zoom the camera |

### Object Movement

Click and drag a supported gear or primitive while its mesh is below the pointer. The application projects the drag onto a plane and updates the object's X, Y, and Z translation.

## Scene Layout

The scene contains:

- Twelve meshes in the main gear chain
- Four additional OBJ previews
- One orange box
- One blue sphere
- One aqua cylinder
- One blue driving gear
- Silver, gold, green, copper, and red gears
- Red, green, and blue coordinate axes

The current view centers the main gear train at the origin and places imported model previews farther along the positive X axis.

## Gear Mechanics

`Gear` loads an OBJ through FXyz's `Importer3D`, scales it to the requested size, centers it, and separates it into a holder and spinner.

- `holder` stores the object's position and fixed orientation
- `spinner` applies the animated rotation
- `teeth` determines the tooth ratio for connected gears
- `Component` represents individual parts in split meshes

When gears are connected, the downstream rotation uses the driving gear's RPM and the inverse tooth ratio:

```text
driven angle = driving angle * -driving teeth / driven teeth
```

`Gear.connectTo(Gear, direction, offset)` is available for custom direction and alignment offsets.

For `gear.obj`, the application also validates that the importer returned ten separate components before establishing their individual rotation bindings.

## Project Structure

```text
src/main/java/
|-- module-info.java
`-- org/example/extraxredit3dshapes/
    |-- Gear.java             # OBJ loading, scaling, gear ratios, components
    |-- HelloApplication.java # JavaFX starter application
    |-- HelloController.java  # Starter FXML button handler
    `-- ModelView.java        # 3D simulator, camera, animation, controls

src/main/resources/org/example/extraxredit3dshapes/
|-- hello-view.fxml
|-- model/gear-asset/textures/
`-- models/
    |-- gear.obj/.mtl
    |-- gear_01.obj/.mtl
    |-- gear_02.obj/.mtl
    `-- gear_03.obj/.mtl

pom.xml
mvnw
mvnw.cmd
```

## 3D Resources

The four sample meshes and their material files are stored in `src/main/resources/org/example/extraxredit3dshapes/models/`.

The runtime resolves models with:

```java
getClass().getResource("models/" + file)
```

To add a model:

1. Place the `.obj` and related `.mtl` files in `src/main/resources/org/example/extraxredit3dshapes/models/`.
2. Pass the OBJ filename to `new Gear(...)`.
3. Set a position, scale, orientation, tooth count, and material color.

## Tests

JUnit Jupiter dependencies are included, but the repository does not currently contain a test class. Run the complete Maven build with:

```powershell
.\mvnw.cmd clean test
```
