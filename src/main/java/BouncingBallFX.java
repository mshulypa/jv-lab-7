import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.util.Random;

public class BouncingBallFX extends Application {

    private double dx;
    private double dy;

    private static final double BASE_RADIUS = 30;

    private double scaleX = 1.0;
    private double scaleY = 1.0;

    private boolean hitX = false;
    private boolean hitY = false;

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();
        root.setPrefSize(800, 600);

        Circle ball = new Circle(BASE_RADIUS);
        ball.setFill(Color.DODGERBLUE);
        ball.setCenterX(400);
        ball.setCenterY(300);

        Button start = new Button("Start");
        start.setLayoutX(10);
        start.setLayoutY(10);

        root.getChildren().addAll(ball, start);

        Random r = new Random();

        start.setOnAction(e -> {

            double speed = 5;
            dx = r.nextBoolean() ? speed : -speed;
            dy = r.nextBoolean() ? speed : -speed;

            start.setDisable(true);

            AnimationTimer timer = new AnimationTimer() {
                @Override
                public void handle(long now) {

                    ball.setCenterX(ball.getCenterX() + dx);
                    ball.setCenterY(ball.getCenterY() + dy);

                    double x = ball.getCenterX();
                    double y = ball.getCenterY();

                    double w = root.getWidth();
                    double h = root.getHeight();

                    // --- зіткнення ---
                    if (x - BASE_RADIUS <= 0 || x + BASE_RADIUS >= w) {
                        dx = -dx;
                        hitX = true;
                    }

                    if (y - BASE_RADIUS <= 0 || y + BASE_RADIUS >= h) {
                        dy = -dy;
                        hitY = true;
                    }

                    // --- деформація при ударі ---
                    if (hitX) {
                        scaleX = 0.6;
                        scaleY = 1.4;
                        hitX = false;
                    }

                    if (hitY) {
                        scaleX = 1.4;
                        scaleY = 0.6;
                        hitY = false;
                    }

                    // --- плавне повернення до 1.0 ---
                    scaleX += (1.0 - scaleX) * 0.15;
                    scaleY += (1.0 - scaleY) * 0.15;

                    ball.setScaleX(scaleX);
                    ball.setScaleY(scaleY);
                }
            };

            timer.start();
        });

        stage.setScene(new Scene(root));
        stage.setTitle("Bouncing Ball FX");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}