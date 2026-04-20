package application;
	

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;


public class Main extends Application {
	Button btn;
	private double lastx,lasty;
	@Override
	public void start(Stage primaryStage) {
		try {
			Canvas canvas = new Canvas(800, 800);
			
			
			GraphicsContext gc = canvas.getGraphicsContext2D();
			ColorPicker CP = new ColorPicker(Color.GREEN);
			canvas.setOnMousePressed(e->{
			 lastx=e.getX();lasty=e.getY();
			 gc.setFill(CP.getValue());
			 gc.fillOval(lastx-5, lasty-5, 10, 10);
			});
			canvas.setOnMouseDragged(e->{
				double x = e.getX();
				 double y=e.getY();
				System.out.println("Mouse clicked at: "+ e.getX()+","+e.getY());
				gc.setStroke(CP.getValue());
				gc.strokeLine(lastx, lasty, x, y);
				lastx=x;
				lasty=y;
			});
			primaryStage.setTitle("Title of Window");
			btn = new Button("Clear");
			btn.setOnAction(e->{
				gc.setLineWidth(3.0);
				gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
			});
			
			VBox root = new VBox();
			root.getChildren().add(canvas);
			root.getChildren().add(btn);
			root.getChildren().add(CP);
			
			Scene scene = new Scene(root,800,800);
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
