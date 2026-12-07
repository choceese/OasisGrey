import java.util.Random;
import java.util.Scanner;

public class Main {

    private static Enemy createSurveyDrone() {
        Intent[] surveyDroneOptions = {
            new Intent("Mark", "DEBUFF", 3, 30),
            new Intent("Ping", "ATTACK", 4, 70)
        };
        return new Enemy("Survey Drone", 9, surveyDroneOptions, false);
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
            new Intent("Tectonic Slam", "ATTACK", 21, 0)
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
            new Intent("Heat Blow", "DRAIN WATER", 6, 40),
            new Intent("Cooling", "HEAL", 10, 30),
            new Intent("Blast", "ATTACK", 9, 30)
        };
        return new Enemy("V-Siphon", 35, vSiphonOptions, false);
    }

    private static Enemy createPileDriver() {
        Intent[] pileDriverOptions = {
            new Intent("Deep Drive", "MULTI-ATTACK", 4, 90),
            new Intent("Ram", "ATTACK", 13, 10)
        };
        return new Enemy("Pile Driver", 40, pileDriverOptions, false);
    }

    private static Enemy createFinalBoss() {
        Intent[] FinalBossOptions = {
            new Intent("Heat Blow", "DRAIN WATER", 10, 40),
            new Intent("Cooling", "HEAL", 10, 40),
            new Intent("Shockwave", "ATTACK ALL", 8, 20)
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
        Random rnd = new Random();

        while (true) {
            MenuStory.titleText();
            boolean startGame = MenuStory.mainMenu();
            if (!startGame) {
                return;
            }

            Animal sheep = new Animal("sheep", "Desert Bighorn Sheep", 37, 7, 21, false);
            Animal owl = new Animal("owl", "Burrowing Owl", 24, 4, 20, false);
            Animal lizard = new Animal("lizard", "Horned Lizard", 28, 3, 15, false);
            Animal tortoise = new Animal("tortoise", "Desert Tortoise", 37, 4, 14, false);
            Animal pupfish = new Animal("pupfish", "Desert Pupfish", 22, 3, 10, false);
            Animal squirrel = new Animal("squirrel", "Ground Squirrel", 28, 3, 4, false);

            Animal[] party = new Animal[6];
            Animal[] starterPool = {owl, tortoise, sheep};
            int roll = rnd.nextInt(starterPool.length);
            party[0] = starterPool[roll];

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
                    mizu.restoreWater(5);
                    compRate.addCompletion(15);
                    System.out.println("But be warned, progress rate has been increased by 15%");
                    System.out.println();
                    MenuStory.enterCont();
                    if (compRate.getCompletionRate() >= 100) {
                        MenuStory.showStory("BAD_END100");
                        sessionEnded = true;
                        break;
                    }
                    if (current.id == 2) {
                        if (addToParty(party, sheep)) {
                            MenuStory.showStory("JOIN_SHEEP");
                        }
                    }
                } else if ("CAMP".equals(current.nodeType)) {
                    Enemy[] campEnemies;
                    boolean isFinalBoss = false;
                    if (current.id == 1) {
                        campEnemies = new Enemy[] { createStakeBot(), createStakeBot() };
                    } else if (current.id == 3 || current.id == 4) {
                        campEnemies = new Enemy[] { createStakeBot(), createTrencher(), createTrencher() };
                    } else if (current.id == 6) {
                        campEnemies = new Enemy[] { createvSiphon(), createDroneAid(), createDroneAid(), createvSiphon() };
                    } else if (current.id == 7) {
                        campEnemies = new Enemy[] { createSurveyDrone(), createSurveyDrone(), createSurveyDrone(), createSurveyDrone(), createSurveyDrone(), createPileDriver() };
                    } else if (current.id == 9) {
                        campEnemies = new Enemy[] { createTrencher(), createTrencher(), createDroneAid() };
                    } else {
                        campEnemies = new Enemy[] { createvSiphon(), createTrencher(), createDroneAid() };
                    }

                    Battle battle = new Battle(party, campEnemies, mizu, scan, compRate, isFinalBoss);
                    battle.run();

                    if (battle.isPartyDefeated()) {
                        sessionEnded = true;
                        break;
                    }
                    if (compRate.getCompletionRate() >= 100) {
                        MenuStory.showStory("BAD_END100");
                        sessionEnded = true;
                        break;
                    }

                    if (current.id == 1) {
                        if (addToParty(party, owl)) {
                            MenuStory.showStory("JOIN_OWL");
                        }
                        MenuStory.showStory("CAMP_1_CLEAR");
                    } else if (current.id == 3 || current.id == 4) {
                        if (addToParty(party, tortoise)) {
                            MenuStory.showStory("JOIN_TORTOISE");
                        }
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    } else if (current.id == 6) {
                        if (addToParty(party, squirrel)) {
                            MenuStory.showStory("JOIN_SQUIRREL");
                        }
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    } else if (current.id == 7) {
                        if (addToParty(party, lizard)) {
                            MenuStory.showStory("JOIN_LIZARD");
                        }
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    } else if (current.id == 9) {
                        if (addToParty(party, sheep)) {
                            MenuStory.showStory("JOIN_SHEEP");
                        }
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    } else {
                        if (addToParty(party, pupfish)) {
                            MenuStory.showStory("JOIN_PUPFISH");
                        }
                        MenuStory.showStory("CAMP_MID_CLEAR");
                    }
                } else if ("FINAL BOSS".equals(current.nodeType)) {
                    boolean isFinalBoss = true;
                    MenuStory.showStory("APPROACH_BOSS");
                    Enemy[] bossGang = new Enemy[] { createvSiphon(), createFinalBoss(), createTrencher() };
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