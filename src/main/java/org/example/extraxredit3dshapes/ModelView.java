package org.example.extraxredit3dshapes;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

import java.util.HashSet;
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
                g12.getHolder()
        );

        // =========================================
        // CAMERA
        // =========================================

        PerspectiveCamera camera =
                new PerspectiveCamera(true);

        camera.setNearClip(0.1);
        camera.setFarClip(20000);

        camera.setTranslateX(150);
        camera.setTranslateY(-100);
        camera.setTranslateZ(-1800);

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

                    camera.setTranslateX(150);
                    camera.setTranslateY(-100);
                    camera.setTranslateZ(-1800);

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
        // MOUSE ROTATION
        // =========================================

        scene.setOnMousePressed(event -> {

            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

        scene.setOnMouseDragged(event -> {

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
}
