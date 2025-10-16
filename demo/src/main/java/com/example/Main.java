package com.example;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;
import java.util.EmptyStackException;

public class Main extends JFrame {
    // Stack data structure
    private Stack<Object> stack;
    private Class<?> currentDataType = Integer.class;
    
    // GUI Components
    private JPanel leftPanel, rightPanel, controlPanel, stackPanel;
    private JButton pushButton, popButton, peekButton, sizeButton, clearButton;
    private JTextArea stackDisplay, resultArea;
    private JComboBox<String> dataTypeCombo;
    private JTextField inputField;
    private JLabel titleLabel, stackVisualLabel;
    
    // Colors
    private final Color GREEN_BUTTON = new Color(76, 175, 80);
    private final Color GREEN_BUTTON_HOVER = new Color(56, 142, 60);
    private final Color DARK_GREEN = new Color(27, 94, 32);
    private final Color LIGHT_GREEN = new Color(200, 230, 201);
    private final Color BACKGROUND = new Color(240, 255, 240);

    public Main() {
        stack = new Stack<>();
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Advanced Stack Visualization");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BACKGROUND);
        
        // Create main panels
        createLeftPanel();
        createRightPanel();
        
        // Add panels to frame
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        
        pack();
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void createLeftPanel() {
        leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBackground(BACKGROUND);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        leftPanel.setPreferredSize(new Dimension(300, 0));
        
        // Title
        titleLabel = new JLabel("STACK OPERATIONS", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(DARK_GREEN);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        // Control Panel
        createControlPanel();
        
        // Stack Visualization Panel
        createStackPanel();
        
        leftPanel.add(titleLabel, BorderLayout.NORTH);
        leftPanel.add(controlPanel, BorderLayout.CENTER);
        leftPanel.add(stackPanel, BorderLayout.SOUTH);
    }

    private void createControlPanel() {
        controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setBackground(BACKGROUND);
        controlPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(DARK_GREEN, 2), 
            "Controls", 
            TitledBorder.CENTER, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            DARK_GREEN
        ));
        
        // Data type selection
        JPanel dataTypePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dataTypePanel.setBackground(BACKGROUND);
        dataTypePanel.add(new JLabel("Data Type:"));
        
        String[] dataTypes = {"Integer", "Double", "String", "Character"};
        dataTypeCombo = new JComboBox<>(dataTypes);
        dataTypeCombo.addActionListener(e -> updateDataType());
        dataTypePanel.add(dataTypeCombo);
        
        // Input field
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.setBackground(BACKGROUND);
        inputPanel.add(new JLabel("Input:"));
        inputField = new JTextField(15);
        inputPanel.add(inputField);
        
        // Create buttons
        pushButton = createStyledButton("PUSH Element", GREEN_BUTTON);
        popButton = createStyledButton("POP Element", GREEN_BUTTON);
        peekButton = createStyledButton("PEEK Top", GREEN_BUTTON);
        sizeButton = createStyledButton("Check SIZE", GREEN_BUTTON);
        clearButton = createStyledButton("CLEAR Stack", new Color(244, 67, 54));
        
        // Add action listeners
        pushButton.addActionListener(e -> pushElement());
        popButton.addActionListener(e -> popElement());
        peekButton.addActionListener(e -> peekElement());
        sizeButton.addActionListener(e -> checkSize());
        clearButton.addActionListener(e -> clearStack());
        
        // Add Enter key listener for push operation
        inputField.addActionListener(e -> pushElement());
        
        // Add components to control panel
        controlPanel.add(dataTypePanel);
        controlPanel.add(inputPanel);
        controlPanel.add(Box.createVerticalStrut(10));
        controlPanel.add(pushButton);
        controlPanel.add(Box.createVerticalStrut(5));
        controlPanel.add(popButton);
        controlPanel.add(Box.createVerticalStrut(5));
        controlPanel.add(peekButton);
        controlPanel.add(Box.createVerticalStrut(5));
        controlPanel.add(sizeButton);
        controlPanel.add(Box.createVerticalStrut(5));
        controlPanel.add(clearButton);
    }

    private void createStackPanel() {
        stackPanel = new JPanel(new BorderLayout());
        stackPanel.setBackground(BACKGROUND);
        stackPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(DARK_GREEN, 2), 
            "Stack Visualization", 
            TitledBorder.CENTER, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            DARK_GREEN
        ));
        
        stackVisualLabel = new JLabel("<html><div style='text-align: center; color: #1B5E20;'>STACK EMPTY</div></html>", JLabel.CENTER);
        stackVisualLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        stackVisualLabel.setPreferredSize(new Dimension(280, 150));
        
        stackPanel.add(stackVisualLabel, BorderLayout.CENTER);
    }

    private void createRightPanel() {
        rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBackground(BACKGROUND);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Stack display (array representation)
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBackground(BACKGROUND);
        displayPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(DARK_GREEN, 2), 
            "Stack Contents (Array View)", 
            TitledBorder.CENTER, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            DARK_GREEN
        ));
        
        stackDisplay = new JTextArea(15, 25);
        stackDisplay.setEditable(false);
        stackDisplay.setFont(new Font("Courier New", Font.PLAIN, 14));
        stackDisplay.setBackground(LIGHT_GREEN);
        stackDisplay.setBorder(BorderFactory.createLineBorder(DARK_GREEN, 1));
        
        JScrollPane displayScroll = new JScrollPane(stackDisplay);
        displayPanel.add(displayScroll, BorderLayout.CENTER);
        
        // Results area
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBackground(BACKGROUND);
        resultPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(DARK_GREEN, 2), 
            "Operation Results", 
            TitledBorder.CENTER, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            DARK_GREEN
        ));
        
        resultArea = new JTextArea(8, 25);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 12));
        resultArea.setBackground(Color.WHITE);
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        
        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultPanel.add(resultScroll, BorderLayout.CENTER);
        
        rightPanel.add(displayPanel, BorderLayout.CENTER);
        rightPanel.add(resultPanel, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(baseColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(GREEN_BUTTON_HOVER);
                } else {
                    g2.setColor(baseColor);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 35));
        button.setMaximumSize(new Dimension(200, 35));
        
        return button;
    }

    private void updateDataType() {
        String selected = (String) dataTypeCombo.getSelectedItem();
        switch (selected) {
            case "Integer":
                currentDataType = Integer.class;
                break;
            case "Double":
                currentDataType = Double.class;
                break;
            case "String":
                currentDataType = String.class;
                break;
            case "Character":
                currentDataType = Character.class;
                break;
        }
        appendResult("Data type changed to: " + selected);
    }

    private void pushElement() {
        String input = inputField.getText().trim();
        if (input.isEmpty()) {
            showError("Please enter a value to push");
            return;
        }
        
        try {
            Object value = parseInput(input);
            stack.push(value);
            appendResult("Pushed: " + value);
            updateDisplay();
            inputField.setText("");
            inputField.requestFocus();
        } catch (NumberFormatException e) {
            showError("Invalid input for selected data type: " + input);
        } catch (Exception e) {
            showError("Error: " + e.getMessage());
        }
    }

    private void popElement() {
        try {
            Object value = stack.pop();
            appendResult("Popped: " + value);
            updateDisplay();
        } catch (EmptyStackException e) {
            showError("Stack is empty! Cannot pop.");
        }
    }

    private void peekElement() {
        try {
            Object value = stack.peek();
            appendResult("Top element: " + value);
        } catch (EmptyStackException e) {
            showError("Stack is empty! Cannot peek.");
        }
    }

    private void checkSize() {
        appendResult("Stack size: " + stack.size() + " elements");
    }

    private void clearStack() {
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to clear the stack?", 
            "Confirm Clear", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            stack.clear();
            appendResult("Stack cleared");
            updateDisplay();
        }
    }

    private Object parseInput(String input) throws NumberFormatException {
        if (currentDataType == Integer.class) {
            return Integer.parseInt(input);
        } else if (currentDataType == Double.class) {
            return Double.parseDouble(input);
        } else if (currentDataType == Character.class) {
            if (input.length() != 1) {
                throw new NumberFormatException("Enter exactly one character");
            }
            return input.charAt(0);
        } else {
            return input;
        }
    }

    private void updateDisplay() {
        // Update stack display (array view)
        StringBuilder sb = new StringBuilder();
        sb.append("Stack Contents:\n");
        sb.append("┌─────────────┐\n");
        
        if (stack.isEmpty()) {
            sb.append("│   EMPTY     │\n");
        } else {
            Object[] array = stack.toArray();
            for (int i = array.length - 1; i >= 0; i--) {
                sb.append(String.format("│ %-11s │\n", array[i].toString()));
                if (i > 0) {
                    sb.append("├─────────────┤\n");
                }
            }
        }
        
        sb.append("└─────────────┘\n");
        sb.append("Top → " + (stack.isEmpty() ? "null" : stack.peek()));
        sb.append("\n\nElements: " + stack.size());
        
        stackDisplay.setText(sb.toString());
        
        // Update visual representation
        updateVisualStack();
    }

    private void updateVisualStack() {
        StringBuilder visual = new StringBuilder("<html><div style='text-align: center; color: #1B5E20;'>");
        visual.append("<b>STACK VISUALIZATION</b><br><br>");
        
        if (stack.isEmpty()) {
            visual.append("┌─────────────┐<br>");
            visual.append("│   EMPTY     │<br>");
            visual.append("└─────────────┘<br>");
            visual.append("Size: 0 elements");
        } else {
            visual.append("┌─────────────┐<br>");
            visual.append("│     TOP     │<br>");
            visual.append("├─────────────┤<br>");
            
            Object[] array = stack.toArray();
            for (int i = array.length - 1; i >= 0; i--) {
                visual.append(String.format("│ %-11s │<br>", array[i].toString()));
                if (i > 0) {
                    visual.append("├─────────────┤<br>");
                }
            }
            visual.append("└─────────────┘<br>");
            visual.append("Size: " + stack.size() + " elements");
        }
        
        visual.append("</div></html>");
        stackVisualLabel.setText(visual.toString());
    }

    private void appendResult(String message) {
        resultArea.append("• " + message + "\n");
        resultArea.setCaretPosition(resultArea.getDocument().getLength());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for native appearance
                UIManager.setLookAndFeel(UIManager.getLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            Main stackApp = new Main();
            stackApp.setVisible(true);
        });
    }
}