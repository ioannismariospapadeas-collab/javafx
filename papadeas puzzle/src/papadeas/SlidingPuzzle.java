


package papadeas;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Random;





public class SlidingPuzzle extends Application {

   
    private int SIZE = 3;


    private int[][] board = new int[SIZE][SIZE];

    private Button[][] buttons = new Button[SIZE][SIZE];

    private int moves = 0;

    private int emptyRow;
    private int emptyCol;


    private boolean gameWon = false;

    private Label movesLabel;

    private Random random = new Random();













    @Override
    public void start(Stage stage) {


        initializeBoard();


        GridPane grid = createGrid();


        Label title = new Label("Puzzle");

        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");



        movesLabel = new Label("Moves: 0");
        movesLabel.setStyle("-fx-font-size: 18px;");


        Button shuffleButton = new Button("New Game");
        shuffleButton.setStyle("-fx-font-size: 14px;");
        shuffleButton.setOnAction(event -> shuffleBoard());

  


        VBox Box = new VBox(10);
        Box.setAlignment(Pos.CENTER);
        Box.getChildren().addAll(title, movesLabel, shuffleButton);



        BorderPane root = new BorderPane();
        root.setTop(Box);
        root.setCenter(grid);
        root.setStyle("-fx-background-color: #a8a2a2;");

  
        Scene scene = new Scene(root, 350, 420);


        stage.setTitle("Puzzle App");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();



        shuffleBoard();


    }












    

    private void initializeBoard() {

        int n = 1;

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {


                board[row][col] = n;
                n++;


            }
        }

        board[SIZE-1][SIZE-1] = 0;

        emptyRow = SIZE - 1;
        emptyCol = SIZE - 1;
    }

















    private GridPane createGrid() {

        GridPane grid = new GridPane();

        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(5);

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                Button button = new Button();

                button.setPrefSize(90, 90);
                button.setMinSize(90, 90);
                button.setMaxSize(90, 90);

                button.setStyle(
                    "-fx-font-size: 26px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-background-color: #4a90e2;" +
                    "-fx-text-fill: white;"
                );

                buttons[row][col] = button;

                final int r = row;
                final int c = col;

                button.setOnAction(event -> handleTileClick(r, c));

                grid.add(button, col, row);
            }
        }

        updateButtons();

        return grid;
    }
















    private void updateButtons() {

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {



                if (board[row][col] == 0) {

                    buttons[row][col].setText("");
                    buttons[row][col].setStyle(
                        "-fx-background-color: #333333;"
                    );

                    buttons[row][col].setDisable(true);

                } else {

                    buttons[row][col].setText(String.valueOf(board[row][col]));

                    buttons[row][col].setStyle(
                        "-fx-font-size: 26px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-color: #4a90e2;" +
                        "-fx-text-fill: white;"
                    );


                    
                    if (gameWon) buttons[row][col].setDisable(true);
                    else buttons[row][col].setDisable(false);



                }

            }
        }
    }



    








    private void handleTileClick(int row, int col) {

        if (gameWon) {
            return;
        }


        int rowDifference = Math.abs(row - emptyRow);
        int colDifference = Math.abs(col - emptyCol);




        if (rowDifference + colDifference == 1) {


            board[emptyRow][emptyCol] = board[row][col];
            board[row][col] = 0;


            emptyRow = row;
            emptyCol = col;

            moves++;
            movesLabel.setText("Moves: " + moves);

            updateButtons();
            checkWin();

        }
    }









    private void checkWin() {


        if (board[SIZE-1][SIZE-1] != 0) return;

        int expectedValue = 1;
        int row, col;


        for (row = 0; row < SIZE; row++) {

            for (col = 0; col < SIZE; col++) {


                    if (board[row][col] != expectedValue) return;

                    if (row == SIZE-1 && col == SIZE-2) expectedValue = 0;
                    else expectedValue++;


            }

        }


        gameWon = true;

        updateButtons();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);


        alert.setTitle("Congratulations!");
        alert.setHeaderText("You won!");
        alert.setContentText(
            "Congratulations! Puzzle was solved in "
            + moves + " moves!"
        );

        alert.showAndWait();

    }









    private void shuffleBoard() {


        initializeBoard();

        moves = 0;
        movesLabel.setText("Moves: 0");

        gameWon = false;


        int shuffleMoves = 200;



        for (int i = 0; i < shuffleMoves; i++) {



            for (int j = random.nextInt(4) + 1; true; j=1) {

                if (j == 1) {
                    
                    if (emptyRow > 0) {
                        board[emptyRow][emptyCol] = board[emptyRow-1][emptyCol];
                        board[emptyRow-1][emptyCol] = 0;
                        emptyRow--;
                        break;
                    }
                    j++;
                } 
                
                if (j == 2) {
                    
                    if (emptyRow < SIZE-1) {
                        board[emptyRow][emptyCol] = board[emptyRow+1][emptyCol];
                        board[emptyRow+1][emptyCol] = 0;
                        emptyRow++;
                        break;
                    }
                    j++;
                } 
                
                if (j == 3) {
                    
                    if (emptyCol > 0) {
                        board[emptyRow][emptyCol] = board[emptyRow][emptyCol-1];
                        board[emptyRow][emptyCol-1] = 0;
                        emptyCol--;
                        break;
                    }
                    j++;
                } 
                
                if (j == 4) {
                    
                    if (emptyCol < SIZE-1) {
                        board[emptyRow][emptyCol] = board[emptyRow][emptyCol+1];
                        board[emptyRow][emptyCol+1] = 0;
                        emptyCol++;
                        break;
                    }
                }

            }

        }

        updateButtons();
    }












    public static void main(String[] args) {
        launch(args);
    }




}





