/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package housewithwindowpaneslab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 *
 * @author 6241246
 */
public class HouseWithWindowPanesLab extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        launch(args);
    }

    @Override
    public void start(Stage stage) {
       Pane root = new Pane();

        final double W = 760, H = 520;

        Rectangle sky = new Rectangle(0, 0, W, H);
        sky.setFill(Color.ALICEBLUE);

        Rectangle grass = new Rectangle(0, 430, W, 90);
        grass.setFill(Color.rgb(120, 200, 120));
        grass.setStroke(Color.rgb(80, 160, 80));

        Circle sun = new Circle(W - 90, 90, 45);
        sun.setFill(Color.GOLD);
        sun.setStroke(Color.ORANGE);

        Line ray1 = new Line(670, 90, 750, 90);
        Line ray2 = new Line(640, 90, 560, 90);
        Line ray3 = new Line(670, 60, 750, 30);
        Line ray4 = new Line(640, 120, 560, 150);
        Line ray5 = new Line(640, 60, 560, 30);
        Line ray6 = new Line(670, 120, 750, 150);
        Line ray7 = new Line(675, 55, 675, 15);
        Line ray8 = new Line(675, 125, 675, 165);

        for (Line ray : new Line[]{ray1, ray2, ray3, ray4, ray5, ray6, ray7, ray8}) {
            ray.setStroke(Color.GOLDENROD);
        }

        Rectangle base = new Rectangle(240, 260, 300, 170);
        base.setFill(Color.BEIGE);
        base.setStroke(Color.SIENNA);

        Polygon roof = new Polygon(240.0, 260.0, 390.0, 150.0, 540.0, 260.0);
        roof.setFill(Color.DARKRED);
        roof.setStroke(Color.BLACK);

        Rectangle chimney = new Rectangle(300, 165, 36, 80);
        chimney.setFill(Color.FIREBRICK);
        chimney.setStroke(Color.BLACK);

        Rectangle door = new Rectangle(370, 320, 60, 110);
        door.setFill(Color.SADDLEBROWN);
        door.setStroke(Color.BLACK);

        Rectangle winL = new Rectangle(270, 285, 70, 60);
        winL.setFill(Color.LIGHTSKYBLUE);
        winL.setStroke(Color.BLACK);

        Rectangle winR = new Rectangle(440, 285, 70, 60);
        winR.setFill(Color.LIGHTSKYBLUE);
        winR.setStroke(Color.BLACK);

        Line winL_h = new Line(270, 315, 340, 315);
        Line winL_v = new Line(305, 285, 305, 345);
        Line winR_h = new Line(440, 315, 510, 315);
        Line winR_v = new Line(475, 285, 475, 345);

        for (Line pane : new Line[]{winL_h, winL_v, winR_h, winR_v}) {
            pane.setStroke(Color.BLACK);
        }

        Rectangle path = new Rectangle(380, 430, 40, 25);
        path.setFill(Color.LIGHTGRAY);
        path.setStroke(Color.DARKGRAY);

        Rectangle path2 = new Rectangle(375, 410, 50, 22);
        path2.setFill(Color.LIGHTGRAY);
        path2.setStroke(Color.DARKGRAY);

        root.getChildren().addAll(sky, grass, ray1, ray2, ray3, ray4, ray5, ray6, ray7, ray8, sun, base, roof, chimney, winL, winR, winL_h, winL_v, winR_h, winR_v, door, path2, path);

        Scene scene = new Scene(root, W, H);
        stage.setScene(scene);
        stage.show();
    }
    
}
