package controller;

import model.Board;
import view.GameUI;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameController {
    private Board board;
    private GameUI gameUI;
    private char currentPlayer; // 'X' cho người chơi, 'O' cho máy tính
    private int youScore, hoofScore, compScore;

    public GameController(GameUI gameUI) {
        this.gameUI = gameUI;
        this.board = new Board();
        this.currentPlayer = 'X';
        this.youScore = 0;
        this.hoofScore = 0;
        this.compScore = 0;
        initController();
    }

    private void initController() {
        // Gán sự kiện cho các nút trong GameUI
        gameUI.getBTN1().addActionListener(new ButtonClickListener(0, 0));
        gameUI.getBTN2().addActionListener(new ButtonClickListener(0, 1));
        gameUI.getBTN3().addActionListener(new ButtonClickListener(0, 2));
        gameUI.getBTN4().addActionListener(new ButtonClickListener(1, 0));
        gameUI.getBTN5().addActionListener(new ButtonClickListener(1, 1));
        gameUI.getBTN6().addActionListener(new ButtonClickListener(1, 2));
        gameUI.getBTN7().addActionListener(new ButtonClickListener(2, 0));
        gameUI.getBTN8().addActionListener(new ButtonClickListener(2, 1));
        gameUI.getBTN9().addActionListener(new ButtonClickListener(2, 2));

        updateScoreDisplay();
    }

    private class ButtonClickListener implements ActionListener {
        private int row, col;

        public ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (board.makeMove(row, col, currentPlayer)) {
                updateButtonText(row, col);
                char winner = board.checkWinner();
                if (winner != ' ') {
                    endGame(winner);
                } else if (board.isFull()) {
                    endGame(' ');
                } else {
                    switchPlayer();
                    if (currentPlayer == 'O') {
                        computerMove();
                    }
                }
            }
        }
    }

    private void updateButtonText(int row, int col) {
        switch (row * 3 + col + 1) {
            case 1: gameUI.getBTN1().setText(String.valueOf(currentPlayer)); break;
            case 2: gameUI.getBTN2().setText(String.valueOf(currentPlayer)); break;
            case 3: gameUI.getBTN3().setText(String.valueOf(currentPlayer)); break;
            case 4: gameUI.getBTN4().setText(String.valueOf(currentPlayer)); break;
            case 5: gameUI.getBTN5().setText(String.valueOf(currentPlayer)); break;
            case 6: gameUI.getBTN6().setText(String.valueOf(currentPlayer)); break;
            case 7: gameUI.getBTN7().setText(String.valueOf(currentPlayer)); break;
            case 8: gameUI.getBTN8().setText(String.valueOf(currentPlayer)); break;
            case 9: gameUI.getBTN9().setText(String.valueOf(currentPlayer)); break;
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    private void computerMove() {
        // Logic đơn giản cho máy tính (chọn ô ngẫu nhiên)
        int[] moves = {0, 1, 2};
        boolean moved = false;
        while (!moved) {
            int row = moves[(int) (Math.random() * 3)];
            int col = moves[(int) (Math.random() * 3)];
            if (board.makeMove(row, col, currentPlayer)) {
                updateButtonText(row, col);
                char winner = board.checkWinner();
                if (winner != ' ') {
                    endGame(winner);
                } else if (board.isFull()) {
                    endGame(' ');
                } else {
                    switchPlayer();
                }
                moved = true;
            }
        }
    }

    private void endGame(char winner) {
        if (winner == 'X') {
            youScore++;
        } else if (winner == 'O') {
            compScore++;
        }
        updateScoreDisplay();
        resetGame();
    }

    private void updateScoreDisplay() {
        gameUI.getNumYou().setText(String.valueOf(youScore));
        gameUI.getNumHoof().setText(String.valueOf(hoofScore));
        gameUI.getNumComp().setText(String.valueOf(compScore));
    }

    private void resetGame() {
        board.reset();
        gameUI.getBTN1().setText("");
        gameUI.getBTN2().setText("");
        gameUI.getBTN3().setText("");
        gameUI.getBTN4().setText("");
        gameUI.getBTN5().setText("");
        gameUI.getBTN6().setText("");
        gameUI.getBTN7().setText("");
        gameUI.getBTN8().setText("");
        gameUI.getBTN9().setText("");
        currentPlayer = 'X';
    }
}