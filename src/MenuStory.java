import java.util.Scanner;

public class MenuStory {
    public static final Scanner scan = new Scanner(System.in);
    public static final String CYAN= "\u001B[38;5;117m";
    public static final String CYAN2= "\u001B[38;5;085m";
    public static final String RESET = "\u001B[0m";
    public static final String GOLD = "\u001B[38;5;222m";
    public static final String CORAL = "\u001B[38;5;210m";
    public static final String GREY = "\u001B[38;5;103m";
    private static DataCenter compRate;
    public static void clearScreen(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    public static void delay(){
        try {
            Thread.sleep(2500);
            System.out.println("");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void enterCont(){
        try {
            Thread.sleep(2500);
            System.out.println("");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.print("Press enter to continue...");
        scan.nextLine();
        System.out.print("\033[1A\033[2K");
        System.out.flush();
    }

    public static void titleText() {
        clearScreen();
        System.out.println(GREY + "   ____ ____  ____   __   __"+CYAN+"     ___    _    ____ ___ ____  " + RESET);
        System.out.println(GREY + "  / ___|  _ \\| ___|  \\ \\ / /"+CYAN+"    / _ \\  / \\  / ___|_ _/ ___| " + RESET);
        System.out.println(GREY + " | |  _| |_) |  _|    \\ V /"+CYAN+"    | | | |/ _ \\ \\___ \\| |\\___ \\ " + RESET);
        System.out.println(GREY + " | |_| |  _ <| |___    | |"+CYAN+"     | |_| / ___ \\ ___) | | ___) |" + RESET);
        System.out.println(GREY + "  \\____|_| \\_\\_____|   |_|"+CYAN+"      \\___/_/   \\_\\____/___|____/ " + RESET);
        System.out.println(GOLD + "                ~ The Desert's Last Stand ~             " + RESET);
        System.out.println();
    }
    public static String username = "";
    public static String usernamecolor = "";
    public static boolean mainMenu() {
        while (true){
            System.out.println("1) Start Game");
            System.out.println("0) Quit");
            System.out.print("Choose an option: ");
            int option = 0;
            while (true) {
                if (!scan.hasNextInt()) {
                    scan.nextLine();
                    System.out.println();
                    System.out.println("Invalid input.");
                    System.out.println("1) Start Game");
                    System.out.println("0) Quit");
                    System.out.print("Choose the available options: ");
                    continue;
                }

                option = scan.nextInt();
                scan.nextLine();

                if (option == 0 || option == 1) {
                    break;
                }
                System.out.println();
                System.out.println("Invalid input.");
                System.out.println("1) Start Game");
                System.out.println("0) Quit");
                System.out.print("Choose the available options: ");
            }

            if (option == 0){
                System.out.println();
                clearScreen();
                System.out.println("Farewell, until we meet again...");
                delay();
                return false;
            } else {
                System.out.println();
                clearScreen();
                System.out.println("Tell me, Spirit, what is your name? ");
                System.out.print("Insert your name: ");
                username = scan.nextLine();
                while (username == null || username.isBlank()){
                    System.out.println(" ");
                    System.out.println("Don't be shy, Spirit, what is your name? ");
                    System.out.print("Insert your name: ");
                    username = scan.nextLine();
                }
                System.out.println();
                usernamecolor = CYAN2 + username + RESET;
                System.out.println();
                showStory("INTRO");
                return true;
            }
        }
    }
    public static String[] Intro1() {
        return new String[] {
            "\nIt all began in a vast "+GOLD+"desert"+RESET+", with grains of sand that rival the stars of the night sky." +
            "\nThe "+GOLD+"desert"+RESET+" began as a dry wasteland, but you, a spirit named "+usernamecolor+", poured forth "+CYAN+"water"+RESET+
            "\nabove and below the sands, and thus, life began to flourish. "+
            "Through your powers, varieties \nof flora and "+CORAL+"fauna"+RESET+" managed to flourish and survive the challenges "+
            "that the "+GOLD+"desert"+RESET+" provides: \nharsh sandstorms and the blistering heat from the golden sun. "+
            "Eventually, you became worshipped \nby the "+GOLD+"desert"+CORAL+" wildlife"+RESET+" as the Spirit of the Springs. "+
            "The "+CYAN+"waters"+RESET+" are your life force and a vital \nresource for all life, especially in the dry ecosystem. "+
            "Without them, life in the \n"+GOLD+"desert"+RESET+" would simply cease to exist."
        };
    };
    public static String[] Intro2() {
        return new String[] {
            "\nRecently, the humans, aided by the thinking steel they call "+GREY+"'robots'"+RESET+", have invaded the "+GOLD+"desert"+RESET+" "+
            "\nto build a massive facility known as the Data Center. Inside, they seek to create "+GREY+"the most intelligent \ncreature "+
            "the world will ever see."+RESET+" But the "+CYAN+"waters"+RESET+" of the "+GOLD+"desert"+RESET+", and all life that thrives there, \nmust be sacrificed to fulfill "+
            "their ambitions. The "+CYAN+"waters"+RESET+" are your life force as well, and as it \nslowly disappears, you begin to feel weak. "+
            "Much of the "+GOLD+"desert "+CORAL+"wildlife"+RESET+" began to suffer from \nlack of food and "+CYAN+"water"+RESET+", habitat loss, and rising temperatures caused "+
            "by the Data Center's construction. ",

            CORAL+"They"+RESET+" soon pray to you:" +
            "\n\n" +
            "'O merciful "+usernamecolor+", hear our prayers, bring "+CORAL+"us"+RESET+" back the "+CYAN+"waters"+RESET+" of "+
            "the "+GOLD+"desert"+RESET+" and end our suffering!'"
        };
    };
    public static String[] Intro3() {
        return new String[] {
            "\nHearing "+CORAL+"their"+RESET+" pleas, you decide to stop this destructive campaign immediately "+
            "at all costs. \nBut you cannot fight alone, as your own strength is not enough to take down the massive infrastructure, "+
            "\nand your efforts will only pollute what's left of the "+GOLD+"desert's"+RESET+" "+CYAN+"waters"+RESET+". So you turn your sight upon your \nhumble "+
            "followers, the "+CORAL+"fauna"+RESET+" of the "+GOLD+"desert"+RESET+".",

            "You began by giving a faithful "+CORAL+"animal"+RESET+" the blessing of strength and protection necessary to "+
            "fight back \nagainst the construction. Meanwhile, other "+CORAL+"animals"+RESET+" are scattered out there, frightened by the "+GREY+
            "cold, \nliving steel."+RESET+" If you manage to gather and bring "+CORAL+"them"+RESET+" under your blessing, the chance for victory \nshall increase "+
            "significantly. However, "+CYAN+"water"+RESET+" remains a necessary currency for the "+CORAL+"animals"+RESET+" to utilize \ntheir newfound strength, "+
            "and you only have a limited amount before it runs out, so you must manage \nthe vital resource strategically.",

            "The "+CORAL+"animals"+RESET+" are the "+GOLD+"desert's"+RESET+" last hope. If "+CORAL+"they"+RESET+" all have fallen, or if you are too late, then "+
            "the \n"+GOLD+"desert"+RESET+" is lost, and what's left will be nothing but a "+GREY+"grey oasis of steel."+RESET,

            "Now go forth, "+usernamecolor+", and fight for the future of the "+GOLD+"sands!"+RESET
        };
    };
    public static void passage(String[] passage) {
        clearScreen();
        for (int i = 0; i < passage.length; i++) {
            System.out.println(passage[i]);
            if (i < passage.length - 1) {
                delay();
            }
        }
        enterCont();
    }
    public void intro() {
        passage(Intro1());
        System.out.println();
        passage(Intro2());
        System.out.println();
        passage(Intro3());
        System.out.println();
    }
    public static final String[] BadEnd = {
        "Alas, the "+CORAL+"last hope of "+GOLD+"the desert"+RESET+" has fallen in battle, and now, none shall be able to halt the \nconstruction "+
        "of the Data Center.",

        "With the completion of the Data Center, the humans successfully gave birth to "+GREY+"the most intelligent \ncreature the world will ever "+
        "see"+RESET+", and in "+GREY+"its"+RESET+" wake, the "+GREY+"artificial intelligence "+RESET+"brought forth the \ntotal drainage of the "+
        ""+CYAN+"waters"+RESET+" and the clearance of the entire "+GOLD+"desert"+RESET+", so no "+CORAL+"wildlife"+RESET+" could interfere \nwith "+
        GREY+"its"+RESET+" operations.",

        "One by one, the flora and "+CORAL+"fauna"+RESET+" of the "+GOLD+"desert"+RESET+" perished in the tides of sand. Engulfed in sorrow and \nguilt, you, "+
        "the Spirit of the Springs, eventually accepted your fate and perished in silence. Now, \nthe "+GOLD+"desert"+RESET+" has become a "+
        "lifeless graveyard, transformed into a "+GREY+"grey oasis of steel."+RESET,

        CORAL+"GAME OVER"+RESET
    };
    public static void badending() {
        passage(BadEnd);
    }
    public static final String[] BadEnd2 = {
        "Despite your efforts, you were unfortunately too late to halt the Data Center's construction. " +
        "With its completion, \nthe humans successfully gave birth to "+GREY+"the most intelligent creature the world will ever "+
        "see"+RESET+", and in "+GREY+"its"+RESET+" wake, \nthe "+GREY+"artificial intelligence "+RESET+"brought forth the total drainage of the "+
        CYAN+"waters"+RESET+" and the clearance of the \nentire "+GOLD+"desert"+RESET+", so no "+CORAL+"wildlife"+RESET+" could interfere with "+
        GREY+"its"+RESET+" operations.",

        "The "+CORAL+"animals"+RESET+" no longer have your blessing, as you have become severely weakened, and none shall be able to \nhalt the "+
        GREY+"artificial intelligence's"+RESET+" deadly protocols.",

        "One by one, the flora and "+CORAL+"fauna"+RESET+" of the "+GOLD+"desert"+RESET+" perished in the tides of sand. Engulfed in sorrow and \nguilt, you, "+
        "the Spirit of the Springs, eventually accepted your fate and perished in silence. Now, \nthe "+GOLD+"desert"+RESET+" has become a "+
        "lifeless graveyard, transformed into a "+GREY+"grey oasis of steel."+RESET, 

        CORAL+"GAME OVER"+RESET
    };
    public static void badending2() {
        passage(BadEnd2);
    }
    public static String[] TrueEnd() {
        return new String[] {
            "\nWith the destruction of the " + GREY + "Data Center's artificial intelligence" + RESET + " and integral components, " +
            "\nthe facility can no longer resume its construction. With the help of the " + CORAL + "animals" + RESET + " you have gathered, " +
            "\nyou managed to release and restore the " + CYAN + "waters" + RESET + " that had been drained to fuel the facility.",

            "Slowly, the " + CYAN + "waters" + RESET + " return, bringing elation and relief to the flora and " + CORAL + "fauna" + RESET + " of the " + GOLD + "golden sands" + RESET + ". " +
            "\nCheers of joy and songs of worship eventually echo throughout the " + GOLD + "desert" + RESET + ", as thanks to you and " +
            "\nyour " + CORAL + "allies'" + RESET + " efforts, their thirst may finally be quenched, and life shall bloom once more in the " +
            "\nonce-barren land. At long last, you may finally put your heart at ease.",

            "Thank you for playing " + GREY + "Grey" + CYAN + " Oasis" + RESET + ", " + usernamecolor + "." +
            "\nUntil we meet again!"
        };
    }
    public static void trueEnding() {
        passage(TrueEnd());
    }
    public static void showStory(String key) {
        switch (key) {
            case "INTRO":
                // new MenuStory().intro();
                break;

            // 1. BETWEEN CAMPS
            case "CAMP_1_CLEAR":
                passage(new String[] {
                    "\nThe scouting machines fall silent beneath the shifting dunes. Ahead, the " + GOLD + "desert" + RESET + " path splits." +
                    "\nYou sense a faint glimmer of pure " + CYAN + "water" + RESET + " to the west, while heavier machinery rumbles along \nthe eastern ridges."
                });
                break;

            case "CAMP_MID_CLEAR":
                passage(new String[] {
                    "\nScrap metal scatters across the sand as another outpost goes dark. The towering silhouette\n of the " +
                    GREY + "Data Center" + RESET + " looms closer on the horizon, drawing the last reserves of " + CYAN + "water" + RESET + " \ntoward its core."
                });
                break;

            // 2. MILESTONES
            case "OASIS_REACHED":
                passage(new String[] {
                    "\nYou arrive at a hidden " + CYAN + "Oasis" + RESET + " untouched by steel. Cool spring " + CYAN + "water" + RESET + " wells up from the earth, " +
                    "\nmending the wounds of your faithful " + CORAL + "companions" + RESET + " before the final push."
                });
                break;

            case "APPROACH_BOSS":
                passage(new String[] {
                    "\nThe air grows scorching hot and thick with static. Before you stands the main intake spire of the " +
                    GREY + "Data Center" + RESET + ", \nguarded by its heaviest excavators and siphons. Everything ends here, " + usernamecolor + "."
                });
                break;

            // 3. ANIMAL JOIN
            case "JOIN_OWL":
                passage(new String[] {
                    "\nFrom a burrow half-buried beneath the scrap, a " + CORAL + "Burrowing Owl" + RESET + " peers out, its eyes still wide from the " +
                    "\nblinding lights of the scouting machines. Hearing your call, it steps into the open and lends its watchful " +
                    "\neyes to guard the " + GOLD + "desert's" + RESET + " remaining " + CORAL + "wildlife" + RESET + "."
                });
                break;

            case "JOIN_SHEEP":
                passage(new String[] {
                    "\nFrom a rocky ridge overlooking the " + GOLD + "desert" + RESET + ", a " + CORAL + "Desert Bighorn Sheep" + RESET + " lowers its mighty horns " +
                    "\nand descends to meet you, ready to charge at the machines that have claimed its mountain " + CYAN + "springs" + RESET + "."
                });
                break;
                
            case "JOIN_TORTOISE":
                passage(new String[] {
                    "\nEmerging from beneath a sandstone ledge, a " + CORAL + "Mojave Desert Tortoise" + RESET + " steps forward, answering your call " +
                    "\nto shield the " + GOLD + "desert's" + RESET + " remaining springs."
                });
                break;

            case "JOIN_PUPFISH":
                passage(new String[] {
                    "\nIn a shallow desert pool, a shimmering " + CORAL + "Desert Pupfish" + RESET + " leaps through the ripples, lending its spirit " +
                    "\nto defend the " + CYAN + "waters" + RESET + " that sustain its kind."
                });
                break;

            case "JOIN_SQUIRREL":
                passage(new String[] {
                    "\nDarting swiftly across the dunes, a " + CORAL + "Mojave Ground Squirrel" + RESET + " answers your blessing, ready to " +
                    "\noutmaneuver the invading machines."
                });
                break;

            // 4. ENDING SELECTOR
            case "BAD_END":
                badending();
                titleText();
                break;

            case "BAD_END100":
                badending2();
                break;

            case "TRUE_END":
                trueEnding();
                titleText();
                break;

            case "PROGRESS":
                showProgress(compRate.getCompletionRate());
                break;
            default:
                break;
        }
    }
    public static void showProgress(int completionRate) {
        passage(new String[] {
            "\nProgress Rate: [" + completionRate + "%]"
        });
    }
    public static void playEnding(boolean isVictory) {
        if (isVictory == false) {
            showStory("BAD_END");
        } else {
            showStory("TRUE_END");
        }
    }
}
