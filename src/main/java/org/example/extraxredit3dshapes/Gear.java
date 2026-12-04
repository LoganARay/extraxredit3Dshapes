package org.example.extraxredit3dshapes;

import javafx.geometry.Bounds;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.MeshView;
import javafx.scene.transform.Rotate;

import org.fxyz3d.importers.Importer3D;
import org.fxyz3d.importers.Model3D;

import java.net.URL;

public class Gear {

    private final Group holder;
    private final Group spinner;
    private final int teeth;

    public Gear(String file,
                double size,
                double x,
                double y,
                double z,
                double angleX,
                double angleY,
                double angleZ,
                int teeth,
                Color color) throws Exception {

        this.teeth = teeth;

        // Import OBJ model
        URL path = getClass().getResource("models/" + file);

        if (path == null) {
            throw new IllegalStateException(
                    "Gear model not found: " + file
            );
        }

        Model3D model = Importer3D.load(path);
        Group mesh = model.getRoot();

        // Obtain original dimensions
        Bounds bounds = mesh.getBoundsInLocal();

        // Center the model
        mesh.setTranslateX(
                -(bounds.getMinX() + bounds.getMaxX()) / 2
        );

        mesh.setTranslateY(
                -(bounds.getMinY() + bounds.getMaxY()) / 2
        );

        mesh.setTranslateZ(
                -(bounds.getMinZ() + bounds.getMaxZ()) / 2
        );

        // Scale the model
        double originalSize = Math.max(
                bounds.getWidth(),
                Math.max(
                        bounds.getHeight(),
                        bounds.getDepth()
                )
        );

        double scale = size / originalSize;

        spinner = new Group(mesh);

        spinner.setScaleX(scale);
        spinner.setScaleY(scale);
        spinner.setScaleZ(scale);

        // Local spinning axis
        spinner.setRotationAxis(Rotate.Z_AXIS);

        // Separate orientation from spinning
        holder = new Group(spinner);

        holder.getTransforms().addAll(
                new Rotate(angleX, Rotate.X_AXIS),
                new Rotate(angleY, Rotate.Y_AXIS),
                new Rotate(angleZ, Rotate.Z_AXIS)
        );

        // Position in 3D space
        holder.setTranslateX(x);
        holder.setTranslateY(y);
        holder.setTranslateZ(z);

        // Apply material
        PhongMaterial material = new PhongMaterial(color);

        material.setSpecularColor(Color.WHITE);
        material.setSpecularPower(32);

        applyMaterial(mesh, material);
    }

    // Recursively color imported meshes
    private void applyMaterial(Node node,
                               PhongMaterial material) {

        if (node instanceof MeshView meshView) {
            meshView.setMaterial(material);
        }

        if (node instanceof Parent parent) {

            for (Node child :
                    parent.getChildrenUnmodifiable()) {

                applyMaterial(child, material);
            }
        }
    }

    // Connect this gear to another gear
    public void connectTo(Gear drivingGear) {

        double ratio =
                (double) drivingGear.teeth / this.teeth;

        spinner.rotateProperty().bind(
                drivingGear.spinner.rotateProperty()
                        .multiply(-ratio)
                        .add(180.0 / teeth)
        );
    }

    // Connect with custom direction and alignment
    public void connectTo(Gear drivingGear,
                          double direction,
                          double offset) {

        double ratio =
                (double) drivingGear.teeth / this.teeth;

        spinner.rotateProperty().bind(
                drivingGear.spinner.rotateProperty()
                        .multiply(direction * ratio)
                        .add(offset)
        );
    }

    public Group getHolder() {
        return holder;
    }

    public Group getSpinner() {
        return spinner;
    }

    public int getTeeth() {
        return teeth;
    }

    public void setPosition(double x,
                            double y,
                            double z) {

        holder.setTranslateX(x);
        holder.setTranslateY(y);
        holder.setTranslateZ(z);
    }
}
