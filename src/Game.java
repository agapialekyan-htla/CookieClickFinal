import java.util.Timer;
import java.util.TimerTask;
/*
TODO:
Replace numbers with variables for our upgrade costs
Make the numbers increase when we buy more upgrades
 */

public class Game {
    protected int cookieCounter;
    private int cookiesPerClick;
    private int cookiesPerSec;
    protected int upgrade1Cost;
    protected int upgrade2Cost;
    private int upgradeCount;
    protected int cursorCost;
    protected int grandmaCost;
    protected int farmCost;
    protected int mineCost;
    protected int factoryCost;
    protected int bankCost;
    protected int templeCost;
    protected int wizardTowerCost;
    protected int shipmentCost;
    protected int alchemyLabCost;
    protected int portalCost;

    public Game () {
        cookieCounter = 0;
        cookiesPerClick = 1;
        cookiesPerSec = 0;
        upgrade1Cost = 5;
        upgrade2Cost = 25;
        upgradeCount = 0;
        cursorCost = 15;
        grandmaCost = 100;
        farmCost = 500;
        mineCost = 2000;
        factoryCost = 10000;
        bankCost = 50000;
        templeCost = 100000;
        wizardTowerCost = 250000;
        shipmentCost = 500000;
        alchemyLabCost = 1000000;
        portalCost = 2500000;

        Timer grandma = new Timer();
        TimerTask slow=new TimerTask() {
            @Override
            public void run() {
                cookieCounter+=cookiesPerSec;
            }
        };

    grandma.schedule(slow,0,1000);


    }
    public void cookieClick() {
        cookieCounter+=cookiesPerClick;
    }

    public void upgradeButton1() {
        //if statement that checks whether you have 5 cookies
        if (cookieCounter >= upgrade1Cost) {
            cookiesPerClick++;
            cookieCounter -= upgrade1Cost;
            upgradeCount++;
            upgrade1Cost+=upgradeCount;

        }
    }
    public void upgradeButton2() {
        if (cookieCounter >= upgrade2Cost) {
            cookiesPerClick++;
            cookieCounter -=upgrade2Cost;
            upgradeCount++;
            upgrade2Cost+=upgradeCount;
        }
    }
    public void cursorUpgrade() {
        if (cookieCounter >= cursorCost) {
            cookieCounter -= cursorCost;
            cookiesPerClick += 1;
            cursorCost += 5;
        }
    }
    public void grandmaUpgrade() {
        if (cookieCounter >= grandmaCost) {
            cookieCounter -= grandmaCost;
            cookiesPerSec += 1;
            grandmaCost += 25;
        }
    }
    public void farmUpgrade() {
        if (cookieCounter >= farmCost) {
            cookieCounter -= farmCost;
            cookiesPerSec += 5;
            farmCost += 100;
        }
    }
    public void mineUpgrade() {
        if (cookieCounter >= mineCost) {
            cookieCounter -= mineCost;
            cookiesPerSec += 15;
            mineCost += 500;
        }
    }
    public void factoryUpgrade() {
        if (cookieCounter >= factoryCost) {
            cookieCounter -= factoryCost;
            cookiesPerSec += 40;
            factoryCost += 1000;
        }
    }
    public void bankUpgrade() {
        if (cookieCounter >= bankCost) {
            cookieCounter -= bankCost;
            cookieCounter += cookieCounter / 5;
            bankCost += 50000;
        }
    }
    public void templeUpgrade() {
        if (cookieCounter >= templeCost) {
            cookieCounter -= templeCost;
            cookiesPerSec += 250;
            templeCost += 10000;
        }
    }
    public void wizardTowerUpgrade() {
        if (cookieCounter >= wizardTowerCost) {
            cookieCounter -= wizardTowerCost;
            cookiesPerClick *= 2;
            wizardTowerCost += 250000;
        }
    }
    public void shipmentUpgrade() {
        if (cookieCounter >= shipmentCost) {
            cookieCounter -= shipmentCost;
            cookiesPerSec += 1000;
            shipmentCost += 5000;
        }
    }
    public void alchemyLabUpgrade() {
        if (cookieCounter >= alchemyLabCost) {
            cookieCounter -= alchemyLabCost;
            cookiesPerSec += 2500;
            alchemyLabCost += 100000;
        }
    }
    public void portalUpgrade() {
        if (cookieCounter >= portalCost) {
            cookieCounter -=portalCost;
            cookieCounter += 10000;
            portalCost += 500000;
        }
    }
}
