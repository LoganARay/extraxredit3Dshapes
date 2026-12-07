package org.example.extraxredit3dshapes;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Point3D;
import javafx.scene.*;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;
import javafx.scene.shape.Shape3D;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.paint.Material;
import javafx.scene.shape.MeshView;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ModelView extends Application {

    private final Set<KeyCode> pressedKeys =
            new HashSet<>();

    private final Rotate rotateX =
            new Rotate(-15, Rotate.X_AXIS);

    private final Rotate rotateY =
            new Rotate(25, Rotate.Y_AXIS);

    private double mouseX;
    private double mouseY;

    private Group draggedObject;
    private Point3D dragPlanePoint;
    private Point3D dragStartPoint;
    private Point3D dragStartPosition;

    private double motorAngle = 0;
    private double motorRPM = 12;

    private boolean motorRunning = true;

    private final String MODEL = "gear_02.obj";

    private final double SIZE = 250;
    private final double SPACING = 230;

    private final int TEETH = 20;

    @Override
    public void start(Stage stage) throws Exception {

        Group root = new Group();
        Group modelGroup = new Group();

        modelGroup.getTransforms().addAll(
                rotateX, rotateY
        );

        modelGroup.getChildren().add(createCoordinateSystem());
        root.getChildren().add(modelGroup);

        // =========================================
        // GEAR 1 - Main driving gear
        // =========================================

        Gear g1 = new Gear(
                MODEL, SIZE,
                0, 0, 0,
                0, 0, 0,
                TEETH, Color.DODGERBLUE
        );

        // =========================================
        // GEARS 2 AND 3 - Vertical gears
        // =========================================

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

        // =========================================
        // GEAR 4 - Turns the rotation 90 degrees
        // =========================================

        Gear g4 = new Gear(
                MODEL, SIZE,
                SPACING * 2, 120, 120,
                90, 0, 0,
                TEETH, Color.GOLDENROD
        );

        // =========================================
        // GEARS 5 AND 6 - Flat horizontal gears
        // =========================================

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

        // =========================================
        // GEAR 7 - Sideways gear
        // =========================================

        Gear g7 = new Gear(
                MODEL, SIZE,
                -120, 120, 240,
                0, 90, 0,
                TEETH, Color.MEDIUMSEAGREEN
        );

        // =========================================
        // GEARS 8 AND 9 - Vertical sideways gears
        // =========================================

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

        // =========================================
        // GEAR 10 - Returns to original orientation
        // =========================================

        Gear g10 = new Gear(
                MODEL, SIZE,
                0, 120 - SPACING * 2, 120,
                0, 0, 0,
                TEETH, Color.web("#B87333")
        );

        // =========================================
        // GEAR 11 - Upper vertical gear
        // =========================================

        Gear g11 = new Gear(
                MODEL, SIZE,
                SPACING, 120 - SPACING * 2, 120,
                0, 0, 0,
                TEETH, Color.SILVER
        );

        // =========================================
        // GEAR 12 - Diagonal gear
        // =========================================

        Gear g12 = new Gear(
                MODEL, SIZE,
                SPACING + SPACING / Math.sqrt(2),
                120 - SPACING * 2
                        + SPACING / Math.sqrt(2),
                120,
                0, 0, 45,
                TEETH, Color.CRIMSON
        );

        // =========================================
        // IMPORTED MODEL PREVIEWS
        // =========================================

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

        applyMaterial(g1.getHolder(), createMaterial(Color.DODGERBLUE));
        applyMaterial(g2.getHolder(), createMaterial(Color.SILVER));
        applyMaterial(g3.getHolder(), createMaterial(Color.SILVER));
        applyMaterial(g4.getHolder(), createMaterial(Color.GOLDENROD));
        applyMaterial(g5.getHolder(), createMaterial(Color.GOLDENROD));
        applyMaterial(g6.getHolder(), createMaterial(Color.GOLDENROD));
        applyMaterial(g7.getHolder(), createMaterial(Color.MEDIUMSEAGREEN));
        applyMaterial(g8.getHolder(), createMaterial(Color.MEDIUMSEAGREEN));
        applyMaterial(g9.getHolder(), createMaterial(Color.MEDIUMSEAGREEN));
        applyMaterial(g10.getHolder(), createMaterial(Color.web("#B87333")));
        applyMaterial(g11.getHolder(), createMaterial(Color.SILVER));
        applyMaterial(g12.getHolder(), createMaterial(Color.CRIMSON));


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

        List<Gear.Component> importedComponents =
                importedGear.getComponents();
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

        // =========================================
        // CONNECT ALL 12 GEARS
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

        // Add every gear to the scene
        modelGroup.getChildren().addAll(
                g1.getHolder(),
                g2.getHolder(),
                g3.getHolder(),
                g4.getHolder(),
                g5.getHolder(),
                g6.getHolder(),
                g7.getHolder(),
                g8.getHolder(),
                g9.getHolder(),
                g10.getHolder(),
                g11.getHolder(),
                g12.getHolder(),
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

        PerspectiveCamera camera =
                new PerspectiveCamera(true);

        camera.setNearClip(0.1);
        camera.setFarClip(20000);

        camera.setTranslateX(620);
        camera.setTranslateY(-100);
        camera.setTranslateZ(-2700);

        camera.setFieldOfView(45);

        root.getChildren().add(camera);

        // =========================================
        // LIGHTING
        // =========================================

        AmbientLight ambient =
                new AmbientLight(
                        Color.color(0.45, 0.45, 0.45)
                );

        PointLight light1 =
                new PointLight(Color.WHITE);

        light1.setTranslateX(-500);
        light1.setTranslateY(-500);
        light1.setTranslateZ(-700);

        PointLight light2 =
                new PointLight(Color.LIGHTBLUE);

        light2.setTranslateX(700);
        light2.setTranslateY(200);
        light2.setTranslateZ(500);

        root.getChildren().addAll(
                ambient, light1, light2
        );

        // =========================================
        // SCENE
        // =========================================

        Scene scene = new Scene(
                root,
                1280,
                800,
                true,
                SceneAntialiasing.BALANCED
        );

        scene.setFill(Color.rgb(25, 28, 35));
        scene.setCamera(camera);

        // =========================================
        // KEYBOARD CONTROLS
        // =========================================

        scene.setOnKeyPressed(event -> {

            boolean newPress =
                    pressedKeys.add(event.getCode());

            if (!newPress) {
                return;
            }

            switch (event.getCode()) {

                case P ->
                        motorRunning = !motorRunning;

                case UP ->
                        motorRPM += 5;

                case DOWN ->
                        motorRPM = Math.max(
                                0, motorRPM - 5
                        );

                case F ->
                        motorRPM = -motorRPM;

                case R -> {

                    camera.setTranslateX(620);
                    camera.setTranslateY(-100);
                    camera.setTranslateZ(-2700);

                    rotateX.setAngle(-15);
                    rotateY.setAngle(25);
                }

                default -> {
                }
            }
        });

        scene.setOnKeyReleased(event ->
                pressedKeys.remove(event.getCode())
        );

        stage.focusedProperty().addListener(
                (obs, oldValue, focused) -> {

                    if (!focused) {
                        pressedKeys.clear();
                    }
                }
        );

        // =========================================
        // MOUSE OBJECT MOVEMENT AND ROTATION
        // =========================================

        scene.setOnMousePressed(event -> {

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
                dragPlanePoint =
                        draggedObject.localToScene(Point3D.ZERO);
                Point3D startIntersection = intersectDragPlane(
                        mouseX, mouseY, dragPlanePoint, camera, scene
                );

                if (startIntersection != null) {
                    dragStartPoint =
                            modelGroup.sceneToLocal(startIntersection);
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

        scene.setOnMouseDragged(event -> {

            if (draggedObject != null) {
                Point3D intersection = intersectDragPlane(
                        event.getSceneX(),
                        event.getSceneY(),
                        dragPlanePoint,
                        camera,
                        scene
                );

                if (intersection != null) {
                    Point3D currentPoint =
                            modelGroup.sceneToLocal(intersection);
                    Point3D movement =
                            currentPoint.subtract(dragStartPoint);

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

            double deltaX =
                    event.getSceneX() - mouseX;

            double deltaY =
                    event.getSceneY() - mouseY;

            rotateY.setAngle(
                    rotateY.getAngle() + deltaX * 0.4
            );

            rotateX.setAngle(
                    rotateX.getAngle() - deltaY * 0.4
            );

            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

        scene.setOnMouseReleased(event -> draggedObject = null);

        // Mouse wheel zoom
        scene.setOnScroll(event -> {

            camera.setTranslateZ(
                    camera.getTranslateZ()
                            + event.getDeltaY()
            );
        });

        // =========================================
        // ANIMATION AND MOTOR
        // =========================================

        AnimationTimer animation =
                new AnimationTimer() {

                    private long previousTime = 0;

                    @Override
                    public void handle(long now) {

                        if (previousTime == 0) {

                            previousTime = now;
                            return;
                        }

                        double deltaTime =
                                (now - previousTime)
                                        / 1_000_000_000.0;

                        previousTime = now;

                        deltaTime = Math.min(deltaTime, 0.05);

                        // Animate ONLY the driving gear
                        if (motorRunning) {

                            motorAngle +=
                                    motorRPM * 6 * deltaTime;

                            g1.getSpinner().setRotate(
                                    motorAngle
                            );
                            importedComponents.get(0).setAngle(
                                    motorAngle
                            );
                        }

                        // Camera movement
                        double speed = 350 * deltaTime;

                        if (pressedKeys.contains(KeyCode.W)) {

                            camera.setTranslateZ(
                                    camera.getTranslateZ()
                                            + speed
                            );
                        }

                        if (pressedKeys.contains(KeyCode.S)) {

                            camera.setTranslateZ(
                                    camera.getTranslateZ()
                                            - speed
                            );
                        }

                        if (pressedKeys.contains(KeyCode.A)) {

                            camera.setTranslateX(
                                    camera.getTranslateX()
                                            - speed
                            );
                        }

                        if (pressedKeys.contains(KeyCode.D)) {

                            camera.setTranslateX(
                                    camera.getTranslateX()
                                            + speed
                            );
                        }

                        if (pressedKeys.contains(KeyCode.SPACE)) {

                            camera.setTranslateY(
                                    camera.getTranslateY()
                                            - speed
                            );
                        }

                        if (pressedKeys.contains(KeyCode.SHIFT)) {

                            camera.setTranslateY(
                                    camera.getTranslateY()
                                            + speed
                            );
                        }
                    }
                };

        animation.start();

        stage.setOnHidden(event -> animation.stop());

        stage.setTitle("3D Mechanical Gear Simulator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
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

    private PhongMaterial createMaterial(Color color) {
        PhongMaterial material = new PhongMaterial(color);
        material.setSpecularColor(Color.WHITE);
        material.setSpecularPower(64);
        return material;
    }

    private void applyMaterial(Node node, Material material) {
        if (node instanceof MeshView meshView) {
            meshView.setMaterial(material);
        }

        if (node instanceof Parent parent) {
            for (Node child : parent.getChildrenUnmodifiable()) {
                applyMaterial(child, material);
            }
        }
    }

    private Group createCoordinateSystem() {
        Group axes = new Group();
        axes.setMouseTransparent(true);

        Box xAxis = new Box(2000, 3, 3);
        xAxis.setMaterial(new javafx.scene.paint.PhongMaterial(Color.RED));

        Box yAxis = new Box(3, 2000, 3);
        yAxis.setMaterial(new javafx.scene.paint.PhongMaterial(Color.LIMEGREEN));

        Box zAxis = new Box(3, 3, 2000);
        zAxis.setMaterial(new javafx.scene.paint.PhongMaterial(Color.DODGERBLUE));

        Text xLabel = createAxisLabel("X", Color.RED, 1020, 0, 0);
        Text yLabel = createAxisLabel("Y", Color.LIMEGREEN, 0, 1020, 0);
        Text zLabel = createAxisLabel("Z", Color.DODGERBLUE, 0, 0, 1020);

        axes.getChildren().addAll(xAxis, yAxis, zAxis, xLabel, yLabel, zLabel);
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
                                       Scene scene) {
        double halfHeight = Math.tan(
                Math.toRadians(camera.getFieldOfView() / 2)
        );
        double aspectRatio = scene.getWidth() / scene.getHeight();
        double cameraX = (2 * sceneX / scene.getWidth() - 1)
                * aspectRatio * halfHeight;
        double cameraY = (2 * sceneY / scene.getHeight() - 1)
                * halfHeight;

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
}
