package com.smartdormitory;

import com.smartdormitory.ui.SwingUI;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SwingUI app = new SwingUI();
            app.start();
        });
    }
}