// import com.google.gson.Gson; //this is to activate JSON
import java.util.Scanner;

public class Main {

    private static Enemy createSurveyDrone() {
        Intent[] surveyDroneOptions = {
            new Intent("Mark", "DEBUFF", 3, 30),
            new Intent("Ping", "ATTACK", 4, 70)
        };
        return new Enemy("Survey Drone", 12, surveyDroneOptions, false);
    }

    private static Enemy createStakeBot() {
        Intent[] stakeBotOptions = {
            new Intent("Stake Strike", "ATTACK", 5, 55),
            new Intent("Protect", "BLOCK", 5, 45)
        };
        return new Enemy("Stake Bot", 12, stakeBotOptions, false);
    }

    private static Enemy createTrencher() {
        Intent[] trencherOptions = {
            new Intent("Wind-up", "CHARGE", 0, 0),
            new Intent("Wind-up", "CHARGE", 0, 0),
            new Intent("Tectonic Slam", "ATTACK", 20, 0)
        };
        return new Enemy("The Trencher", 22, trencherOptions, true);
    }

    private static Enemy createDroneAid() {
        Intent[] droneAidOptions = {
            new Intent("Emergency Repair", "HEAL", 6, 50),
            new Intent("Fly", "BLOCK", 4, 50)
        };
        return new Enemy("Drone Aid", 8, droneAidOptions, false);
    }

    private static Enemy createvSiphon() {
        Intent[] vSiphonOptions = {
            new Intent("Heat Blow", "STEAL WATER", 6, 60),
            new Intent("Cooling", "HEAL", 10, 40)
        };
        return new Enemy("V-Siphon", 35, vSiphonOptions, false);
    }

    private static Enemy createFinalBoss() {
        Intent[] FinalBossOptions = {
            new Intent("Heat Blow", "STEAL WATER", 8, 60),
            new Intent("Cooling", "HEAL", 10, 40)
        };
        return new Enemy("The Supreme AI", 70, FinalBossOptions, false);
    }

    private static boolean addToParty(Animal[] party, Animal newcomer) {
        for (int i = 0; i < party.length; i++) {
            if (party[i] == null) {
                party[i] = newcomer;
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            MenuStory.titleText();
            boolean startGame = MenuStory.mainMenu();
            if (!startGame) {
                return;
            }

            Animal sheep = new Animal("sheep", "Desert Bighorn Sheep", 37, 37, 7, 21);
            Animal owl = new Animal("owl", "Burrowing Owl", 24, 24, 4, 20);
            Animal lizard = new Animal("lizard", "Flat-Tailed Horned Lizard", 28, 28, 3, 15);

            Animal[] party = new Animal[6];
            party[0] = lizard;

            Water mizu = new Water(30);
            DataCenter compRate = new DataCenter(100);
            Map mainMap = new Map(scan, compRate);

            boolean sessionEnded = false;

            while (!sessionEnded) {
                Map.Node current = mainMap.chooseNextNode();
                if (current == null) {
                    break;
                }

                if ("OASIS".equals(current.nodeType)) {
                    MenuStory.showStory("OASIS_REACHED");
                    for (Animal a : party) {
                        if (a != null && !a.isKnockedOut()) {
                            a.heal(10);
                        }
                    }
                    mizu.restoreWater();
                    compRate.addCompletion(20);
                    System.out.println("Be warned, progress rate has been increased by 20%");
                    System.out.println();
                    MenuStory.enterCont();
                    if (current.id == 2) {
                        addToParty(party, sheep);
                        MenuStory.showStory("JOIN_SHEEP");
                    } 
                } else if ("CAMP".equals(current.nodeType)) {
                    Enemy[] campEnemies;
                    boolean isFinalBoss = false;
                    if (current.id == 1) {
                        campEnemies = new Enemy[] {createStakeBot(), createSurveyDrone()};
                    } else if (current.id == 3 || current.id == 4) {
                        campEnemies = new Enemy[] {createStakeBot(), createTrencher()};
                    } else if (current.id == 5) {
                        campEnemies = new Enemy[] {createTrencher(), createDroneAid()};
                    } else if (current.id == 6) {
                        campEnemies = new Enemy[] {createvSiphon(), createDroneAid()}; 
                    } else if (current.id == 7 ) {
                        campEnemies = new Enemy[] {createvSiphon(), createDroneAid(), createSurveyDrone()};
                    } else if (current.id == 8) {
                        campEnemies = new Enemy[] {createTrencher(), createStakeBot(), createStakeBot()};
                    } else {
                        campEnemies = new Enemy[] {createTrencher(), createTrencher(), createDroneAid()};
                    }

                    Battle battle = new Battle(party, campEnemies, mizu, scan, compRate, isFinalBoss);
                    battle.run();

                    if (battle.isPartyDefeated()) {
                        sessionEnded = true;
                        break;
                    } else if (compRate.getCompletionRate() == 100) {
                        MenuStory.showStory("BAD_END100");
                        sessionEnded = true;
                        break;
                    }

                    if (current.id == 1) {
                        addToParty(party, owl);
                        MenuStory.showStory("JOIN_OWL");
                        MenuStory.showStory("CAMP_1_CLEAR");
                    } else if (current.id == 3 || current.id == 4) {
                        // addToParty(party, tortoise);
                        MenuStory.showStory("JOIN_TORTOISE");
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    } else {
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    }
                } else if ("FINAL BOSS".equals(current.nodeType)) {
                    boolean isFinalBoss = true;
                    MenuStory.showStory("APPROACH_BOSS");
                    Enemy[] bossGang = new Enemy[] {createvSiphon(), createFinalBoss(), createTrencher()};
                    Battle bossBattle = new Battle(party, bossGang, mizu, scan, compRate, isFinalBoss);
                    bossBattle.run();

                    if (!bossBattle.isPartyDefeated()) {
                        MenuStory.playEnding(true);
                    }
                    sessionEnded = true;
                    break;
                }
            }
        }
    }
}

        // Battle battle = new Battle(party, gang, mizu, scan);
        // battle.run();
        /*
        for (Enemy enemy : enemies) {
            enemy.chooseIntent();
            System.out.print(current intent)
        }
        while (areEnemiesDefeated = false) {
            for (Animal unit : party) {
                chooseAbility = scan.nextInt();
                if (chooseAbility = 1) {
                    basicSkill 
                }
                else {
                    specialSkill    
                }
                for (Enemy enemy : enemies) {

                }
                for (Enemy enemy : enemies) {
                    enemy.executeIntent
                }
            }
        }
    
        
        
        
        
        
        */
        
        

