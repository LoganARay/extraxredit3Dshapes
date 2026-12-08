package org.example.extraxredit3dshapes;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Point3D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.DrawMode;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Shape3D;
import javafx.scene.shape.Sphere;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class ModelView extends Application {

    private final Set<KeyCode> pressedKeys = new HashSet<>();

    private final Rotate rotateX = new Rotate(-15, Rotate.X_AXIS);
    private final Rotate rotateY = new Rotate(25, Rotate.Y_AXIS);

    private double mouseX;
    private double mouseY;

    private Group draggedObject;
    private Point3D dragPlanePoint;
    private Point3D dragStartPoint;
    private Point3D dragStartPosition;

    private double motorAngle = 0;
    private double motorRPM = 12;

    private boolean motorRunning = true;
    private int direction = 1;

    private final String MODEL = "gear_02.obj";
    private final double SIZE = 250;
    private final double SPACING = 230;
    private final int TEETH = 20;

    private final String BUTTON_STYLE =
            "-fx-background-color: #39334F;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-size: 13px;" +
                    "-fx-background-radius: 8;" +
                    "-fx-cursor: hand;";

    @Override
    public void start(Stage stage) throws Exception {

        Group root = new Group();
        Group modelGroup = new Group();

        modelGroup.getTransforms().addAll(rotateX, rotateY);
        modelGroup.getChildren().add(createCoordinateSystem());
        root.getChildren().add(modelGroup);

        // =========================================
        // CREATE ALL 12 GEARS
        // =========================================

        Gear g1 = new Gear(
                MODEL, SIZE,
                0, 0, 0,
                0, 0, 0,
                TEETH, Color.DODGERBLUE
        );

        Gear g2 = new Gear(
                MODEL, SIZE,
                SPACING, 0, 0,
                0, 0, 0,
                TEETH, Color.SILVER
        );

        Gear g3 = new Gear(
                MODEL, SIZE,
                SPACING * 2, 0, 0,
                0, 0, 0,
                TEETH, Color.SILVER
        );

        Gear g4 = new Gear(
                MODEL, SIZE,
                SPACING * 2, 120, 120,
                90, 0, 0,
                TEETH, Color.GOLDENROD
        );

        Gear g5 = new Gear(
                MODEL, SIZE,
                SPACING, 120, 120,
                90, 0, 0,
                TEETH, Color.GOLDENROD
        );

        Gear g6 = new Gear(
                MODEL, SIZE,
                0, 120, 120,
                90, 0, 0,
                TEETH, Color.GOLDENROD
        );

        Gear g7 = new Gear(
                MODEL, SIZE,
                -120, 120, 240,
                0, 90, 0,
                TEETH, Color.MEDIUMSEAGREEN
        );

        Gear g8 = new Gear(
                MODEL, SIZE,
                -120, 120 - SPACING, 240,
                0, 90, 0,
                TEETH, Color.MEDIUMSEAGREEN
        );

        Gear g9 = new Gear(
                MODEL, SIZE,
                -120, 120 - SPACING * 2, 240,
                0, 90, 0,
                TEETH, Color.MEDIUMSEAGREEN
        );

        Gear g10 = new Gear(
                MODEL, SIZE,
                0, 120 - SPACING * 2, 120,
                0, 0, 0,
                TEETH, Color.web("#B87333")
        );

        Gear g11 = new Gear(
                MODEL, SIZE,
                SPACING, 120 - SPACING * 2, 120,
                0, 0, 0,
                TEETH, Color.SILVER
        );

        Gear g12 = new Gear(
                MODEL, SIZE,
                SPACING + SPACING / Math.sqrt(2),
                120 - SPACING * 2 + SPACING / Math.sqrt(2),
                120,
                0, 0, 45,
                TEETH, Color.CRIMSON
        );

        Gear[] gears = {
                g1, g2, g3, g4, g5, g6,
                g7, g8, g9, g10, g11, g12
        };

        // =========================================
        // CONNECT GEARS
        // =========================================

        g2.connectTo(g1);
        g3.connectTo(g2);
        g4.connectTo(g3);
        g5.connectTo(g4);
        g6.connectTo(g5);
        g7.connectTo(g6);
        g8.connectTo(g7);
        g9.connectTo(g8);
        g10.connectTo(g9);
        g11.connectTo(g10);
        g12.connectTo(g11);

        for (Gear gear : gears) {
            modelGroup.getChildren().add(gear.getHolder());
        }

        Gear importedGear = new Gear(
                "gear.obj", 160,
                800, 0, 0,
                0, 0, 0,
                TEETH, Color.LIGHTCORAL
        );
        Gear importedGear1 = new Gear(
                "gear_01.obj", 160,
                1000, 0, 0,
                0, 0, 0,
                TEETH, Color.LIGHTGREEN
        );
        Gear importedGear2 = new Gear(
                "gear_02.obj", 160,
                1200, 0, 0,
                0, 0, 0,
                TEETH, Color.LIGHTSKYBLUE
        );
        Gear importedGear3 = new Gear(
                "gear_03.obj", 160,
                1400, 0, 0,
                0, 0, 0,
                TEETH, Color.PLUM
        );

        List<Gear.Component> importedComponents = importedGear.getComponents();
        if (importedComponents.size() != 10) {
            throw new IllegalStateException(
                    "Expected 10 separate gears in gear.obj, found "
                            + importedComponents.size()
            );
        }

        importedComponents.get(9).connectTo(importedComponents.get(0));
        importedComponents.get(8).connectTo(importedComponents.get(9));
        importedComponents.get(6).connectTo(importedComponents.get(8));
        importedComponents.get(7).connectTo(importedComponents.get(6));
        importedComponents.get(5).connectTo(importedComponents.get(6));
        importedComponents.get(4).connectTo(importedComponents.get(5));
        importedComponents.get(3).connectTo(importedComponents.get(4));
        importedComponents.get(2).connectTo(importedComponents.get(3));
        importedComponents.get(1).connectTo(importedComponents.get(2));

        importedGear1.getSpinner().rotateProperty().bind(
                g1.getSpinner().rotateProperty()
        );
        importedGear2.getSpinner().rotateProperty().bind(
                g1.getSpinner().rotateProperty()
        );
        importedGear3.getSpinner().rotateProperty().bind(
                g1.getSpinner().rotateProperty()
        );

        Group boxObject = createMovableShape(
                new Box(150, 150, 150),
                Color.ORANGE, 1650, 350, 0
        );
        Group sphereObject = createMovableShape(
                new Sphere(85),
                Color.CORNFLOWERBLUE, 1880, 350, 0
        );
        Group cylinderObject = createMovableShape(
                new Cylinder(75, 170),
                Color.MEDIUMAQUAMARINE, 2110, 350, 0
        );

        modelGroup.getChildren().addAll(
                importedGear.getHolder(),
                importedGear1.getHolder(),
                importedGear2.getHolder(),
                importedGear3.getHolder(),
                boxObject,
                sphereObject,
                cylinderObject
        );

        // =========================================
        // CAMERA
        // =========================================

        PerspectiveCamera camera = new PerspectiveCamera(true);

        camera.setNearClip(0.1);
        camera.setFarClip(20000);
        camera.setFieldOfView(45);

        resetCamera(camera);

        root.getChildren().add(camera);

        // =========================================
        // LIGHTING
        // =========================================

        AmbientLight ambient = new AmbientLight(
                Color.color(0.45, 0.45, 0.45)
        );

        PointLight light1 = new PointLight(Color.WHITE);

        light1.setTranslateX(-500);
        light1.setTranslateY(-500);
        light1.setTranslateZ(-700);

        PointLight light2 = new PointLight(Color.LIGHTBLUE);

        light2.setTranslateX(700);
        light2.setTranslateY(200);
        light2.setTranslateZ(500);

        root.getChildren().addAll(
                ambient, light1, light2
        );

        // =========================================
        // 3D SCENE
        // =========================================

        SubScene subScene = new SubScene(
                root,
                1000,
                800,
                true,
                SceneAntialiasing.DISABLED
        );

        subScene.setFill(Color.web("#191B23"));

        // Camera belongs ONLY to the SubScene
        subScene.setCamera(camera);

        StackPane modelPane = new StackPane(subScene);

        modelPane.setMinSize(0, 0);
        modelPane.setStyle(
                "-fx-background-color: #191B23;"
        );

        subScene.widthProperty().bind(
                modelPane.widthProperty()
        );

        subScene.heightProperty().bind(
                modelPane.heightProperty()
        );

        // =========================================
        // TOP HEADER
        // =========================================

        Label appTitle = createLabel(
                "MECHANICAL GEAR SIMULATOR", 21
        );

        appTitle.setStyle(
                "-fx-text-fill: white;" + "-fx-font-size: 21px;" + "-fx-font-weight: bold;"
        );

        Label subtitle = createLabel("Interactive 3D Visualization", 12);

        subtitle.setStyle("-fx-text-fill: #B5A8DB;" + "-fx-font-size: 12px;");

        VBox header = new VBox(4, appTitle, subtitle);

        header.setPadding(new Insets(15, 22, 15, 22));

        header.setStyle("-fx-background-color: #241D38;" + "-fx-border-color: #51446D;" + "-fx-border-width: 0 0 1 0;");

        // =========================================
        // CONTROL PANEL
        // =========================================

        VBox controlPanel = new VBox(12);

        controlPanel.setPadding(new Insets(20));
        controlPanel.setAlignment(Pos.TOP_CENTER);
        controlPanel.setFillWidth(true);

        controlPanel.setStyle("-fx-background-color: #241F35;");

        Label title = createLabel("Gear Controls", 23);

        title.setStyle("-fx-text-fill: white;" + "-fx-font-size: 23px;" + "-fx-font-weight: bold;");

        Label statusLabel = createLabel("● MOTOR RUNNING", 13);

        statusLabel.setStyle("-fx-text-fill: #4ADE80;" + "-fx-font-weight: bold;");

        // =========================================
        // PLAY AND PAUSE
        // =========================================

        Button playPauseButton = createButton("Pause");

        playPauseButton.setStyle(
                "-fx-background-color: #7653C9;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        playPauseButton.setOnAction(event -> {
            motorRunning = !motorRunning;
        });

        // =========================================
        // SPEED CONTROL
        // =========================================

        Label speedLabel = createLabel("Motor Speed: 12.0 RPM", 14);

        Slider speedSlider = new Slider(0, 60, 12);

        speedSlider.setShowTickLabels(true);
        speedSlider.setShowTickMarks(true);
        speedSlider.setMajorTickUnit(15);
        speedSlider.setBlockIncrement(1);
        speedSlider.setFocusTraversable(false);

        speedSlider.setStyle("-fx-accent: #A78BFA;");

        speedSlider.valueProperty().addListener((obs, oldValue, newValue) -> {
                    motorRPM = newValue.doubleValue();
                }
        );

        // =========================================
        // REVERSE ROTATION
        // =========================================

        Label directionLabel = createLabel("Direction: Forward", 12);

        Button reverseButton = createButton("Reverse Rotation");

        reverseButton.setOnAction(event -> {
            direction *= -1;
        });

        // =========================================
        // EMERGENCY STOP
        // =========================================

        Button stopButton = createButton("EMERGENCY STOP");

        stopButton.setStyle(
                "-fx-background-color: #B91C3C;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        stopButton.setOnAction(event -> {
            motorRunning = false;
            speedSlider.setValue(0);
            pressedKeys.clear();
        });

        // =========================================
        // CAMERA CONTROLS
        // =========================================

        Label cameraTitle = sectionTitle("CAMERA CONTROLS");

        Button resetButton = createButton("Reset View");

        resetButton.setOnAction(event -> {
            resetCamera(camera);
        });

        Button zoomInButton = createButton("Zoom In");

        zoomInButton.setOnAction(event -> {
            zoomCamera(camera, 150);
        });

        Button zoomOutButton = createButton("Zoom Out");

        zoomOutButton.setOnAction(event -> {
            zoomCamera(camera, -150);
        });

        HBox zoomButtons = new HBox(8, zoomInButton, zoomOutButton);

        HBox.setHgrow(zoomInButton, Priority.ALWAYS);
        HBox.setHgrow(zoomOutButton, Priority.ALWAYS);

        ComboBox<String> cameraPreset = new ComboBox<>();

        cameraPreset.getItems().addAll(
                "Perspective View",
                "Front View",
                "Side View",
                "Top View"
        );

        cameraPreset.setValue("Perspective View");
        cameraPreset.setMaxWidth(Double.MAX_VALUE);
        cameraPreset.setFocusTraversable(false);

        cameraPreset.setOnAction(event -> {

            resetCamera(camera);

            switch (cameraPreset.getValue()) {

                case "Front View" -> {
                    rotateX.setAngle(0);
                    rotateY.setAngle(0);
                }

                case "Side View" -> {
                    rotateX.setAngle(0);
                    rotateY.setAngle(90);
                }

                case "Top View" -> {
                    rotateX.setAngle(-90);
                    rotateY.setAngle(0);
                }

                default -> {
                    rotateX.setAngle(-15);
                    rotateY.setAngle(25);
                }
            }
        });

        // =========================================
        // GEAR CUSTOMIZATION
        // =========================================

        Label appearanceTitle = sectionTitle("GEAR APPEARANCE");

        ComboBox<String> gearSelector = new ComboBox<>();

        for (int i = 1; i <= gears.length; i++) {
            gearSelector.getItems().add("Gear " + i);
        }

        gearSelector.getSelectionModel().selectFirst();
        gearSelector.setMaxWidth(Double.MAX_VALUE);
        gearSelector.setFocusTraversable(false);

        ColorPicker colorPicker = new ColorPicker(Color.DODGERBLUE);

        colorPicker.setMaxWidth(Double.MAX_VALUE);
        colorPicker.setFocusTraversable(false);

        Color[] gearColors = {
                Color.DODGERBLUE,
                Color.SILVER,
                Color.SILVER,
                Color.GOLDENROD,
                Color.GOLDENROD,
                Color.GOLDENROD,
                Color.MEDIUMSEAGREEN,
                Color.MEDIUMSEAGREEN,
                Color.MEDIUMSEAGREEN,
                Color.web("#B87333"),
                Color.SILVER,
                Color.CRIMSON
        };

        Color[] originalColors = gearColors.clone();

        for (int i = 0; i < gears.length; i++) {
            changeGearColor(gears[i].getHolder(), gearColors[i]);
        }

        gearSelector.setOnAction(event -> {

            int index = gearSelector.getSelectionModel().getSelectedIndex();

            if (index >= 0) {
                colorPicker.setValue(gearColors[index]);
            }
        });

        colorPicker.setOnAction(event -> {

            int index = gearSelector.getSelectionModel().getSelectedIndex();

            if (index >= 0) {

                Color selectedColor = colorPicker.getValue();

                gearColors[index] = selectedColor;

                changeGearColor(gears[index].getHolder(), selectedColor);
            }
        });

        Button resetColors = createButton("Reset Colors");

        resetColors.setOnAction(event -> {

            for (int i = 0; i < gears.length; i++) {

                gearColors[i] = originalColors[i];

                changeGearColor(gears[i].getHolder(), originalColors[i]);
            }

            int index = gearSelector.getSelectionModel().getSelectedIndex();

            if (index >= 0) {
                colorPicker.setValue(gearColors[index]);
            }
        });

        // =========================================
        // WIREFRAME MODE
        // =========================================

        CheckBox wireframe = new CheckBox("Wireframe Mode");

        wireframe.setSelected(false);
        wireframe.setFocusTraversable(false);

        wireframe.setStyle("-fx-text-fill: #D8CCFF;");

        wireframe.setOnAction(event -> {

            DrawMode mode = wireframe.isSelected()
                    ? DrawMode.LINE
                    : DrawMode.FILL;

            for (Gear gear : gears) {
                changeDrawMode(gear.getHolder(), mode);
            }
        });

        // =========================================
        // BACKGROUND CUSTOMIZATION
        // =========================================

        ComboBox<String> backgroundSelector = new ComboBox<>();

        backgroundSelector.getItems().addAll(
                "Dark Background",
                "Purple Background",
                "Blue Background",
                "Light Background"
        );

        backgroundSelector.setValue("Dark Background");
        backgroundSelector.setMaxWidth(Double.MAX_VALUE);
        backgroundSelector.setFocusTraversable(false);

        backgroundSelector.setOnAction(event -> {

            Color background = switch (backgroundSelector.getValue()) {

                case "Purple Background" -> Color.web("#29203D");

                case "Blue Background" -> Color.web("#142536");

                case "Light Background" -> Color.web("#DCE1EB");

                default -> Color.web("#191B23");
            };

            subScene.setFill(background);
        });

        // =========================================
        // GEAR INFORMATION
        // =========================================

        Label infoTitle = sectionTitle("GEAR INFORMATION");

        Label gearInfo = createLabel(
                "Total Gears: 12\n" +
                        "Teeth per Gear: 20\n" +
                        "Gear Ratio: 1:1\n" +
                        "Model Format: OBJ",
                13
        );

        gearInfo.setMaxWidth(Double.MAX_VALUE);

        RenderingInspector renderingInspector = new RenderingInspector(gears);

        // =========================================
        // KEYBOARD INSTRUCTIONS
        // =========================================

        Label keyboardTitle = sectionTitle("KEYBOARD SHORTCUTS");

        Label instructions = createLabel(
                "P — Play / Pause\n" +
                        "F — Reverse Rotation\n" +
                        "R — Reset View\n" +
                        "Up / Down — Motor Speed\n" +
                        "W / A / S / D — Move\n" +
                        "Space — Move Model Up\n" +
                        "Shift — Move Model Down\n" +
                        "Mouse Drag — Rotate\n" +
                        "Scroll — Zoom\n" +
                        "Esc — Emergency Stop",
                12
        );

        instructions.setStyle("-fx-text-fill: #BDB4D5;" + "-fx-font-size: 12px;");

        instructions.setMaxWidth(Double.MAX_VALUE);

        // =========================================
        // ADD CONTROL PANEL COMPONENTS
        // =========================================

        controlPanel.getChildren().addAll(
                title,
                statusLabel,
                playPauseButton,
                speedLabel,
                speedSlider,
                directionLabel,
                reverseButton,
                stopButton,

                new Separator(),

                cameraTitle,
                cameraPreset,
                resetButton,
                zoomButtons,

                new Separator(),

                appearanceTitle,
                gearSelector,
                colorPicker,
                resetColors,
                wireframe,
                backgroundSelector,

                new Separator(),

                infoTitle,
                gearInfo,

                new Separator(),

                renderingInspector,

                new Separator(),

                keyboardTitle,
                instructions
        );

        ScrollPane panelScroll = new ScrollPane(controlPanel);

        panelScroll.setFitToWidth(true);
        panelScroll.setPrefWidth(290);
        panelScroll.setMinWidth(290);
        panelScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        panelScroll.setFocusTraversable(false);

        panelScroll.setStyle("-fx-background: #241F35;" +
                        "-fx-background-color: #241F35;" +
                        "-fx-border-color: transparent;"
        );

        // =========================================
        // BOTTOM STATUS BAR
        // =========================================

        Label bottomStatus = createLabel("SYSTEM ONLINE", 12);

        Label bottomSpeed = createLabel("12.0 RPM", 12);

        Label bottomInfo = createLabel("12 GEARS  |  3D SIMULATION", 12);

        Region spacer1 = new Region();
        Region spacer2 = new Region();

        HBox.setHgrow(spacer1, Priority.ALWAYS);
        HBox.setHgrow(spacer2, Priority.ALWAYS);

        HBox footer = new HBox(15, bottomStatus, spacer1, bottomSpeed, spacer2, bottomInfo);

        footer.setAlignment(Pos.CENTER_LEFT);
        footer.setPadding(new Insets(10, 20, 10, 20));

        footer.setStyle("-fx-background-color: #241D38;" +
                        "-fx-border-color: #51446D;" +
                        "-fx-border-width: 1 0 0 0;"
        );

        // =========================================
        // MAIN LAYOUT
        // =========================================

        BorderPane mainLayout = new BorderPane();

        mainLayout.setTop(header);
        mainLayout.setCenter(modelPane);
        mainLayout.setRight(panelScroll);
        mainLayout.setBottom(footer);

        mainLayout.setStyle("-fx-background-color: #191B23;");

        Scene scene = new Scene(mainLayout, 1280, 800);

        // Do NOT add scene.setCamera(camera).
        // The camera already belongs to subScene.

        // =========================================
        // KEYBOARD CONTROLS
        // =========================================

        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {

                    KeyCode key = event.getCode();

                    if (scene.getFocusOwner() instanceof ComboBox || scene.getFocusOwner() instanceof ColorPicker) {
                        return;
                    }

                    boolean supported = switch (key) {
                        case P, F, R, UP, DOWN, W, A, S, D, SPACE, SHIFT, ESCAPE -> true;
                        default -> false;
                    };

                    if (!supported) {
                        return;
                    }

                    boolean newPress = pressedKeys.add(key);

                    if (!newPress) {
                        event.consume();
                        return;
                    }

                    switch (key) {

                        case P -> {
                            motorRunning = !motorRunning;
                        }

                        case F -> {
                            direction *= -1;
                        }

                        case R -> {
                            resetCamera(camera);
                        }

                        case UP -> {
                            speedSlider.setValue(Math.min(60, motorRPM + 5));
                        }

                        case DOWN -> {
                            speedSlider.setValue(Math.max(0, motorRPM - 5));
                        }

                        case ESCAPE -> {
                            motorRunning = false;
                            speedSlider.setValue(0);
                            pressedKeys.clear();
                        }

                        default -> {
                        }
                    }

                    event.consume();
                });

        scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
                    pressedKeys.remove(event.getCode());
                }
        );

        stage.focusedProperty().addListener((obs, oldValue, focused) -> {

                    if (!focused) {
                        pressedKeys.clear();
                    }
                }
        );

        // =========================================
        // MOUSE OBJECT MOVEMENT AND ROTATION
        // =========================================

        subScene.setOnMousePressed(event -> {

            modelPane.requestFocus();

            mouseX = event.getSceneX();
            mouseY = event.getSceneY();

            Node pickedNode =
                    event.getPickResult().getIntersectedNode();
            while (pickedNode != null
                    && pickedNode.getParent() != modelGroup) {
                pickedNode = pickedNode.getParent();
            }

            draggedObject = pickedNode instanceof Group group
                    ? group : null;

            if (draggedObject != null) {
                dragPlanePoint = draggedObject.localToScene(Point3D.ZERO);
                Point3D startIntersection = intersectDragPlane(
                        event.getX(), event.getY(), dragPlanePoint,
                        camera, subScene
                );

                if (startIntersection != null) {
                    dragStartPoint = modelGroup.sceneToLocal(startIntersection);
                    dragStartPosition = new Point3D(
                            draggedObject.getTranslateX(),
                            draggedObject.getTranslateY(),
                            draggedObject.getTranslateZ()
                    );
                } else {
                    draggedObject = null;
                }
            }
        });

        subScene.setOnMouseDragged(event -> {

            if (draggedObject != null) {
                Point3D intersection = intersectDragPlane(
                        event.getX(), event.getY(), dragPlanePoint,
                        camera, subScene
                );

                if (intersection != null) {
                    Point3D currentPoint =
                            modelGroup.sceneToLocal(intersection);
                    Point3D movement = currentPoint.subtract(dragStartPoint);

                    draggedObject.setTranslateX(
                            dragStartPosition.getX() + movement.getX()
                    );
                    draggedObject.setTranslateY(
                            dragStartPosition.getY() + movement.getY()
                    );
                    draggedObject.setTranslateZ(
                            dragStartPosition.getZ() + movement.getZ()
                    );
                }
                return;
            }

            double deltaX = event.getSceneX() - mouseX;

            double deltaY = event.getSceneY() - mouseY;

            rotateY.setAngle(rotateY.getAngle() + deltaX * 0.4);

            rotateX.setAngle(rotateX.getAngle() - deltaY * 0.4);

            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

        subScene.setOnMouseReleased(event -> draggedObject = null);

        subScene.setOnScroll(event -> {

            zoomCamera(camera, event.getDeltaY() * 2);

            event.consume();
        });

        // =========================================
        // ANIMATION
        // =========================================

        AnimationTimer animation = new AnimationTimer() {

            private long previousTime = 0;

            @Override
            public void handle(long now) {

                if (previousTime == 0) {
                    previousTime = now;
                    return;
                }

                double deltaTime = (now - previousTime) / 1_000_000_000.0;

                previousTime = now;

                deltaTime = Math.min(deltaTime, 0.05);

                // Animate only the driving gear
                if (motorRunning) {

                    motorAngle += motorRPM * direction * 6 * deltaTime;

                    g1.getSpinner().setRotate(motorAngle);
                    importedComponents.get(0).setAngle(motorAngle);
                }

                // Update status
                if (motorRunning && motorRPM > 0) {

                    statusLabel.setText("● MOTOR RUNNING");

                    statusLabel.setStyle("-fx-text-fill: #4ADE80;" + "-fx-font-weight: bold;");

                    bottomStatus.setText("SYSTEM RUNNING");

                } else {

                    statusLabel.setText("● MOTOR STOPPED");

                    statusLabel.setStyle("-fx-text-fill: #FB7185;" + "-fx-font-weight: bold;");

                    bottomStatus.setText("SYSTEM STOPPED");
                }

                playPauseButton.setText(motorRunning ? "Pause" : "Play");

                speedLabel.setText(String.format("Motor Speed: %.1f RPM", motorRPM));

                bottomSpeed.setText(String.format("%.1f RPM", motorRunning ? motorRPM : 0));

                directionLabel.setText(direction == 1
                                ? "Direction: Forward"
                                : "Direction: Reverse"
                );

                // =====================================
                // CAMERA MOVEMENT
                // =====================================

                double speed = 350 * deltaTime;

                if (pressedKeys.contains(KeyCode.W)) {
                    zoomCamera(camera, speed);
                }

                if (pressedKeys.contains(KeyCode.S)) {
                    zoomCamera(camera, -speed);
                }

                if (pressedKeys.contains(KeyCode.A)) {

                    camera.setTranslateX(camera.getTranslateX() - speed);
                }

                if (pressedKeys.contains(KeyCode.D)) {

                    camera.setTranslateX(camera.getTranslateX() + speed);
                }

                // Space moves the visible model UP
                if (pressedKeys.contains(KeyCode.SPACE)) {

                    camera.setTranslateY(camera.getTranslateY() + speed);
                }

                // Shift moves the visible model DOWN
                if (pressedKeys.contains(KeyCode.SHIFT)) {

                    camera.setTranslateY(camera.getTranslateY() - speed);
                }
            }
        };

        // =========================================
        // DISPLAY APPLICATION
        // =========================================

        stage.setTitle("3D Mechanical Gear Simulator");

        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(650);

        stage.setOnHidden(event -> {
            animation.stop();
        });

        stage.show();

        modelPane.requestFocus();

        animation.start();
    }

    // =========================================
    // HELPER METHODS
    // =========================================

    private Button createButton(String text) {

        Button button = new Button(text);

        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(36);
        button.setMinHeight(36);
        button.setFocusTraversable(false);
        button.setStyle(BUTTON_STYLE);

        return button;
    }

    private Label createLabel(String text, int size) {

        Label label = new Label(text);

        label.setStyle("-fx-text-fill: white;" + "-fx-font-size: " + size + "px;");

        label.setWrapText(true);

        return label;
    }

    private Label sectionTitle(String text) {

        Label label = new Label(text);

        label.setMaxWidth(Double.MAX_VALUE);

        label.setStyle("-fx-text-fill: #BCA7FF;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;"
        );

        return label;
    }

    private void resetCamera(PerspectiveCamera camera) {

        camera.setTranslateX(620);
        camera.setTranslateY(-100);
        camera.setTranslateZ(-2700);

        rotateX.setAngle(-15);
        rotateY.setAngle(25);
    }

    private void zoomCamera(PerspectiveCamera camera, double amount) {

        double newZ = camera.getTranslateZ() + amount;

        newZ = Math.max(-6000, Math.min(-650, newZ));

        camera.setTranslateZ(newZ);
    }

    private Group createMovableShape(Shape3D shape,
                                     Color color,
                                     double x,
                                     double y,
                                     double z) {
        shape.setMaterial(createMaterial(color));
        Group object = new Group(shape);
        object.setTranslateX(x);
        object.setTranslateY(y);
        object.setTranslateZ(z);
        return object;
    }

    private Group createCoordinateSystem() {
        Group axes = new Group();
        axes.setMouseTransparent(true);

        Box xAxis = new Box(2000, 3, 3);
        xAxis.setMaterial(createMaterial(Color.RED));

        Box yAxis = new Box(3, 2000, 3);
        yAxis.setMaterial(createMaterial(Color.LIMEGREEN));

        Box zAxis = new Box(3, 3, 2000);
        zAxis.setMaterial(createMaterial(Color.DODGERBLUE));

        axes.getChildren().addAll(
                xAxis,
                yAxis,
                zAxis,
                createAxisLabel("X", Color.RED, 1020, 0, 0),
                createAxisLabel("Y", Color.LIMEGREEN, 0, 1020, 0),
                createAxisLabel("Z", Color.DODGERBLUE, 0, 0, 1020)
        );
        return axes;
    }

    private Text createAxisLabel(String label,
                                 Color color,
                                 double x,
                                 double y,
                                 double z) {
        Text text = new Text(label);
        text.setFill(color);
        text.setScaleX(4);
        text.setScaleY(4);
        text.setTranslateX(x);
        text.setTranslateY(y);
        text.setTranslateZ(z);
        return text;
    }

    private Point3D intersectDragPlane(double sceneX,
                                       double sceneY,
                                       Point3D planePoint,
                                       PerspectiveCamera camera,
                                       SubScene subScene) {
        double width = subScene.getWidth();
        double height = subScene.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }

        double halfHeight = Math.tan(
                Math.toRadians(camera.getFieldOfView() / 2)
        );
        double aspectRatio = width / height;
        double cameraX = (2 * sceneX / width - 1)
                * aspectRatio * halfHeight;
        double cameraY = (2 * sceneY / height - 1) * halfHeight;

        Point3D rayOrigin = camera.localToScene(Point3D.ZERO);
        Point3D rayDirection = camera.localToScene(
                new Point3D(cameraX, cameraY, 1)
        ).subtract(rayOrigin).normalize();
        Point3D planeNormal = camera.localToScene(
                new Point3D(0, 0, 1)
        ).subtract(rayOrigin).normalize();

        double denominator = rayDirection.dotProduct(planeNormal);
        if (Math.abs(denominator) < 1e-8) {
            return null;
        }

        double distance = planePoint.subtract(rayOrigin)
                .dotProduct(planeNormal) / denominator;
        if (distance < 0) {
            return null;
        }

        return rayOrigin.add(rayDirection.multiply(distance));
    }

    private PhongMaterial createMaterial(Color color) {
        PhongMaterial material = new PhongMaterial(color);
        material.setSpecularColor(Color.WHITE);
        material.setSpecularPower(32);
        return material;
    }

    private void changeGearColor(Node node, Color color) {

        if (node instanceof MeshView meshView) {
            meshView.setMaterial(createMaterial(color));
        }

        if (node instanceof Parent parent) {

            for (Node child : parent.getChildrenUnmodifiable()) {

                changeGearColor(child, color);
            }
        }
    }

    private void changeDrawMode(Node node, DrawMode mode) {

        if (node instanceof MeshView meshView) {
            meshView.setDrawMode(mode);
        }

        if (node instanceof Parent parent) {

            for (Node child : parent.getChildrenUnmodifiable()) {

                changeDrawMode(child, mode);
            }
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}
