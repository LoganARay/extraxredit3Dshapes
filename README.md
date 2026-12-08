# 3D Mechanical Gear Simulator

**3D Mechanical Gear Simulator** is an interactive JavaFX desktop application that renders a network of animated mechanical gears and imported 3D OBJ models. The driving gear is controlled as a motor, and JavaFX property bindings rotate the connected gear chain automatically.

The project was developed for CSC311 Advanced Programming and demonstrates 3D coordinates, mesh importing, scene transforms, lighting, camera controls, mouse interaction, animation, and interactive user interface design.

## Features

- Twelve-position mechanical gear chain with perpendicular and diagonal orientations
- Tooth-based gear ratios and opposite-direction rotation
- Support for independently rotating components in imported OBJ models
- Four imported OBJ model previews with MTL materials
- Movable box, sphere, and cylinder primitives
- Drag-to-position support for gears and primitive objects
- X, Y, and Z coordinate axes
- Interactive graphical control panel
- Play and Pause motor controls
- Adjustable motor speed from 0 to 60 RPM
- Reverse rotation functionality
- Emergency Stop button
- Interactive camera presets
- Zoom In and Zoom Out buttons
- Reset camera view functionality
- Individual gear color customization
- Color picker for selected gears
- Reset Colors functionality
- Wireframe visualization mode
- Customizable scene background
- Real-time motor speed and system status display
- Gear information display
- Mouse-based camera rotation and zoom
- Keyboard camera movement
- Ambient and point lighting
- Scrollable control panel
- Dark-themed user interface

## Technology

| Component | Technology |
|---|---|
| Language | Java |
| UI and 3D Framework | JavaFX |
| 3D Model Importer | FXyz 3D Importers |
| Build Tool | Apache Maven |
| Build Wrapper | Maven Wrapper |
| Geometry | OBJ and MTL resources |
| Animation | JavaFX AnimationTimer |
| User Interface | JavaFX Controls and Layouts |
| Version Control | Git and GitHub |

The project is configured as a modular Java application through `src/main/java/module-info.java`.

## Requirements

- JDK compatible with the project's Maven configuration
- Apache Maven or the included Maven Wrapper
- Desktop environment with JavaFX and hardware 3D acceleration support
- Windows, macOS, or Linux
- IntelliJ IDEA recommended

No separate JavaFX SDK installation is required when Maven dependencies and the JavaFX Maven plugin are available.

Refer to `pom.xml` for the exact Java and dependency versions.

## Getting Started

### Clone the Repository

```bash
git clone https://github.com/LoganARay/extraxredit3Dshapes.git
cd extraxredit3Dshapes
```

### Build the Project

On Windows:

```bash
.\mvnw.cmd clean package
```

On macOS or Linux:

```bash
./mvnw clean package
```

The Maven Wrapper downloads the configured Maven version if it is not already installed.

### Run the 3D Simulator

The primary 3D application is:

`org.example.extraxredit3dshapes.ModelView`

#### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Configure the appropriate project SDK.
3. Reload the Maven dependencies.
4. Open `ModelView.java`.
5. Run the main method or the ModelView run configuration.

#### Using Maven

On macOS or Linux:

```bash
./mvnw clean javafx:run -Djavafx.mainClass=org.example.extraxredit3dshapes/org.example.extraxredit3dshapes.ModelView
```

On Windows:

```bash
.\mvnw.cmd clean javafx:run -Djavafx.mainClass=org.example.extraxredit3dshapes/org.example.extraxredit3dshapes.ModelView
```

If Maven launches the default HelloApplication starter screen instead of the simulator, update the `mainClass` configuration in `pom.xml`:

```xml
<mainClass>org.example.extraxredit3dshapes/org.example.extraxredit3dshapes.ModelView</mainClass>
```

Then run the JavaFX Maven command again.

## Interactive Control Panel

The simulator includes a graphical control panel that allows users to manage the mechanical gear system without relying entirely on keyboard shortcuts.

### Motor Controls

| Control | Action |
|---|---|
| Play/Pause | Start or pause gear rotation |
| Motor Speed Slider | Adjust motor speed from 0 to 60 RPM |
| Reverse Rotation | Change the direction of gear rotation |
| Emergency Stop | Immediately stop motor rotation |
| Direction Display | Display the current rotation direction |
| RPM Display | Display the current motor speed |

The initial motor speed is 12 RPM. Users can adjust the speed and change the rotation direction during the simulation.

### Camera Controls

| Control | Action |
|---|---|
| Camera Presets | Switch between available viewing angles |
| Reset View | Restore the default camera view |
| Zoom In | Move the camera closer to the model |
| Zoom Out | Move the camera farther from the model |
| Mouse Drag on an object | Reposition the selected gear or primitive |
| Mouse Drag on empty space | Rotate the 3D scene |
| Mouse Wheel | Adjust the camera zoom |

Camera controls allow users to observe the mechanical gear system from different perspectives.

### Gear Appearance

| Control | Action |
|---|---|
| Gear Selector | Select an individual gear |
| Color Picker | Change the selected gear's color |
| Reset Colors | Restore predefined gear colors |
| Wireframe Mode | Display the underlying mesh structure |
| Background Selector | Change the scene background |

These customization options allow users to explore the appearance and structure of the imported 3D models.

### Gear Information

The control panel provides information about the mechanical gear system, including the total number of gears.

### System Status Bar

The bottom status bar displays:

- Current motor status
- Current motor speed in RPM
- Total number of gears
- Simulation information

The status bar provides real-time feedback while users interact with the simulator.

## Keyboard Controls

The application also supports keyboard interaction for motor and camera movement.

| Key | Action |
|---|---|
| P | Pause or resume the motor |
| Up Arrow | Increase motor speed |
| Down Arrow | Decrease motor speed |
| F | Reverse motor direction |
| R | Reset the view |
| W | Move forward |
| S | Move backward |
| A | Move left |
| D | Move right |

The graphical control panel provides an alternative to keyboard-based interaction.

## Scene Layout

The main simulation contains twelve mechanical gears arranged in a three-dimensional configuration.

The scene demonstrates:

- Horizontal gear connections
- Vertical gear connections
- Perpendicular gear orientations
- Diagonal gear orientations
- Four additional imported OBJ models with MTL materials
- Movable box, sphere, and cylinder primitives
- X, Y, and Z coordinate axes
- Individual gear materials
- Three-dimensional lighting
- Perspective camera visualization
- Continuous gear rotation

The mechanical gear system can be viewed from multiple angles using the interactive camera controls.

## Gear Mechanics

The `Gear` class loads OBJ models through FXyz's `Importer3D`, scales them to the requested size, centers them, and separates their position and rotation into different groups.

- `holder` stores the object's position and fixed orientation.
- `spinner` applies animated rotation.
- `teeth` determines the tooth ratio for connected gears.
- `Component` represents individual parts in split meshes.

When gears are connected, the downstream rotation is calculated using the driving gear's rotation and the inverse tooth ratio.

```text
driven angle = driving angle * -driving teeth / driven teeth
```

The negative sign allows connected gears to rotate in opposite directions.

The `Gear.connectTo(Gear, direction, offset)` method also supports custom rotation directions and alignment offsets.

JavaFX property bindings automatically update the connected gears when the driving gear rotates.

## Animation

The simulator uses JavaFX's `AnimationTimer` to continuously update the mechanical gear system.

The animation supports:

- Continuous gear rotation
- Adjustable motor speed
- Forward and reverse rotation
- Pausing and resuming
- Emergency stopping
- Automatic rotation of connected gears

The driving gear acts as the motor, while the remaining gears respond through their rotation bindings.

## 3D Model Importing

The application imports external OBJ models using the FXyz 3D Importers library.

The importing process includes:

1. Loading the OBJ model.
2. Reading the model's original dimensions.
3. Centering the model.
4. Scaling the model to the requested size.
5. Applying three-dimensional transformations.
6. Separating position and rotation groups.
7. Connecting the model to the mechanical gear system.

MTL files provide material information for the imported OBJ models.

The application also supports visual customization through JavaFX materials.

## User Interface Design

The simulator features a dark-themed dashboard designed to make the mechanical system easier to interact with.

The interface consists of:

- Application title and header
- Interactive 3D visualization area
- Scrollable right-side control panel
- Motor control section
- Camera control section
- Gear appearance section
- Gear information section
- Real-time system status bar

The graphical interface allows users to interact with the simulation, customize its appearance, and control the motor without modifying the source code.

## Project Structure

```text
src/main/java/
|-- module-info.java
`-- org/example/extraxredit3dshapes/
    |-- Gear.java
    |-- HelloApplication.java
    |-- HelloController.java
    `-- ModelView.java

src/main/resources/org/example/extraxredit3dshapes/
|-- hello-view.fxml
|-- model/gear-asset/textures/
`-- models/
    |-- gear.obj
    |-- gear.mtl
    |-- gear_01.obj
    |-- gear_01.mtl
    |-- gear_02.obj
    |-- gear_02.mtl
    |-- gear_03.obj
    `-- gear_03.mtl

pom.xml
mvnw
mvnw.cmd
README.md
```

### Main Classes

| Class | Responsibility |
|---|---|
| Gear.java | OBJ importing, scaling, positioning, gear ratios, and component rotation |
| ModelView.java | 3D simulation, animation, camera controls, graphical interface, and customization |
| HelloApplication.java | JavaFX starter application |
| HelloController.java | Starter FXML controller |
| module-info.java | Java module configuration |

## 3D Resources

The sample meshes and their material files are stored in:

```text
src/main/resources/org/example/extraxredit3dshapes/models/
```

The runtime resolves models using:

```java
getClass().getResource("models/" + file)
```

To add a new model:

1. Place the `.obj` and related `.mtl` files in the models directory.
2. Pass the OBJ filename to the `Gear` constructor.
3. Configure the position, scale, orientation, and tooth count.
4. Configure the material appearance as needed.
5. Add the model to the 3D scene.

## Testing

JUnit Jupiter dependencies are included in the project.

To run the Maven test lifecycle on macOS or Linux:

```bash
./mvnw clean test
```

On Windows:

```bash
.\mvnw.cmd clean test
```

### Manual Testing

The following functionality can be verified manually:

- Application launches successfully
- All twelve gears are displayed
- Gears rotate continuously
- Play and Pause controls work correctly
- Motor speed slider updates the rotation speed
- Reverse Rotation changes the rotation direction
- Emergency Stop stops the motor
- Camera presets change the viewing angle
- Zoom In and Zoom Out work correctly
- Reset View restores the default view
- Individual gear colors can be changed
- Reset Colors restores predefined colors
- Wireframe Mode changes the mesh visualization
- Background selection updates the scene
- System status and RPM information update correctly

## Learning Objectives

This project demonstrates several advanced Java programming concepts:

- Object-oriented programming
- JavaFX 3D graphics
- JavaFX property bindings
- Event-driven programming
- Animation and real-time updates
- Three-dimensional transformations
- External mesh importing
- Material and lighting customization
- Graphical user interface development
- Modular Java applications
- Maven dependency management
- Git and collaborative software development

## Contributors

- Logan Ray
- Olena Fedochynska
- Adithe Das

## Course Information

**Course:** CSC311 - Advanced Programming

**Institution:** Farmingdale State College

**Project:** 3D Mechanical Gear Simulator

**Semester:** Fall 2026
