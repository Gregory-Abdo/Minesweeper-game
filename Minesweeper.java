import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class Minesweeper  {

    private class Tile extends JButton {
        int r;
        int c;

        public Tile(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    int tileSize = 70;
    int numRows = 12;
    int numCols = 12;
    int count = 0;
    int boardWidth = numCols * tileSize;
    int boardHeight = numRows * tileSize;
    boolean gameOver = false;
    int tilesClicked = 0;
    int mineCount = 20;
    Color red = new Color(236, 75, 95);
    Color green = new Color(84,171,99);
    Color blue = new Color(100,149,237);
    Color purple = new Color(161,72,239);

    Tile[][] board = new Tile[numRows][numCols];
    ArrayList<Tile> mineList;

    Random random = new Random();
    JFrame frame = new JFrame("Minesweeper");
    JLabel textLabel = new JLabel();
    JPanel textPanel = new JPanel();
    JPanel boardPanel = new JPanel();
    JButton restartButton = new JButton("↩");

    Minesweeper(){



         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setSize(boardWidth, boardHeight);
         frame.setResizable(false);
         frame.setLocationRelativeTo(null);
         frame.setLayout(new BorderLayout());

         textLabel.setFont(new Font("Arial", Font.BOLD, 25));
         textLabel.setHorizontalAlignment(JLabel.CENTER);
         textLabel.setText("Minesweeper: " + mineCount);
         textLabel.setOpaque(true);
         textPanel.setLayout(new BorderLayout());
         textPanel.add(textLabel);
         frame.add(textPanel, BorderLayout.NORTH);
         restartButton.setVisible(true);
         restartButton.setOpaque(true);
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(boardWidth, 80));
        topPanel.setBackground(Color.WHITE);

        textLabel.setFont(new Font("Arial", Font.BOLD, 25));
        textLabel.setHorizontalAlignment(JLabel.CENTER);
        textLabel.setText("Minesweeper: " + mineCount);

        restartButton.setFont(new Font("Arial Unicode MS", Font.PLAIN, 20));
        restartButton.setFocusable(false);
        restartButton.setPreferredSize(new Dimension(80, 80));

        topPanel.add(textLabel, BorderLayout.CENTER);
        topPanel.add(restartButton, BorderLayout.EAST);

        frame.add(topPanel, BorderLayout.NORTH);

         boardPanel.setLayout(new GridLayout(numRows, numCols));

          frame.add(boardPanel);

        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                new Minesweeper();
            }
        });

          for (int r = 0; r < numRows; r++) {
              for (int c = 0; c < numCols; c++) {
                  count++;
                  Tile tile = new Tile(r, c);
                  board[r][c] = tile;

                  tile.setFocusable(true);
                  tile.setOpaque(true);         // Add this
                  tile.setContentAreaFilled(true); // Add this
                  tile.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
                  tile.setMargin(new Insets(0,0,0,0));
                  tile.setFont(new Font("Arial Unicode MS",Font.PLAIN, 25 ));
                  tile.addMouseListener(new MouseAdapter(){
                      @Override
                      public void mousePressed(MouseEvent e) {
                          if(gameOver){
                              return;
                          }
                          Tile tile = (Tile) e.getSource();

                          if (e.getButton() == MouseEvent.BUTTON1){
                              if (tile.getText().equals("")) {
                                  if (mineList.contains(tile)) {
                                      revealMines();
                                      gameOver = true;
                                      textLabel.setText("GameOver");
                                  }
                                  else{
                                      checkMine(tile.r,tile.c);
                                  }

                              }
                          }
                          else if (e.getButton() == MouseEvent.BUTTON3){
                              if (tile.getText().equals("") && tile.isEnabled()){
                                  tile.setText("⛳");
                              }
                              else if (tile.getText().equals("⛳")){
                                  tile.setText("");
                              }
                          }
                      }
                  });
                  boardPanel.add(tile);

              }

          }
        frame.setVisible(true);
        setMines();
     }
     void setMines(){
        mineList = new ArrayList<Tile>();
        int mineLeft = mineCount;
        while (mineLeft > 0) {
            int r = random.nextInt(numRows);
            int c = random.nextInt(numCols);

            Tile tile = board[r][c];
            if (!mineList.contains(tile)){
                mineList.add(tile);
                mineLeft--;
            }

        }
          }
     void revealMines(){

         for (int r = 0; r < mineList.size(); r++) {
             Tile tile = mineList.get(r);
             tile.setText("💣");

             }
         }
         void checkMine(int r, int c){
        if(r < 0 || r >= numRows || c < 0 || c >= numCols){
            return;
        }
         Tile tile = board[r][c];
        if (!tile.getText().equals("")){
            return;
        }
         tile.setBackground(Color.LIGHT_GRAY);
         tile.setOpaque(true);
         tile.setFocusable(false);
         tilesClicked++;
         int minesFound = 0;

         minesFound += countMine(r-1,c-1);
         minesFound += countMine(r-1,c);
         minesFound += countMine(r-1,c+1);

         minesFound += countMine(r,c-1);
         minesFound += countMine(r,c+1);

         minesFound += countMine(r+1,c-1);
         minesFound += countMine(r+1,c);
         minesFound += countMine(r+1,c+1);

             if (minesFound > 0) {
                 tile.setText(Integer.toString(minesFound));

                 if (minesFound == 1) {
                     tile.setForeground(blue);
                 } else if (minesFound == 2) {
                     tile.setForeground(green);
                 } else if (minesFound == 3) {
                     tile.setForeground(red);
                 } else if (minesFound == 4) {
                     tile.setForeground(purple);
                 }
             }
         else{

             tile.setText(" ");

             checkMine(r+1,c);
             checkMine(r-1,c);
             checkMine(r+1,c+1);
             checkMine(r+1,c-1);
             checkMine(r-1,c+1);
             checkMine(r-1,c-1);
             checkMine(r,c+1);
             checkMine(r,c-1);

         }
             if (tilesClicked >= numRows * numCols - mineList.size()){
                 gameOver = true;
                 textLabel.setText("Mines Cleared!");
         }

         }
         int countMine(int r, int c){
        if (r < 0 || r >= numRows || c < 0 || c >= numCols){
            return 0;
        }
        if (mineList.contains(board[r][c])){
            return 1;
        }
        else
            return 0;
         }
     }