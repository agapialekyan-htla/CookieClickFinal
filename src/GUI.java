import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/*
TODO
Images
More upgrades
 */






public class GUI implements ActionListener {
    Game game;
    ActionListener guiUpdate;
    Timer updateTimer;
    JFrame frame;
    JPanel buttonPanel;
    JPanel textPanel;
    JPanel fillerPanel;
    JLabel label;
    JLabel upgrade1Cost;
    JLabel upgrade2Cost;
    JLabel cursorCostLabel;
    JLabel grandmaCostLabel;
    JLabel farmCostLabel;
    JLabel mineCostLabel;
    JLabel factoryCostLabel;
    JLabel bankCostLabel;
    JLabel templeCostLabel;
    JLabel wizardTowerCostLabel;
    JLabel shipmentCostLabel;
    JLabel alchemyLabCostLabel;
    JLabel portalCostLabel;
    JButton cookieButton;
    JButton upgradeButton1;
    JButton upgradeButton2;
    JButton superUpgradeButton;
    JPanel topPanel;
    JButton cursorButton;
    JButton grandmaButton;
    JButton farmButton;
    JButton mineButton;
    JButton factoryButton;
    JButton bankButton;
    JButton templeButton;
    JButton wizardTowerButton;
    JButton shipmentButton;
    JButton alchemyLabButton;
    JButton portalButton;




    public GUI() {
        game = new Game();
        frame = new JFrame();//our window
        buttonPanel=new JPanel();
        textPanel=new JPanel();
        fillerPanel=new JPanel();
        topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(1200,700));
        label = new JLabel("Cookies: 0", SwingConstants.CENTER);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 40));
        label.setForeground(new Color(165, 90, 45));
        topPanel.add(buttonPanel, BorderLayout.CENTER);
        topPanel.add(textPanel, BorderLayout.SOUTH);

        upgrade1Cost = new JLabel("Upgrade Cost" + game.upgrade1Cost);
        upgrade2Cost = new JLabel("Upgrade Cost" + game.upgrade2Cost);
        Font costFont = new Font("Arial", Font.BOLD, 25);
        cursorCostLabel = new JLabel("Cursor: " + game.cursorCost);
        grandmaCostLabel = new JLabel("Grandma: " + game.grandmaCost);
        farmCostLabel = new JLabel("Farm: " + game.farmCost);
        mineCostLabel = new JLabel("Mine: " + game.mineCost);
        factoryCostLabel = new JLabel("Factory: " + game.factoryCost);
        bankCostLabel = new JLabel("Bank: " + game.bankCost);
        templeCostLabel = new JLabel("Temple: " + game.templeCost);
        wizardTowerCostLabel = new JLabel("Wizard: " + game.wizardTowerCost);
        shipmentCostLabel = new JLabel("Shipment: " + game.shipmentCost);
        alchemyLabCostLabel = new JLabel("Alchemy: " + game.alchemyLabCost);
        portalCostLabel = new JLabel("Portal: " + game.portalCost);

        cursorCostLabel.setForeground(Color.BLACK);
        grandmaCostLabel.setForeground(new Color(180, 70, 90));
        farmCostLabel.setForeground(new Color(0, 120, 0));
        mineCostLabel.setForeground(Color.DARK_GRAY);

        factoryCostLabel.setForeground(new Color(0, 102, 204));
        factoryCostLabel.setForeground(new Color(0, 102, 204));

        bankCostLabel.setForeground(Color.MAGENTA);
        templeCostLabel.setForeground(Color.RED);

        wizardTowerCostLabel.setForeground(new Color(170, 100, 0));
        shipmentCostLabel.setForeground(new Color(0, 130, 130));

        alchemyLabCostLabel.setForeground(new Color(148, 0, 211));
        portalCostLabel.setForeground(new Color(128, 0, 0));

        cursorCostLabel.setFont(costFont);
        grandmaCostLabel.setFont(costFont);
        farmCostLabel.setFont(costFont);
        mineCostLabel.setFont(costFont);
        factoryCostLabel.setFont(costFont);
        bankCostLabel.setFont(costFont);
        templeCostLabel.setFont(costFont);
        wizardTowerCostLabel.setFont(costFont);
        shipmentCostLabel.setFont(costFont);
        alchemyLabCostLabel.setFont(costFont);
        portalCostLabel.setFont(costFont);

        cookieButton = new JButton("Cookies");
        upgradeButton1 = new JButton("Upgrade");
        upgradeButton2 = new JButton("Grandma");
        superUpgradeButton = new JButton("Bakery");
        cursorButton = new JButton("Cursor");
        grandmaButton = new JButton("Grandma");
        farmButton = new JButton("Farm");
        mineButton = new JButton("Mine");
        factoryButton = new JButton("Factory");
        bankButton = new JButton("Bank");
        templeButton = new JButton("Temple");
        wizardTowerButton = new JButton("Wizard");
        shipmentButton = new JButton("Shipment");
        alchemyLabButton = new JButton("Alchemy");
        portalButton = new JButton("Portal");

        Font buttonFont = new Font("Arial", Font.BOLD, 30);

        cookieButton.setFont(buttonFont);
        cursorButton.setFont(buttonFont);
        grandmaButton.setFont(buttonFont);
        farmButton.setFont(buttonFont);
        mineButton.setFont(buttonFont);
        factoryButton.setFont(buttonFont);
        bankButton.setFont(buttonFont);
        templeButton.setFont(buttonFont);
        wizardTowerButton.setFont(buttonFont);
        shipmentButton.setFont(buttonFont);
        alchemyLabButton.setFont(buttonFont);
        portalButton.setFont(buttonFont);

        cookieButton.setPreferredSize(new Dimension(120,50));
        cursorButton.setPreferredSize(new Dimension(120,50));
        grandmaButton.setPreferredSize(new Dimension(120,50));
        farmButton.setPreferredSize(new Dimension(120,50));
        mineButton.setPreferredSize(new Dimension(120,50));
        factoryButton.setPreferredSize(new Dimension(120,50));
        bankButton.setPreferredSize(new Dimension(120,50));
        templeButton.setPreferredSize(new Dimension(120,50));
        wizardTowerButton.setPreferredSize(new Dimension(120,50));
        shipmentButton.setPreferredSize(new Dimension(120,50));
        alchemyLabButton.setPreferredSize(new Dimension(120,50));
        portalButton.setPreferredSize(new Dimension(120,50));

        cookieButton.setBackground(new Color(160, 82, 45));
        cookieButton.setForeground(Color.WHITE);
        cursorButton.setBackground(Color.LIGHT_GRAY);
        grandmaButton.setBackground(new Color(180, 70, 90));
        grandmaButton.setForeground(Color.WHITE);
        farmButton.setBackground(Color.GREEN);
        mineButton.setBackground(Color.GRAY);
        mineButton.setForeground(Color.WHITE);
        factoryButton.setBackground(new Color(0, 102, 204));
        factoryButton.setForeground(Color.WHITE);
        bankButton.setBackground(Color.MAGENTA);
        bankButton.setForeground(Color.WHITE);
        templeButton.setBackground(Color.RED);
        templeButton.setForeground(Color.WHITE);
        wizardTowerButton.setBackground(Color.ORANGE);
        shipmentButton.setBackground(Color.CYAN);
        superUpgradeButton.setBackground(Color.WHITE);
        alchemyLabButton.setBackground(new Color(148, 0, 211));
        alchemyLabButton.setForeground(Color.WHITE);
        portalButton.setBackground(new Color(128, 0, 0));
        portalButton.setForeground(Color.WHITE);

        cookieButton.addActionListener(e-> {
                    game.cookieClick();
                    label.setText("Cookies:" + game.cookieCounter);
        });
        upgradeButton1.addActionListener(e-> {
                    game.upgradeButton1();
                    label.setText("Cookies:" + game.cookieCounter);
        });
        upgradeButton2.addActionListener(e-> {
                    game.upgradeButton2();
                    label.setText("Cookies:" + game.cookieCounter);
        });

        cursorButton.addActionListener(e-> {
            game.cursorUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        grandmaButton.addActionListener(e-> {
            game.grandmaUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        farmButton.addActionListener(e-> {
            game.farmUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        mineButton.addActionListener(e-> {
            game.mineUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        factoryButton.addActionListener(e-> {
            game.factoryUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        bankButton.addActionListener(e-> {
            game.bankUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        templeButton.addActionListener(e-> {
            game.templeUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        wizardTowerButton.addActionListener(e-> {
            game.wizardTowerUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        shipmentButton.addActionListener(e-> {
            game.shipmentUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        alchemyLabButton.addActionListener(e-> {
            game.alchemyLabUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        portalButton.addActionListener(e-> {
            game.portalUpgrade();
            label.setText("Cookies:" + game.cookieCounter);
        });

        //Panel Elements
        buttonPanel.add(cookieButton);
        buttonPanel.add(cursorButton);
        buttonPanel.add(grandmaButton);
        buttonPanel.add(farmButton);
        buttonPanel.add(mineButton);
        buttonPanel.add(factoryButton);
        buttonPanel.add(bankButton);
        buttonPanel.add(templeButton);
        buttonPanel.add(wizardTowerButton);
        buttonPanel.add(shipmentButton);
        buttonPanel.add(alchemyLabButton);
        buttonPanel.add(portalButton);

        textPanel.add(new JLabel());
        textPanel.add(new JLabel());
        textPanel.add(label);

        textPanel.add(grandmaCostLabel);
        textPanel.add(farmCostLabel);
        textPanel.add(mineCostLabel);
        textPanel.add(shipmentCostLabel);
        textPanel.add(factoryCostLabel);

        textPanel.add(cursorCostLabel);
        textPanel.add(bankCostLabel);
        textPanel.add(templeCostLabel);
        textPanel.add(wizardTowerCostLabel);
        textPanel.add(alchemyLabCostLabel);
        textPanel.add(portalCostLabel);

        //Properties
        Color bgColor = Color.WHITE;
        buttonPanel.setBackground(bgColor);
        textPanel.setBackground(bgColor);
        topPanel.setBackground(bgColor);
        fillerPanel.setBackground(bgColor);
        frame.getContentPane().setBackground(bgColor);
        //buttonPanel.setSize(400,100);
        buttonPanel.setLayout(new GridLayout(3,4));
        //textPanel.setSize(400,100);
        textPanel.setLayout(new GridLayout(3,4, 30, 10));


        //frame properties
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(fillerPanel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1400,900);
        frame.setVisible(true);

        //timer goes here
        guiUpdate = new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText("Cookies:" + game.cookieCounter);
                upgrade1Cost.setText("Upgrade Cost: " + game.upgrade1Cost);
                upgrade2Cost.setText("Upgrade Cost: " + game.upgrade2Cost);
                if (game.cookieCounter >= 200) {
                    buttonPanel.add(superUpgradeButton);

                }
            }
        };
        updateTimer=new Timer(250,guiUpdate);
        updateTimer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}







