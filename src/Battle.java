import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Battle {
    private Animal[] party;
    private Enemy[] enemies;
    private Water mizu;
    private int water;
    private DataCenter compRate;
    private int turnCounter = 1;
    private boolean[] hasActed;
    private boolean isFinalBoss;
    private int maxrate;
    public static final String CYAN= "\u001B[38;5;117m";
    public static final String RESET = "\u001B[0m";
    public static final String GOLD = "\u001B[38;5;222m";
    public static final String CORAL = "\u001B[38;5;210m";
    public static final String GREY = "\u001B[38;5;103m";
    public static final String LIGHTGREY = "\u001B[38;5;37m";
    public static final String ORANGE= "\u001B[38;5;223m";
    public static final String PURPLE = "\u001B[38;5;177m";
    public static final String PINK = "\u001B[38;5;218m";

    Scanner scan = new Scanner(System.in);
    Random rand = new Random();
     //for a While loop to keep looping until one of the IF conditions inside is "handled"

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
    public Animal pickTargetAnimal() {
        int livingCount = 0;
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                livingCount++;
            }
        }

        // Nobody left to attack
        if (livingCount == 0) {
            return null;
        }

        // Roll which living animal to hit: 0 means the first living one, 1 the second, and so on
        int chosen = rand.nextInt(livingCount);

        // Pass 2: walk through the living animals until we reach the chosen one
        int seen = 0;
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                if (seen == chosen) {
                    return a;
                }
                seen++;
            }
        }
        return null; // never reached, but Java requires a return at the end
    }
    public void chooseAllIntents() {
        for (Enemy e : enemies) {
            if (e != null && !e.isKnockedOut()) {
                e.chooseIntent();
            }
        }
    }
    public int readNumber(int limit) {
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
    public Enemy chooseEnemyTarget() {
        boolean hasLivingEnemy = false;
        List<Enemy> selectEnemies = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy != null && !enemy.isKnockedOut()) {
                hasLivingEnemy = true;
                break;
            }
        }
        if (hasLivingEnemy == false) {
            return null;
        }
        System.out.println(" ");
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && !enemies[i].isKnockedOut()) {
                selectEnemies.add(enemies[i]);
                Intent intent = enemies[i].getCurrentIntent();
                String intentText = (intent != null) ? " [" + intent.type + "]" : "";
                System.out.println(selectEnemies.size() + ") " + GREY + enemies[i].getName() + RESET
                + PURPLE + " (" + enemies[i].getHP() + "/" + enemies[i].getMaxHp() + ")" + RESET
                + CYAN + intentText + RESET);
            }
        }
        if (selectEnemies.isEmpty()) {
            return null;
        }
        System.out.println("Choose target (number).");
        while (true) {
            int choice = readNumber(selectEnemies.size());
            if (selectEnemies.get(choice - 1) != null && !selectEnemies.get(choice - 1).isKnockedOut()) {
                clearScreen();
                return selectEnemies.get(choice - 1);
            } else {
                System.out.println("That target is already defeated. Choose another.");
            }
        }
    }
    public Animal chooseAllyTarget() {
        System.out.println(" ");
        for (int i = 0; i < party.length; i++) {
            if (party[i] != null && !party[i].isKnockedOut()) {
                System.out.println((i + 1) + ") " + ORANGE+party[i].getName()+RESET + CORAL+" (" + party[i].getHP() + "/" + party[i].getMaxHp() + ")"+RESET);
            }
        }
        while (true) {
        System.out.println("Choose target (number).");
        
            int choice = readNumber(party.length);
            
            if (party[choice - 1] != null && !party[choice - 1].isKnockedOut()) {
                clearScreen();
                return party[choice - 1];
            } else {
                System.out.println("That ally is knocked out. Choose another.");
            }
        }
        
    }
    public record animalAndEnemy(Animal a, Enemy e) {}
    public animalAndEnemy chooseEitherTarget() {
        System.out.println(" ");
        int i = 0;
        List<Animal> selectAnimals = new ArrayList<>();
        List<Enemy> selectEnemies = new ArrayList<>();
        System.out.println("\nAllies: ");
        for (Animal a : party) {
            if (a != null && !a.isKnockedOut()) {
                System.out.println((i + 1) + ") " + ORANGE+a.getName()+RESET + CORAL+" (" + a.getHP() + "/" + a.getMaxHp() + ")"+RESET);
                selectAnimals.add(a);
                i++;
            }
        }
        System.out.println("\nEnemies: ");
        for (Enemy e : enemies) {
            if (e != null && !e.isKnockedOut()) {
                Intent intent = e.getCurrentIntent();
                String intentText = (intent != null) ? " [" + intent.type + "]" : "";
                System.out.println((i + 1) + ") " + GREY+e.getName()+RESET + PURPLE+" (" + e.getHP() + "/" + e.getMaxHp() + ")"+RESET + CYAN + intentText + RESET);
                selectEnemies.add(e);
                i++;
            }
        }
        if (i == 0) {
            System.out.println("No valid targets available.");
            return new animalAndEnemy(null, null);
        }
        while (true) {
            System.out.print("Choose target (number): ");
            int choice = readNumber(i);
            clearScreen();
            if (choice > 0 && choice <= selectAnimals.size()) {
                return new animalAndEnemy(selectAnimals.get(choice - 1), null);
            }
            else {
                return new animalAndEnemy(null, selectEnemies.get(choice - (selectAnimals.size()) - 1));
            }
        }
    }
    public void ourChoicesPrint(Animal a) {
        if (a.getLabel().equals("sheep")) {
            System.out.println(" ");
            System.out.println("(1) Head Ram: deal 7 damage to an enemy.");
            System.out.println("(2) Cliff Charge "+CYAN+"(needs 3 water)"+RESET+": deal 21 damage to an enemy with full health");
        }
        else if (a.getLabel().equals("owl")) {
            System.out.println(" ");
            System.out.println("(1) Warning Hoot: heal 4 health OR do 4 damage.");
            System.out.println("(2) Burrow Shelter "+CYAN+"(needs 3 water) "+RESET+": heal 20 HP to an ally with less than half HP");
        }
        else if (a.getLabel().equals("lizard")) {
            System.out.println(" ");
            System.out.println("(1) Sand Spray: deal 3 damage to ALL enemies.");
            System.out.println("(2) Ambush "+CYAN+"(needs 2 water) "+RESET+": do 15 damage to an enemy who is NOT attacking.");
        }
    }
    public boolean everythingAboutBasic(Animal a) { //incomplete. Only able to take damage.
        int value = a.getBasic();
        if (a.getLabel().equals("sheep")) {
            Enemy e = chooseEnemyTarget();
            if (e == null) {
                System.out.println("No enemies in sight.");
                return false;
            }
            e.takeDamage(value);
        }
        else if (a.getLabel().equals("owl")) {
            animalAndEnemy target = chooseEitherTarget();
            if (target.a == null) {
                if (target.e == null){
                    System.out.println("No enemies in sight.");
                    return false;
                }
                target.e.takeDamage(value);
            }
            else {
                if (target.a.getHP() == target.a.getMaxHp()){
                    System.out.println("Warning Hoot failed: ally already has full HP.");
                    return false;
                }
                target.a.heal(value);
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
        else if (a.getLabel().equals("tortoise")) {
            animalAndEnemy target = chooseEitherTarget();
            if (target.a == null) {
                if (target.e==null){
                    System.out.println("No enemies in sight.");
                    return false;
                }
                target.e.takeDamage(value);
            }
            else {
                target.a.gainBlock(value);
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
                Enemy e = chooseEnemyTarget();
                if (e == null){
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
                Animal healTarget = chooseAllyTarget();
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
                if (mizu.getWater() < 3) {
                    System.out.println("Special failed: not enough Water (needs 3).");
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
                mizu.takeEvaporate(3);
                return true;
            }
            else if (a.getLabel().equals("lizard")) {
                if (mizu.getWater() < 2) {
                    System.out.println("Ambush failed: not enough Water (needs 2).");
                    return false;
                }
                Enemy e = chooseEnemyTarget();
                if (e == null){
                    System.out.println("No enemies in sight.");
                    return false;
                }
                String actionLabel = e.getCurrentIntent().type;
                if (!actionLabel.equals("ATTACK")) {
                    e.takeDamage(value);
                    mizu.takeEvaporate(2);
                    return true;
                } else {
                    System.out.println("Ambush failed: target is planning to ATTACK.");
                    return false;
                }
            }
            return false;
        }
        
    
    public static void clearScreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    }

    public void printPartyChoices() {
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
    }
    public void progressRate() {
        int rate = compRate.getCompletionRate();
        int rateCount = rate / 5;
        int filledRate = (100-rate) / 5;
        String completionBar = "[x]".repeat(rateCount);
        String emptyCompletionBar = "[ ]".repeat(filledRate);
        System.out.println("Current Progress Rate");
        System.out.println(completionBar + emptyCompletionBar + " " + rate + "%");
        System.out.println();
    }
    public void showBattleState() {
        int waterCount = mizu.getWater()/5;
        int filledWater = (mizu.getMaxWater()-mizu.getWater())/5;
        String waterBar = " ~ ".repeat(waterCount);
        String emptyWaterBar = "   ".repeat(filledWater);
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(">>>>> TURN " + CYAN+ turnCounter +RESET + " <<<<<");
        System.out.println(" ");
        System.out.println(" ");
        int barLength = 0;
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && enemies[i].isKnockedOut()) {
                String dead = "(dead)";
                System.out.printf("%-32s", dead);
            }
            if (enemies[i] != null && !enemies[i].isKnockedOut()) {
                String enemyName = enemies[i].getName();
                String enemyHP = " (" + enemies[i].getHP() + "/" + enemies[i].getMaxHp() + ")";
                int statsPad = 32 - (enemyName.length() + enemyHP.length());
                System.out.print(GREY + enemyName + RESET + PURPLE + enemyHP + RESET + " ".repeat(Math.max(0, statsPad)));
            }
            barLength += 32;
        }
        
        System.out.println(" ");
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && !enemies[i].isKnockedOut()) {
                String enemyBlock = (enemies[i].getBlock() > 0) ? "[Block: " + enemies[i].getBlock() + "] " : "";
                System.out.print(PINK);
                System.out.printf("%-32s", enemyBlock);
                System.out.print(RESET);
            } else {
                System.out.printf("%-32s", " ");
            }
        }
        System.out.println(" ");
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && enemies[i].isKnockedOut()) {
                System.out.printf("%-32s", " ");
            }
            if (enemies[i] != null && !enemies[i].isKnockedOut()) {
                Intent intent = enemies[i].getCurrentIntent();
                String declaration = "[Is planning to " + intent.type + "]";
                System.out.printf("%-32s", declaration);
            }
        }
        System.out.println(" ");
        
        System.out.println(" ");
        System.out.println("=".repeat(Math.max(0, barLength)));
        System.out.println("   ");
        System.out.printf(CYAN+ "WATER {" + waterBar + emptyWaterBar +"} " + mizu.getWater()+RESET);
        System.out.println(" ");
    }
    public void individualAnimalTurn(Animal a) {
        boolean checkWhileExecuteBasic = false;
        boolean checkWhileExecuteSuper = false;
        System.out.println(" ");
        System.out.println(" ");
        MenuStory.clearScreen();
        System.out.println("It's " + ORANGE+a.getName()+RESET + "'s turn");
        do {
        ourChoicesPrint(a);
        System.out.println(" ");
        System.out.println("Pick an option (number).");
        int choiceInput = readNumber(2);
        
        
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
            printPartyChoices();
            System.out.println("Choose animal to act. (number).");
            while (true) {
                int choice = readNumber(party.length);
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
                if (areEnemiesDefeated()) {
                    return;
                }
                break;
            }
        }
    }
    public void endRound() {
        //reset all animals block/status to 0
        //reset all enemies block/status to 0
        turnCounter++;
    }
        
    
    public void executeIntent(Enemy e) {
        Intent intent = e.getCurrentIntent();

        if (intent.type.equals("ATTACK")) {
            Animal target = pickTargetAnimal();
            if (target != null) {
                target.takeDamage(intent.value);
                System.out.println(e.getName() + " uses " + intent.label
                    + " on " + target.getName() + " for " + intent.value);
            }
        } 
        else if (intent.type.equals("STEAL WATER")) {
            mizu.takeEvaporate(intent.value);
            System.out.println(e.getName() + " uses " + intent.label
                + " and steals " + intent.value + " Water");
        }
        else if (intent.type.equals("HEAL")) {
            e.heal(intent.value);
            System.out.println(e.getName() + " uses " + intent.label);
        } 
        else if (intent.type.equals("CHARGE")) {
            System.out.println(e.getName() + " uses " + intent.label);
        }
        else if (intent.type.equals("BLOCK")) {
            e.gainBlock(intent.value);
            System.out.println(e.getName() + " uses " + intent.label
                + " and gains " + intent.value + " Block");

        } 
        else if (intent.type.equals("DEBUFF")) {
            Animal target = pickTargetAnimal();
            if (target != null) {
                target.mark(intent.value);
                System.out.println(e.getName() + " uses " + intent.label
                    + " on " + target.getName());
            }
        }
    }
    public void enemyPhase() {
        for (Enemy e : enemies) {
            e.resetBlock();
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
            enemyPhase();
            System.out.println("");
            if (areEnemiesDefeated()){
                win();
                break;
            } else {
                System.out.println("Press enter to continue...");
                scan.nextLine();
                clearScreen();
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
    public void rate(){
        
    }
    public void win() {
    System.out.println("You win??? YOU WIN!!!!! :) ");
    if (isFinalBoss == false) {
        if (compRate != null) {
            compRate.addCompletion(20);
        }
        System.out.println("Be warned, progress rate has been increased by 20%");
        System.out.println();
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
