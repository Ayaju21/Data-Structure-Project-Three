package application;	
import javafx.application.Application;

import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.File;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.Cursor;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;

public class Main extends Application {

	private List<Section> sections;

	private int currentSectionNum = 1;
	private int totalSectionsCount = 1;

	private Text sectionNoText;
	private Text sectionsCountText;

	private TextArea textArea;

	private Button prevSectionButton;
	private Button nextSectionButton;

	@Override
	public void start(Stage primaryStage) throws Exception {
		AnchorPane root = new AnchorPane();

		VBox vBox1 = new VBox();
		vBox1.setLayoutX(178.0);
		vBox1.setLayoutY(50.0);

		Text filePathText = new Text("file path");
		Font filePathFont = new Font("System Italic" , 20);
		filePathText.setFont(filePathFont);

		HBox hBox = new HBox();
		hBox.setAlignment(Pos.CENTER);
		hBox.setSpacing(30.0);

		TextField textField = new TextField();
		textField.setEditable(false);
		textField.setPrefHeight(37.0);
		textField.setPrefWidth(500.0);
		Font textFieldFont = new Font(16);
		textField.setFont(textFieldFont);

		Button chooseFileButton = new Button("choose file");
		chooseFileButton.setDefaultButton(true);
		chooseFileButton.setMnemonicParsing(false);
		Font chooseFileButtonFont = new Font("System Bold" , 18);
		chooseFileButton.setFont(chooseFileButtonFont);
		chooseFileButton.setCursor(Cursor.HAND);

		hBox.getChildren().addAll(textField , chooseFileButton);

		Label invalidDataLabel = new Label("invalid data or format in this file");
		invalidDataLabel.setAlignment(Pos.CENTER);
		invalidDataLabel.setPrefHeight(21.0);
		invalidDataLabel.setPrefWidth(500.0);
		invalidDataLabel.setTextFill(Color.web("#d30000"));
		invalidDataLabel.setVisible(false);

		vBox1.getChildren().addAll(filePathText , hBox , invalidDataLabel);

		VBox vBox2 = new VBox();
		vBox2.setLayoutX(75.0);
		vBox2.setLayoutY(164.0);
		vBox2.setSpacing(10.0);

		Text equationsSectionText = new Text("Equations Section");
		Font equationsSectionFont = new Font("System Bold Italic" , 25);
		equationsSectionText.setFont(equationsSectionFont);

		textArea = new TextArea();
		Font textAreaFont = new Font("System" , 20);
		textArea.setFont(textAreaFont);
		textArea.setEditable(false);
		textArea.setPrefHeight(420.0);
		textArea.setPrefWidth(850.0);

		HBox hBox2 = new HBox();
		hBox2.setAlignment(Pos.CENTER);
		hBox2.setSpacing(100.0);

		prevSectionButton = new Button("< prev section");
		Font prevSectionButtonFont = new Font("System Bold" , 18);
		prevSectionButton.setFont(prevSectionButtonFont);
		prevSectionButton.setCursor(Cursor.HAND);

		HBox sectionNumBox = new HBox();
		sectionNumBox.setAlignment(Pos.BOTTOM_CENTER);

		sectionNoText = new Text("1");
		sectionNoText.setFont(Font.font("System" , FontWeight.BOLD , 35));
		sectionsCountText = new Text(" /1");
		sectionsCountText.setFont(Font.font("System" , FontWeight.BOLD , 25));

		sectionNumBox.getChildren().addAll(sectionNoText , sectionsCountText);

		nextSectionButton = new Button("next section >");
		Font nextSectionButtonFont = new Font("System Bold" , 18);
		nextSectionButton.setFont(nextSectionButtonFont);
		nextSectionButton.setCursor(Cursor.HAND);

		hBox2.getChildren().addAll(prevSectionButton , sectionNumBox , nextSectionButton);

		vBox2.getChildren().addAll(equationsSectionText , textArea , hBox2);

		root.getChildren().addAll(vBox1 , vBox2);
		root.setStyle("-fx-background-color: AQUA");


		chooseFileButton.setOnAction(e -> {
			String filePath = chooseFile(primaryStage);
			textField.setText(filePath);

			List<String> lines = loadData(filePath);

			boolean isValid = isValidData(lines);
			invalidDataLabel.setVisible(!isValid);

			textArea.setText("");
			if ( isValid ) {
				sections = loadSections(lines);
				currentSectionNum = 1;
				totalSectionsCount = sections.size();
				if ( totalSectionsCount > 0 ) {
					refreshSection();
				} else {
					noSectionFound();
				}
			}

		});
		nextSectionButton.setOnAction(e -> {
			gotoNextSection();
		});
		prevSectionButton.setOnAction(e -> {
			gotoPrevSection();
		});


		primaryStage.setTitle("Equations Project");
		primaryStage.setScene(new Scene(root , 1000 , 700));
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

	private void noSectionFound() {
		refreshSectionNumbering();
		textArea.setText("No equations sections have been found");
		refreshSectionButtons();
	}

	private void refreshSection() {
		refreshSectionNumbering();
		refreshSectionData();
		refreshSectionButtons();
	}

	private void refreshSectionNumbering() {
		sectionNoText.setText(currentSectionNum + "");
		sectionsCountText.setText(" /" + totalSectionsCount);
	}

	private void refreshSectionData() {
		textArea.setText(sections.get(currentSectionNum - 1).toString());
	}

	private void refreshSectionButtons() {
		System.out.println(currentSectionNum);
		System.out.println(totalSectionsCount);

		if ( currentSectionNum <= 1 ) {
			prevSectionButton.setDisable(true);
		} else {
			prevSectionButton.setDisable(false);
		}
		if ( currentSectionNum >= totalSectionsCount ) {
			nextSectionButton.setDisable(true);
		} else {
			nextSectionButton.setDisable(false);
		}

	}

	private String chooseFile(Stage primaryStage) {
		File f = new FileChooser().showOpenDialog(primaryStage);
		return f.getAbsolutePath();
	}

	private List<String> loadData(String filePath) {
		return FileOperations.readFile(filePath);
	}

	private List<Section> loadSections(List<String> data) {
		return FileOperations.getSections(data);
	}

	private boolean isValidData(List<String> data) {
		return FileOperations.isValidFileData(data);
	}


	private void gotoNextSection() {
		if ( currentSectionNum < totalSectionsCount ) {
			currentSectionNum++;
			refreshSection();
		}
	}

	private void gotoPrevSection() {
		if ( currentSectionNum > 1 ) {
			currentSectionNum--;
			refreshSection();
		}
	}

}