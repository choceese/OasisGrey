import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Battle {
    private Animal[] party;
    private Enemy[] enemies;
    private Water mizu;
    private DataCenter compRate;
    private int turnCounter = 1;
    private boolean[] hasActed;
    private boolean isFinalBoss;
    private final String PAD = "%-25s";
    private final int PADint = 25;
    public static final String CYAN= "\u001B[38;5;117m";
    public static final String RESET = "\u001B[0m";
    public static final String GOLD = "\u001B[38;5;222m";
    public static final String CORAL = "\u001B[38;5;210m";
    public static final String GREY = "\u001B[38;5;103m";
    public static final String ORANGE= "\u001B[38;5;223m";
    public static final String PURPLE = "\u001B[38;5;177m";
    public static final String PINK = "\u001B[38;5;218m";
    Scanner scan = new Scanner(System.in);
    Random rand = new Random();

    public Battle(Animal[] party, Enemy[] enemies, Water mizu, Scanner scan, DataCenter compRate, boolean isFinalBoss) {
        this.party = party;
        this.enemies = enemies;
        this.mizu = mizu;
        this.scan = scan;
        this.compRate = compRate;
        this.isFinalBoss = isFinalBoss;
    }
    public boolean isPartyDefeated() {
        for (Animal a : party) {
            if (a != null) {
                if (!a.isKnockedOut()) {
                return false;
                }
            }
        }
        return true;
            
    } 
    public boolean areEnemiesDefeated() {
        for (Enemy e : enemies) {
            if (e != null) {
                if (!e.isKnockedOut()) {
                return false;
                }
            }
        }
        return true;
            
    } 
    public static void clearScreen() { //helper method
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
    public void pause(int miliseconds) { //helper method
        try {
            Thread.sleep(miliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public void redraw() { //helper method
        clearScreen();
        showBattleState();
    }
    public Animal pickTargetAnimal() {
        int livingCount = 0;
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                livingCount++;
            }
        }

        if (livingCount == 0) {
            return null;
        }
        for (Animal face : party) {
            if (face != null && !face.isKnockedOut()) {
                if (face.getAttractStatus()) {
                    return face;
                }
            }
        }
        int chosen = rand.nextInt(livingCount);

        int seen = 0;
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                if (seen == chosen) {
                    return a;
                }
                seen++;
            }
        }
        return null; 
    }
    public void chooseAllIntents() {
        for (Enemy e : enemies) {
            if (e != null && !e.isKnockedOut()) {
                e.chooseIntent();
            }
        }
    }
    public int readNumber(int limit) { //probably not needed
        while (true) {
            if (!scan.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scan.nextLine();
                continue;
            }
            int choice = scan.nextInt();
            scan.nextLine();
            if (choice < 1 || choice > limit) {
                System.out.println("Pick an existing number from the options.");
                continue;
            }
            return choice;
        }
    }
    public Animal convertNumberToAnimal(Scanner numberScan) { //remember to consume invalid input
        if (numberScan.hasNextInt()) {
            int index = numberScan.nextInt() - 1;
            if (index >= 0 && index < party.length) {
                Animal a = party[index];
                if (a != null && !a.isKnockedOut()) {
                    return a;
                }
            }
        }
        return null;
    }

    public Enemy convertLetterToEnemy(Scanner letterScan) { //remember to consume invalid input
        if (letterScan.hasNext("[a-zA-Z]")) {
            char c = Character.toUpperCase(letterScan.next().charAt(0));
            int index = c - 'A';
            if (index >= 0 && index < enemies.length) {
                Enemy e = enemies[index];
                if (e != null && !e.isKnockedOut()) {
                    return e;
                }
            }
        }
        return null;
    }
    
    public void ourChoicesPrint(Animal a) {
        if (a.getLabel().equals("sheep")) {
            System.out.println(" ");
            System.out.println("(1) Head Ram: deal " + a.getBasic() + " damage to an enemy.");
            System.out.println("(2) Cliff Charge "+CYAN+"(needs 3 water)"+RESET+": deal " + a.getSpecial() + " damage to an enemy with full health");
        }
        else if (a.getLabel().equals("owl")) {
            System.out.println(" ");
            System.out.println("(1) Warning Hoot: heal " + a.getBasic() + " health OR do " + a.getBasic() + " damage.");
            System.out.println("(2) Burrow Shelter "+CYAN+"(needs 3 water) "+RESET+": heal " + a.getSpecial() + " HP to an ally with less than half HP");
        }
        else if (a.getLabel().equals("lizard")) {
            System.out.println(" ");
            System.out.println("(1) Sand Spray: deal " + a.getBasic() + " damage to ALL enemies.");
            System.out.println("(2) Ambush "+CYAN+"(needs 2 water) "+RESET+": do " + a.getSpecial() + " damage to an enemy who is NOT attacking.");
        }
        else if (a.getLabel().equals("tortoise")) {
            System.out.println("");
            System.out.println("(1) Shell Bash: block 4 damage OR do 4 damage.");
            System.out.println("(2) Hunker Down " +CYAN+ "(needs 4 water) " +RESET+ ": Gain 14 block. ALL enemy attacks go to this animal.");
        }
        else if (a.getLabel().equals("squirrel")) {
            System.out.println("");
            System.out.println("(1) Nibble: deal 3 damage.");
            System.out.println("(2) Seed Storm: " +CYAN+ "(needs 5 water) " +RESET+ ": deal 4 damage X times (" +turnCounter+ " time(s)). X increases by 1 every turn.");
        }
        else if (a.getLabel().equals("pupfish")) {
            System.out.println("");
            System.out.println("(1) Hydrokinesis: Freeze 3 water OR deal 3 damage.");
            System.out.println("(2) Flash Flood: " +CYAN+ "(needs 4 water) " +RESET+ ": deal 10 damage to ALL enemies IF there are three or more enemies.");
        }
    }
    public boolean everythingAboutBasic(Animal a) {
        int value = a.getBasic();
        String label = a.getLabel();
        if (label.equals("sheep") || label.equals("squirrel")) {
            System.out.println("Choose enemy target (A-F)");
            Enemy e = convertLetterToEnemy(scan);
            if (e == null) {
                System.out.println("No enemies in sight.");
                return false;
            }
            e.takeDamage(value);
            pause(1500);
        }
        else if (label.equals("owl") || label.equals("tortoise") || label.equals("pupfish")) {
            System.out.println("Choose Ally (1-6) or Enemy (A-F) target.");
            if (scan.hasNext("[a-zA-Z]")) {
                Enemy eTarget = convertLetterToEnemy(scan);
                if (eTarget == null) {
                    scan.next(); //DON'T TOUCH THIS LINE
                    System.out.println("No enemies there.");
                    return false;
                }
                eTarget.takeDamage(value);
                pause(1500);
            }
            else if (scan.hasNextInt()) {
                Animal aTarget = convertNumberToAnimal(scan);
                if (aTarget == null) {
                    scan.next(); //DON'T TOUCH THIS LINE
                    System.out.println("No allies there.");
                    return false;
                }
                if (label.equals("owl")) {
                    aTarget.heal(value);
                    pause(1500);
                }
                else if (label.equals("tortoise")) {
                    aTarget.gainBlock(value);
                    pause(1500);
                }
                else if (label.equals("pupfish")) {
                    mizu.gainFreeze(value);
                    pause(1500);
                }
            }
        }
        else if (a.getLabel().equals("lizard")) {
            boolean hasEnemy = false;
            for (Enemy e : enemies) {
                if (e != null && !e.isKnockedOut()) {
                    hasEnemy = true;
                    break;
                }
            }
            if (hasEnemy == false) {
                System.out.println("No enemies in sight.");
                return false;
            }
            for (Enemy e : enemies) {
                if (e != null && !e.isKnockedOut()) {
                    e.takeDamage(value);
                }
            }
        }
        System.out.println();
        return true;
    }
    public boolean everythingAboutSpecial(Animal a) {
        int value = a.getSpecial();
        
            if (a.getLabel().equals("sheep")) {
                if (mizu.getWater() < 3) {
                    System.out.println("Cliff Charge failed: not enough Water (needs 3).");
                    return false;
                }
                System.out.println("Choose enemy target (A-F)");
                Enemy e = convertLetterToEnemy(scan);
                if (e == null){
                    scan.next();
                    System.out.println("No enemies in sight.");
                    return false;
                }
                if (e.getHP() == e.getMaxHp()) {
                    e.takeDamage(value);
                    mizu.takeEvaporate(3);
                    return true;
                } else {
                    System.out.println("Cliff Charge failed: enemy's HP is not full.");
                    return false;
                }
            }
            else if (a.getLabel().equals("owl")) {
                if (mizu.getWater() < 3) {
                    System.out.println("Burrow Shelter failed: not enough Water (needs 3).");
                    return false;
                }
                System.out.println("Choose Ally target (1-6).");
                Animal healTarget = convertNumberToAnimal(scan);
                if (healTarget == null) {
                    scan.next();
                    System.out.println("No allies there.");
                    return false;
                }
                if (healTarget.getHP() <= healTarget.getMaxHp() / 2) {
                    healTarget.heal(value);
                    mizu.takeEvaporate(3);
                    return true;
                } else {
                    System.out.println("Burrow Shelter failed: ally still has more than half HP.");
                    return false;
                }
            }
            else if (a.getLabel().equals("pupfish")) {
                int eCounter = 0;
                for (Enemy e : enemies) {
                    if (e != null && !e.isKnockedOut()) {
                        eCounter++;
                    }
                }
                if (eCounter < 3) {
                    System.out.println("Special failed: need at least 3 active enemies.");
                    return false;
                }
                if (mizu.getWater() < 4) {
                    System.out.println("Special failed: not enough Water (needs 4).");
                    return false;
                }
                boolean hasEnemy = false;
                for (Enemy e : enemies) {
                    if (e != null && !e.isKnockedOut()) {
                        hasEnemy = true;
                        break;
                    }
                }
                if (hasEnemy == false) {
                    System.out.println("No enemies in sight.");
                    return false;
                }
                for (Enemy e : enemies) {
                    if (e != null && !e.isKnockedOut()) {
                        e.takeDamage(value);
                    }
                }
                mizu.takeEvaporate(4);
                return true;
            }
            else if (a.getLabel().equals("lizard")) {
                if (mizu.getWater() < 2) {
                    System.out.println("Ambush failed: not enough Water (needs 2).");
                    return false;
                }
                System.out.println("Choose enemy target (A-F).");
                Enemy e = convertLetterToEnemy(scan);
                if (e == null){
                    scan.next();
                    System.out.println("No enemies in sight.");
                    return false;
                }
                String actionLabel = e.getCurrentIntent().type;
                if (!actionLabel.equals("ATTACK") && !actionLabel.equals("MULTI-ATTACK") && !actionLabel.equals("ATTACK ALL")) {
                    e.takeDamage(value);
                    mizu.takeEvaporate(2);
                    return true;
                } else {
                    System.out.println("Ambush failed: target is planning to ATTACK.");
                    return false;
                }
            }
            else if (a.getLabel().equals("tortoise")) {
                if (mizu.getWater() < 4) {
                    System.out.println("Hunker Down failed: not enough water.");
                    return false;
                }
                a.gainAttract();
                a.gainBlock(value);
                mizu.takeEvaporate(4);
                return true;
            }
            else if (a.getLabel().equals("squirrel")) {
                if (mizu.getWater() < 5) {
                    System.out.println("Seed Storm failed: not enough water.");
                    return false;
                }
                System.out.println("Choose enemy that you hate (A-F)");
                Enemy e = convertLetterToEnemy(scan);
                if (e == null) {
                    scan.next();
                    System.out.println("Nobody there.");
                    return false;
                }
                System.out.println(a.getLabel() + " is unleashing Seed Storm!");
                for (int i = 0; i < turnCounter; i++) {
                    if (i == 3) {
                        redraw();
                    }
                    e.takeDamage(value);
                    System.out.println(e.getName() + " is hit by a seed and takes " + value + " damage!");
                    pause(500);
                }
                mizu.takeEvaporate(5);
                return true;
            }
            return false;
        }

    /*public void printPartyChoices() {
        System.out.println(" ");
        for (int i = 0; i < party.length; i++) {
            if (party[i] != null && !party[i].isKnockedOut()) {
                String animalBlock = (party[i].getBlock() > 0) ? " [Block: " + party[i].getBlock() + "]" : "";
                String animalActed = (hasActed != null && hasActed[i]) ? " [Has Acted] " : "";
                System.out.println((i + 1) + ") " + ORANGE + party[i].getName() + RESET
                + CORAL + " (" + party[i].getHP() + "/" + party[i].getMaxHp() + ")" + RESET
                + GOLD + animalBlock + RESET + animalActed);
            }
        }
    }*/
    public void showWaterBar() {
        int waterCount = mizu.getWater()/5;
        int filledWater = mizu.getMaxWater()/5-mizu.getWater()/5;
        String waterBar = " ~ ".repeat(waterCount);
        String emptyWaterBar = "   ".repeat(filledWater);
        System.out.printf(CYAN+ "WATER {" + waterBar + emptyWaterBar +"} " + mizu.getWater()+RESET);
        System.out.println();
        
            if (mizu.getFreeze() > 0) {
                String blockText = "[Block: " + mizu.getFreeze() + "]";
                System.out.print(PINK);
                System.out.printf(PAD, blockText);
                System.out.print(RESET);
            } else {
                System.out.printf(PAD, " ");
            }
        
        System.out.println();
    }
    public void showBattleState() {
        System.out.println("\n");
        compRate.progressRate();
        System.out.println(">>>>> TURN " + CYAN + turnCounter + RESET + " <<<<<\n");

        printEnemyIntents();
        printEnemyNames();
        printEnemyHPs();
        printEnemyBlocks();
        
        int barLength = enemies.length * PADint;
        System.out.println("\n" + "=".repeat(Math.max(0, barLength)) + "\n");
        
        showWaterBar();
        System.out.println();
        System.out.println();

        printAnimalNames();
        printAnimalHPs();
        printAnimalBlocks();
    }

    private void printEnemyNames() {
        char letter = 'A';
        for (Enemy enemy : enemies) {
            if (enemy == null) {
                System.out.printf(PAD, " ");
            } else if (enemy.isKnockedOut()) {
                System.out.printf(PAD, "(dead)");
            } else {
                System.out.print(GREY);
                System.out.printf(PAD, letter +") "+ enemy.getName());
                System.out.print(RESET);
            }
            letter++;
        }
        System.out.println();
    }

    private void printEnemyHPs() {
        for (Enemy enemy : enemies) {
            if (enemy != null && !enemy.isKnockedOut()) {
                String hp = "HP: (" + enemy.getHP() + "/" + enemy.getMaxHp() + ")";
                System.out.print(PURPLE);
                System.out.printf(PAD, hp);
                System.out.print(RESET);
            } else {
                System.out.printf(PAD, " ");
            }
        }
        System.out.println();
    }

    private void printEnemyBlocks() {
        for (Enemy enemy : enemies) {
            if (enemy != null && !enemy.isKnockedOut() && enemy.getBlock() > 0) {
                String blockText = "[Block: " + enemy.getBlock() + "]";
                System.out.print(PINK);
                System.out.printf(PAD, blockText);
                System.out.print(RESET);
            } else {
                System.out.printf(PAD, " ");
            }
        }
        System.out.println();
    }

    private void printEnemyIntents() {
        for (Enemy enemy : enemies) {
            if (enemy != null && !enemy.isKnockedOut()) {
                String intentText = "[Will " + enemy.getCurrentIntent().type + "]";
                System.out.printf(PAD, intentText);
            } else {
                System.out.printf(PAD, " ");
            }
        }
        System.out.println();
    }

    private void printAnimalNames() {
        int i = 1;
        for (Animal a : party) {
            if (a == null) {
                System.out.printf(PAD, " ");
            } else if (a.isKnockedOut()) {
                System.out.printf(PAD, "(dead)");
            } else {
                System.out.print(GOLD);
                System.out.printf(PAD, i +") "+ a.getName());
                System.out.print(RESET);
            }
            i++;
        }
        System.out.println();
    }
    private void printAnimalHPs() {
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                String hp = "HP: (" + a.getHP() + "/" + a.getMaxHp() + ")";
                System.out.print(ORANGE);
                System.out.printf(PAD, hp);
                System.out.print(RESET);
            } else {
                System.out.printf(PAD, " ");
            }
        }
        System.out.println();
    }
    private void printAnimalBlocks() {
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut() && a.getBlock() > 0) {
                String blockText = "[Block: " + a.getBlock() + "]";
                System.out.print(PINK);
                System.out.printf(PAD, blockText);
                System.out.print(RESET);
            } else {
                System.out.printf(PAD, " ");
            }
        }
        System.out.println();
    }
    public void individualAnimalTurn(Animal a) {
        boolean checkWhileExecuteBasic = false;
        boolean checkWhileExecuteSuper = false;
        System.out.println(" ");
        System.out.println(" ");
        redraw();
        System.out.println("It's " + ORANGE+a.getName()+RESET + "'s turn");
        do {
        ourChoicesPrint(a);
        System.out.println(" ");
        System.out.println("Pick an option (number).");
        int choiceInput = readNumber(2); //one of TWO methods using readNumber
        
        
        if (choiceInput == 1) {
            checkWhileExecuteBasic = everythingAboutBasic(a);
        }
        else {
            checkWhileExecuteSuper = everythingAboutSpecial(a);
        }
        } while (checkWhileExecuteSuper == false && checkWhileExecuteBasic == false);
    }

    public void playerPhase() {
        hasActed = new boolean[party.length];
        if (areEnemiesDefeated()) {
            return;
        }
        for (int i = 0; i < party.length; i++) {
            if (party[i] == null || party[i].isKnockedOut()) {
                continue;
            }
            System.out.println("Choose animal to act. (number).");
            while (true) {
                int choice = readNumber(party.length); //two of TWO methods using readNumber
                Animal selected = party[choice - 1];
                if (selected == null || selected.isKnockedOut()) {
                    System.out.println("That animal is knocked out or unavailable. Pick another.");
                    continue;
                } else if (hasActed[choice - 1] == true){
                    System.out.println("That animal has already acted.");
                    continue;
                }
                individualAnimalTurn(selected);
                hasActed[choice - 1] = true;
                redraw();
                if (areEnemiesDefeated()) {
                    return;
                }
                break;
            }
        }
    }
    public void endRound() {
        turnCounter++;
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                a.resetMark();
            }
        }
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                a.resetBlock();
            }
        }
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                a.resetAttract();
            }
        }
    }
        
    
    public void executeIntent(Enemy e) {
        Intent intent = e.getCurrentIntent();

        if (intent.type.equals("ATTACK")) {
            Animal target = pickTargetAnimal();
            if (target != null) {
                redraw();
                target.takeDamage(intent.value);
                System.out.println(e.getName() + " uses " + intent.label
                    + " on " + target.getName() + " for " + intent.value);
                pause(1500);
            }
        } 
        else if (intent.type.equals("ATTACK ALL")){
            for (Animal a : party) {
                if (a != null && !a.isKnockedOut()) {
                    a.takeDamage(intent.value);
                    System.out.println(e.getName() + " uses " + intent.label
            + " on EVERY ANIMAL for " + intent.value);
                    pause(2000);
                }
            }
        }
        else if (intent.type.equals("MULTI-ATTACK")) {
            Animal target = pickTargetAnimal();
            if (target != null) {
                for(int i = 0; i < 3; i++) {
                    target.takeDamage(intent.value);
                    System.out.println(e.getName() + " uses " + intent.label
                    + " on " + target.getName() + " for " + intent.value);
                    pause(800);
                }
                pause(1000);
                
            }
        }
        else if (intent.type.equals("DRAIN WATER")) {
            mizu.takeEvaporate(intent.value);
            System.out.println(e.getName() + " uses " + intent.label
                + " and steals " + intent.value + " Water");
            pause(1500);
        }
        else if (intent.type.equals("HEAL")) {
            e.heal(intent.value);
            System.out.println(e.getName() + " uses " + intent.label + " and heals " + intent.value + " HP");
            pause(1500);
        } 
        else if (intent.type.equals("CHARGE")) {
            System.out.println(e.getName() + " uses " + intent.label);
            pause(1500);
        }
        else if (intent.type.equals("BLOCK")) {
            e.gainBlock(intent.value);
            System.out.println(e.getName() + " uses " + intent.label
                + " and gains " + intent.value + " Block");
            pause(1500);

        } 
        else if (intent.type.equals("DEBUFF")) {
            Animal target = pickTargetAnimal();
            if (target != null) {
                target.mark(intent.value);
                System.out.println(e.getName() + " uses " + intent.label
                    + " " +intent.value+" on " + target.getName());
                pause(1500);
            }
        }
    }
    public void enemyPhase() {
        for (Enemy e : enemies) {
            if (e != null && !e.isKnockedOut()) {   
                e.resetBlock();
            }
        }
        for (Enemy e : enemies) {
            if (e != null && !e.isKnockedOut()) {
                executeIntent(e);
            }
        }
    }
    
    public void run() {
        while (!areEnemiesDefeated() && !isPartyDefeated()) {
            chooseAllIntents();
            showBattleState();
            playerPhase();
            if (areEnemiesDefeated()){
                win();
                break;
            }
            System.out.println("");
            redraw();
            enemyPhase();
            System.out.println("");
            if (areEnemiesDefeated()){
                win();
                break;
            } else {
                System.out.println("Press enter to continue...");
                scan.nextLine();
                redraw();
            }
            endRound();
        }
        if (isPartyDefeated()) {
            System.out.println(" ");
            System.out.println("Tragic death. Better luck in another timeline...");
            System.out.println(" ");
            MenuStory.enterCont();
            MenuStory.showStory("BAD_END");
        }
    }
    public void win() {
        System.out.println("You win??? YOU WIN!!!!! :) ");
        if (isFinalBoss == false) {
            compRate.addCompletion(15);
            System.out.println("Be warned, progress rate has been increased by 15%");
            System.out.println();
            pause(2000);
        }
        System.out.print("Press enter to continue...");
        scan.nextLine();
    }
    public Animal[] getParty() {
        return party;
    }
    public Enemy[] getGang() {
        return enemies;
    }
}
