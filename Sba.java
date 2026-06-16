import java.awt.*;
import java.awt.event.*;
import java.util.Scanner;

public class ATMInterface{

     int balance;
     Label balanceLabel;
     TextField amountField;
     TextArea messageArea;

    public ATMInterface(int initialBalance) {
        this.balance = initialBalance;
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        Frame frame = new Frame("ATM Interface");
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());
        
        // Top Panel
        Panel topPanel = new Panel();
        topPanel.setBackground(new Color(60, 63, 65));
        topPanel.setLayout(new FlowLayout());
        Label titleLabel = new Label("ATM Interface");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);
        frame.add(topPanel, BorderLayout.NORTH);
        
        // Center Panel
        Panel centerPanel = new Panel();
        centerPanel.setLayout(new GridLayout(3, 1));
        
        balanceLabel = new Label("Balance: $" + balance);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setAlignment(Label.CENTER);
        centerPanel.add(balanceLabel);
        
        Panel inputPanel = new Panel();
        inputPanel.setLayout(new FlowLayout());
        Label amountLabel = new Label("Enter Amount:");
        amountField = new TextField(20);
        inputPanel.add(amountLabel);
        inputPanel.add(amountField);
        centerPanel.add(inputPanel);
        
        messageArea = new TextArea();
        messageArea.setEditable(false);
        centerPanel.add(messageArea);
        
        frame.add(centerPanel, BorderLayout.CENTER);
        
        // Bottom Panel
        Panel bottomPanel = new Panel();
        bottomPanel.setLayout(new GridLayout(1, 4));
        
        Button withdrawButton = createButton("Withdraw");
        withdrawButton.setBackground(new Color(220, 20, 60));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleWithdraw();
            }
        });
        bottomPanel.add(withdrawButton);
        
        Button depositButton = createButton("Deposit");
        depositButton.setBackground(new Color(34, 139, 34));
        depositButton.setForeground(Color.WHITE);
        depositButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleDeposit();
            }
        });
        bottomPanel.add(depositButton);
        
        Button checkBalanceButton = createButton("Check Balance");
        checkBalanceButton.setBackground(new Color(70, 130, 180));
        checkBalanceButton.setForeground(Color.WHITE);
        checkBalanceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleCheckBalance();
            }
        });
        bottomPanel.add(checkBalanceButton);
        
        Button exitButton = createButton("Exit");
        exitButton.setBackground(new Color(105, 105, 105));
        exitButton.setForeground(Color.WHITE);
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        bottomPanel.add(exitButton);
        
        frame.add(bottomPanel, BorderLayout.SOUTH);
        
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
        
        frame.setVisible(true);
    }

    private Button createButton(String text) {
        Button button = new Button(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        return button;
    }

    private void handleWithdraw() {
        try {
            int amount = Integer.parseInt(amountField.getText());
            if (amount <= 0) {
                messageArea.setText("Enter an amount greater than zero.");
            } else if (balance >= amount) {
                balance -= amount;
                updateBalance();
                messageArea.setText("Please collect your money.");
            } else {
                messageArea.setText("Insufficient Balance.");
            }
        } catch (NumberFormatException ex) {
            messageArea.setText("Invalid amount.");
        }
    }

    private void handleDeposit() {
        try {
            int amount = Integer.parseInt(amountField.getText());
            if (amount <= 0) {
                messageArea.setText("Enter an amount greater than zero.");
            } else {
                balance += amount;
                updateBalance();
                messageArea.setText("Your money has been successfully deposited.");
            }
        } catch (NumberFormatException ex) {
            messageArea.setText("Invalid amount.");
        }
    }

    private void handleCheckBalance() {
        messageArea.setText("Current Balance: $" + balance);
    }

    private void updateBalance() {
        balanceLabel.setText("Balance: $" + balance);
    }

    public static void main(String[] args) {
        int initialBalance;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Initial amount to be displayed in the account:");
        initialBalance=sc.nextInt();
        new ATMInterface(initialBalance);
        sc.close();
    }
}
