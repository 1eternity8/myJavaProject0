package com.javaPro.myProject.modules.gui;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class jisuanqi extends JFrame {

    private JTextField display; // 显示输入和结果的文本框
    private StringBuilder expression = new StringBuilder(); // 存储当前表达式

    public jisuanqi() {
        setTitle("java的计算器");
//        202303130144
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null); // 居中显示

        // 设置主面板布局为 BorderLayout
        setLayout(new BorderLayout());

        // 上部：显示区域
        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        add(display, BorderLayout.NORTH);

        // 中部：按钮区域，使用 GridLayout 布局
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10)); // 5行4列，间距10
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 按钮文字数组（按从上到下、从左到右顺序）
        String[] buttons = {
                "C", "/", "*", "<-", // 第一行
                "7", "8", "9", "-", // 第二行
                "4", "5", "6", "+", // 第三行
                "1", "2", "3", "=", // 第四行
                "0", ".", "", ""   // 第五行（最后一个空格占位）
        };

        // 创建并添加按钮
        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setFont(new Font("Arial", Font.PLAIN, 18));
            btn.setFocusPainted(false);
            btn.setPreferredSize(new Dimension(60, 60));

            int index = i; // 避免匿名内部类变量捕获问题
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleButtonPress(buttons[index]);
                }
            });

            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);

        // 窗口不可调整大小
        setResizable(false);
    }

    // 处理按钮点击事件
    private void handleButtonPress(String text) {
        switch (text) {
            case "C":
                expression.setLength(0);
                display.setText("0");
                break;
            case "<-":
                if (expression.length() > 0) {
                    expression.deleteCharAt(expression.length() - 1);
                    display.setText(expression.toString().isEmpty() ? "0" : expression.toString());
                }
                break;
            case "=":
                try {
                    double result = evaluateExpression(expression.toString());
                    display.setText(String.valueOf(result));
                    expression.setLength(0);
                    expression.append(result);
                } catch (Exception ex) {
                    display.setText("错误");
                    expression.setLength(0);
                }
                break;
            default:
                if (expression.toString().equals("0") && !text.equals(".")) {
                    expression.setLength(0);
                }
                expression.append(text);
                display.setText(expression.toString());
                break;
        }
    }

    // 简单表达式计算（支持 +, -, *, /）
    private double evaluateExpression(String expr) {
        // 这里仅做简单处理，实际项目建议使用更强大的解析器
        // 示例：只支持基本四则运算，不支持括号等复杂情况
        return calculate(expr);
    }

    // 简化版计算逻辑（仅用于演示）
    private double calculate(String expr) {
        // 用正则替换空格，简化处理
        expr = expr.replaceAll("\\s+", "");
        try {
            // 使用 eval 的替代方式（这里用简单的递归下降或栈模拟）
            // 为简化，我们直接使用 JavaScript 引擎（Java 11+ 支持）
            ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
            return ((Number) engine.eval(expr)).doubleValue();
        } catch (Exception e) {
            throw new RuntimeException("表达式错误: " + expr);
        }
    }

    // 启动程序
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new jisuanqi().setVisible(true);
        });
    }
}
