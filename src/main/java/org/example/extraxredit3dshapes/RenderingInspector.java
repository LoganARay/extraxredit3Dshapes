package org.example.extraxredit3dshapes;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.animation.Interpolator;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.MeshView;
import javafx.scene.shape.TriangleMesh;
import javafx.util.Duration;

public class RenderingInspector extends VBox {

    private final Gear[] gears;

    private final double[] originalX;
    private final double[] originalY;
    private final double[] originalZ;

    private double centerX;
    private double centerY;
    private double centerZ;

    private int meshCount = 0;
    private long vertexCount = 0;
    private long triangleCount = 0;

    private Timeline animation;

    public RenderingInspector(Gear[] gears) {

        this.gears = gears;

        originalX = new double[gears.length];
        originalY = new double[gears.length];
        originalZ = new double[gears.length];

        setSpacing(12);
        setFillWidth(true);
        setMaxWidth(Double.MAX_VALUE);

        // Store original gear positions
        for (int i = 0; i < gears.length; i++) {

            Node holder = gears[i].getHolder();

            originalX[i] = holder.getTranslateX();
            originalY[i] = holder.getTranslateY();
            originalZ[i] = holder.getTranslateZ();

            centerX += originalX[i];
            centerY += originalY[i];
            centerZ += originalZ[i];

            analyzeGeometry(holder);
        }

        if (gears.length > 0) {
            centerX /= gears.length;
            centerY /= gears.length;
            centerZ /= gears.length;
        }

        // Main title
        Label title = sectionTitle(
                "3D ASSEMBLY EXPLORER"
        );

        title.setStyle(
                "-fx-text-fill: #C4B5FD;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        Label subtitle = description(
                "Explore imported mesh geometry and " +
                        "interactive 3D spatial transformations."
        );

        // =========================================
        // MESH GEOMETRY DASHBOARD
        // =========================================

        Label geometryTitle = sectionTitle(
                "01 — MESH GEOMETRY ANALYSIS"
        );

        GridPane statistics = new GridPane();

        statistics.setHgap(8);
        statistics.setVgap(8);

        ColumnConstraints first = new ColumnConstraints();
        first.setPercentWidth(50);

        ColumnConstraints second = new ColumnConstraints();
        second.setPercentWidth(50);

        statistics.getColumnConstraints().addAll(
                first, second
        );

        statistics.add(
                statCard(
                        String.valueOf(gears.length),
                        "Gear Assemblies"
                ), 0, 0
        );

        statistics.add(
                statCard(
                        String.valueOf(meshCount),
                        "Mesh Objects"
                ), 1, 0
        );

        statistics.add(
                statCard(
                        String.format("%,d", vertexCount),
                        "Vertices"
                ), 0, 1
        );

        statistics.add(
                statCard(
                        String.format("%,d", triangleCount),
                        "Triangles"
                ), 1, 1
        );

        Label geometryDescription = description(
                "Geometry statistics are calculated " +
                        "directly from JavaFX TriangleMesh data."
        );

        // =========================================
        // INTERACTIVE EXPLODED VIEW
        // =========================================

        Label explosionTitle = sectionTitle(
                "02 — INTERACTIVE EXPLODED VIEW"
        );

        Label explosionDescription = description(
                "Separate the gear assemblies to inspect " +
                        "their individual structure and spatial layout."
        );

        Label distanceLabel = new Label(
                "Explosion Distance: 0%"
        );

        distanceLabel.setStyle(
                "-fx-text-fill: #D8CCFF;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;"
        );

        Slider explosionSlider = new Slider(
                0, 100, 0
        );

        explosionSlider.setShowTickLabels(true);
        explosionSlider.setShowTickMarks(true);
        explosionSlider.setMajorTickUnit(25);
        explosionSlider.setMinorTickCount(4);
        explosionSlider.setBlockIncrement(5);
        explosionSlider.setFocusTraversable(false);

        // =========================================
        // ASSEMBLY STATUS
        // =========================================

        Label assemblyStatus = new Label(
                "ASSEMBLED"
        );

        assemblyStatus.setStyle(
                "-fx-text-fill: #4ADE80;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        assemblyStatus.setWrapText(true);

        Label statusDescription = description(
                "All gears are in their original positions."
        );

        VBox statusCard = new VBox(
                6,
                description("Assembly Status"),
                assemblyStatus,
                statusDescription
        );

        statusCard.setPadding(new Insets(12));

        statusCard.setStyle(
                "-fx-background-color: #322B46;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #51446D;" +
                        "-fx-border-radius: 8;"
        );

        // =========================================
        // EXPLOSION SLIDER EVENT
        // =========================================

        explosionSlider.valueProperty().addListener(
                (observable, oldValue, newValue) -> {

                    double amount = newValue.doubleValue();

                    applyExplosion(amount);

                    distanceLabel.setText(
                            String.format(
                                    "Explosion Distance: %.0f%%",
                                    amount
                            )
                    );

                    if (amount <= 0.01) {

                        assemblyStatus.setText("ASSEMBLED");

                        assemblyStatus.setStyle(
                                "-fx-text-fill: #4ADE80;" +
                                        "-fx-font-size: 16px;" +
                                        "-fx-font-weight: bold;"
                        );

                        statusDescription.setText(
                                "All gears are in their " +
                                        "original positions."
                        );

                    } else if (amount >= 99.99) {

                        assemblyStatus.setText(
                                "FULLY EXPLODED"
                        );

                        assemblyStatus.setStyle(
                                "-fx-text-fill: #FFAA55;" +
                                        "-fx-font-size: 16px;" +
                                        "-fx-font-weight: bold;"
                        );

                        statusDescription.setText(
                                "Gear assemblies are fully " +
                                        "separated for inspection."
                        );

                    } else {

                        assemblyStatus.setText(
                                "PARTIALLY EXPLODED"
                        );

                        assemblyStatus.setStyle(
                                "-fx-text-fill: #FACC15;" +
                                        "-fx-font-size: 16px;" +
                                        "-fx-font-weight: bold;"
                        );

                        statusDescription.setText(
                                "Gear positions are being " +
                                        "spatially transformed."
                        );
                    }
                }
        );

        explosionSlider.setOnMousePressed(event -> {
            if (animation != null) {
                animation.stop();
            }
        });

        // =========================================
        // ANIMATED CONTROL BUTTONS
        // =========================================

        Button explodeButton = createButton(
                "Explode Assembly",
                "#7653C9"
        );

        Button reassembleButton = createButton(
                "Reassemble",
                "#45405C"
        );

        explodeButton.setOnAction(event ->
                animateExplosion(explosionSlider, 100)
        );

        reassembleButton.setOnAction(event ->
                animateExplosion(explosionSlider, 0)
        );

        // =========================================
        // TRANSFORMATION INFORMATION
        // =========================================

        Label technicalTitle = sectionTitle(
                "03 — TRANSFORMATION DETAILS"
        );

        Label technicalDescription = description(
                "The exploded view uses JavaFX translation " +
                        "properties to move gear assemblies away " +
                        "from their shared center. Original mesh " +
                        "geometry and rotation bindings are preserved."
        );

        Label transformationFormula = new Label(
                "Position = Original + Displacement"
        );

        transformationFormula.setWrapText(true);

        transformationFormula.setStyle(
                "-fx-text-fill: #C4B5FD;" +
                        "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;"
        );

        VBox technicalCard = new VBox(
                8,
                transformationFormula,
                technicalDescription
        );

        technicalCard.setPadding(new Insets(10));

        technicalCard.setStyle(
                "-fx-background-color: #322B46;" +
                        "-fx-background-radius: 8;"
        );

        // =========================================
        // BUILD CONTROL PANEL
        // =========================================

        getChildren().addAll(

                title,
                subtitle,

                new Separator(),

                geometryTitle,
                statistics,
                geometryDescription,

                new Separator(),

                explosionTitle,
                explosionDescription,
                distanceLabel,
                explosionSlider,

                explodeButton,
                reassembleButton,

                statusCard,

                new Separator(),

                technicalTitle,
                technicalCard
        );
    }

    // =========================================
    // RECURSIVE MESH GEOMETRY ANALYSIS
    // =========================================

    private void analyzeGeometry(Node node) {

        if (node instanceof MeshView meshView) {

            meshCount++;

            if (meshView.getMesh()
                    instanceof TriangleMesh mesh) {

                vertexCount +=
                        mesh.getPoints().size()
                                / mesh.getPointElementSize();

                triangleCount +=
                        mesh.getFaces().size()
                                / mesh.getFaceElementSize();
            }
        }

        if (node instanceof Parent parent) {

            for (Node child :
                    parent.getChildrenUnmodifiable()) {

                analyzeGeometry(child);
            }
        }
    }

    // =========================================
    // APPLY EXPLODED VIEW TRANSFORMATIONS
    // =========================================

    private void applyExplosion(double percentage) {

        double factor = percentage / 100.0;

        double expansion = 0.65;

        for (int i = 0; i < gears.length; i++) {

            double offsetX =
                    (originalX[i] - centerX)
                            * factor * expansion;

            double offsetY =
                    (originalY[i] - centerY)
                            * factor * expansion;

            double offsetZ =
                    (originalZ[i] - centerZ)
                            * factor * expansion;

            Node holder = gears[i].getHolder();

            holder.setTranslateX(
                    originalX[i] + offsetX
            );

            holder.setTranslateY(
                    originalY[i] + offsetY
            );

            holder.setTranslateZ(
                    originalZ[i] + offsetZ
            );
        }
    }

    // =========================================
    // SMOOTH EXPLOSION AND REASSEMBLY
    // =========================================

    private void animateExplosion(
            Slider slider,
            double target
    ) {

        if (animation != null) {
            animation.stop();
        }

        animation = new Timeline(

                new KeyFrame(
                        Duration.ZERO,
                        new KeyValue(
                                slider.valueProperty(),
                                slider.getValue()
                        )
                ),

                new KeyFrame(
                        Duration.millis(900),
                        new KeyValue(
                                slider.valueProperty(),
                                target,
                                Interpolator.EASE_BOTH
                        )
                )
        );

        animation.play();
    }

    // =========================================
    // GEOMETRY STATISTIC CARDS
    // =========================================

    private VBox statCard(String value, String name) {

        Label number = new Label(value);

        number.setStyle(
                "-fx-text-fill: #C4B5FD;" +
                        "-fx-font-size: 17px;" +
                        "-fx-font-weight: bold;"
        );

        Label label = description(name);

        VBox card = new VBox(5, number, label);

        card.setPadding(new Insets(8));
        card.setMaxWidth(Double.MAX_VALUE);

        card.setStyle(
                "-fx-background-color: #322B46;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #51446D;" +
                        "-fx-border-radius: 8;"
        );

        return card;
    }

    // =========================================
    // UI STYLING HELPERS
    // =========================================

    private Label sectionTitle(String text) {

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill: #BCA7FF;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;"
        );

        label.setWrapText(true);

        return label;
    }

    private Label description(String text) {

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill: #BDB4D5;" +
                        "-fx-font-size: 11px;"
        );

        label.setWrapText(true);
        label.setMaxWidth(Double.MAX_VALUE);

        return label;
    }

    private Button createButton(
            String text,
            String background
    ) {

        Button button = new Button(text);

        button.setMaxWidth(Double.MAX_VALUE);
        button.setFocusTraversable(false);

        button.setStyle(
                "-fx-background-color: " + background + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10;" +
                        "-fx-cursor: hand;"
        );

        return button;
    }
}