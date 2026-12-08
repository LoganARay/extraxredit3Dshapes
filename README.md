# 3D Mechanical Gear Simulator

**3D Mechanical Gear Simulator** is an interactive JavaFX desktop application that renders a network of animated mechanical gears and imported 3D OBJ models. The driving gear is controlled as a motor, and JavaFX property bindings rotate the connected gear chain automatically.

The project was developed for CSC311 Advanced Programming and demonstrates 3D coordinates, mesh importing, scene transforms, lighting, camera controls, mouse interaction, animation, and interactive user interface design.

The application also includes an Interactive 3D Assembly Explorer that allows users to analyze imported mesh geometry, separate individual gear assemblies, and restore their original positions through animated spatial transformations.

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
- Interactive 3D Assembly Explorer
- Automatic mesh geometry analysis
- Adjustable explosion distance slider
- Animated gear separation and reassembly
- Dynamic assembly status tracking
- Original gear position restoration

## Technology

| Component | Technology |
|---|---|
| Language | Java |
| UI and 3D Framework | JavaFX |
| 3D Model Importer | FXyz 3D Importers |
| Build Tool | Apache Maven |
| Build Wrapper | Maven Wrapper |
| Geometry | OBJ and MTL resources |
| Mesh Analysis | JavaFX MeshView and TriangleMesh |
| Animation | JavaFX AnimationTimer and Timeline |
| Animation Interpolation | KeyFrame, KeyValue, and Interpolator |
| Spatial Transformations | JavaFX 3D Translation Properties |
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

### 3D Assembly Explorer Controls

| Control | Action |
|---|---|
| Geometry Dashboard | Display gear, mesh, vertex, and triangle counts |
| Explosion Distance Slider | Adjust assembly separation from 0% to 100% |
| Explode Assembly | Animate the gears to their maximum separation |
| Reassemble | Animate the gears back to their original positions |
| Assembly Status | Display the current assembly configuration |
| Transformation Details | Explain the spatial transformation technique |

The Assembly Explorer provides an interactive way to inspect individual mechanical components and understand their spatial relationships.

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
- Interactive spatial separation of gear assemblies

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

The Interactive 3D Assembly Explorer additionally uses JavaFX `Timeline`, `KeyFrame`, `KeyValue`, and `Interpolator.EASE_BOTH` to create smooth transitions between assembled and exploded configurations.

The assembly transition operates independently of the existing motor rotation logic.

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

## Interactive 3D Assembly Explorer

**Developed by Sahithi Attada**

The Interactive 3D Assembly Explorer extends the mechanical gear simulator by providing an interactive visualization of mesh geometry and three-dimensional spatial transformations.

It allows users to examine the structure of imported gear models, separate the mechanical assembly into individual components, and restore the original configuration without modifying the underlying mesh geometry.

### Mesh Geometry Analysis

The geometry dashboard automatically analyzes the imported 3D models by recursively traversing the JavaFX scene graph.

The dashboard displays:

- Total gear assemblies
- Total mesh objects
- Total mesh vertices
- Total mesh triangles

The statistics are calculated directly from JavaFX `MeshView` and `TriangleMesh` objects rather than being manually assigned.

Vertex counts represent the stored mesh points across the gear instances. Triangle counts represent the stored mesh faces rather than the number of triangles visible from the current camera angle.

### Interactive Exploded View

The exploded view allows users to gradually separate the twelve gear assemblies using an adjustable slider ranging from 0% to 100%.

| Explosion Distance | Assembly Configuration |
|---|---|
| 0% | Original assembled configuration |
| 1% - 99% | Partially exploded configuration |
| 100% | Maximum configured separation |

Each gear moves outward from the calculated center of the assembly while maintaining its original orientation.

Users can inspect the separated components from different perspectives using the existing camera controls.

### Animated Explosion and Reassembly

The Assembly Explorer includes two dedicated animation controls:

- **Explode Assembly:** Smoothly moves the gears to their maximum separation.
- **Reassemble:** Smoothly restores all gears to their original positions.

The animations use JavaFX `Timeline` and `KeyFrame` with `Interpolator.EASE_BOTH` to create smooth transitions.

Each button-triggered transition has a duration of 900 milliseconds.

### Dynamic Assembly Status

The interface automatically updates the assembly status based on the current explosion distance.

- **ASSEMBLED:** Displayed in green when all gears are in their original positions.
- **PARTIALLY EXPLODED:** Displayed in yellow when the gears are partially separated.
- **FULLY EXPLODED:** Displayed in orange when the maximum configured separation is reached.

The status indicator provides immediate visual feedback as users interact with the assembly controls.

### Spatial Transformation Logic

The original X, Y, and Z translation coordinates of each gear are stored when the Assembly Explorer is initialized.

The center of the assembly is calculated using the average position of all gear holders.

Each gear's displacement is calculated using its original position, the assembly center, and the selected explosion percentage.

```text
Displacement = (Original Position - Assembly Center)
               * Explosion Factor
               * Expansion Multiplier

New Position = Original Position + Displacement
```

The explosion factor ranges from 0.0 to 1.0, and the expansion multiplier is set to 0.65.

The transformation is applied through the following JavaFX properties:

```java
holder.setTranslateX(newX);
holder.setTranslateY(newY);
holder.setTranslateZ(newZ);
```

Because the transformations are applied to the gear holders rather than the individual mesh vertices, the original geometry and existing rotation bindings remain unchanged.

When the explosion distance returns to zero, the original gear coordinates are restored.

### Technical Implementation

The Assembly Explorer is implemented in `RenderingInspector.java` and integrated into the existing control panel through `ModelView.java`.

The implementation demonstrates:

- Recursive scene graph traversal
- MeshView and TriangleMesh analysis
- Three-dimensional coordinate calculations
- Spatial translation transformations
- JavaFX property change listeners
- Timeline-based animation
- Animation interpolation
- Dynamic graphical interface updates
- Preservation of original object transformations

The feature is implemented as a separate JavaFX component extending `VBox`, allowing it to integrate into the existing simulator without modifying the `Gear.java` class or replacing the original motor and camera systems.

### Real-World Applications

Exploded assembly visualization is commonly used in:

- Computer-aided design (CAD) software
- Mechanical engineering
- Equipment maintenance
- Manufacturing and assembly instructions
- Technical training
- Interactive educational simulations
- Product visualization

By separating individual components, users can better understand how mechanical systems are organized and how their parts relate to one another.

The exploded view is a visualization mode rather than a physical simulation of disconnected gears. Existing rotation bindings remain active unless the motor is paused.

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
- Mesh geometry statistics dashboard
- Interactive exploded assembly controls
- Dynamic assembly status indicator
- Transformation details section
- Real-time system status bar

The graphical interface allows users to interact with the simulation, customize its appearance, and control the motor without modifying the source code.

The Assembly Explorer follows the existing dark-themed interface using consistent colors, typography, buttons, and layout elements.

## Project Structure

```text
src/main/java/
|-- module-info.java
`-- org/example/extraxredit3dshapes/
    |-- Gear.java
    |-- HelloApplication.java
    |-- HelloController.java
    |-- ModelView.java
    `-- RenderingInspector.java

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
| ModelView.java | 3D simulation, animation, camera controls, graphical interface, customization, and Assembly Explorer integration |
| RenderingInspector.java | Mesh geometry analysis, exploded assembly visualization, spatial transformations, animated reassembly, and dynamic assembly status |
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

### Assembly Explorer Testing

| Test | Expected Result |
|---|---|
| Geometry dashboard | Displays gear, mesh, vertex, and triangle counts |
| Explosion slider at 0% | Gears remain in their original positions |
| Explosion slider at 50% | Gears are partially separated |
| Explosion slider at 100% | Gears reach maximum configured separation |
| Explode Assembly button | Smoothly animates gear separation |
| Reassemble button | Smoothly restores original gear positions |
| Assembly status indicator | Updates according to the explosion distance |
| Camera interaction | Allows inspection of the exploded assembly from different angles |
| Motor operation | Existing gear rotation remains functional |
| Repeated explosion and reassembly | Restores original positions without accumulating displacement |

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
- Recursive scene graph traversal
- Mesh geometry analysis
- Spatial coordinate calculations
- Timeline-based animation and interpolation
- Interactive mechanical assembly visualization

## Contributors

- Logan Ray
- Olena Fedochynska
- Adithe Das
- Sahithi Attada

## Course Information

**Course:** CSC311 - Advanced Programming

**Institution:** Farmingdale State College

**Project:** 3D Mechanical Gear Simulator

**Semester:** Fall 2026