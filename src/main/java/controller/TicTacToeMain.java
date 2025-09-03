package controller;

import view.GameUI;
import javax.swing.JFrame;

public class TicTacToeMain {
    public static void main(String[] args) {
        // Tạo và thiết lập JFrame
        JFrame frame = new JFrame("Tic-Tac-Toe");
        GameUI gameUI = new GameUI();
        frame.add(gameUI);

        // Khởi tạo GameController để xử lý logic
        new GameController(gameUI);

        // Cài đặt thuộc tính cho JFrame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600); // Kích thước cửa sổ
        frame.setLocationRelativeTo(null); // Căn giữa màn hình
        frame.setVisible(true);
    }
}