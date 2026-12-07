import java.util.Scanner;

public class MenuStory {
    public static final Scanner scan = new Scanner(System.in);
    public static final String CYAN= "\u001B[38;5;117m";
    public static final String CYAN2= "\u001B[38;5;085m";
    public static final String RESET = "\u001B[0m";
    public static final String GOLD = "\u001B[38;5;222m";
    public static final String CORAL = "\u001B[38;5;210m";
    public static final String GREY = "\u001B[38;5;103m";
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
        delay();
        System.out.print("Press enter to continue...");
        scan.nextLine();
        System.out.print("\033[1A\033[2K");
        System.out.flush();
    }

    public static void enterReturn(){
        delay();
        System.out.print("Press enter to return...");
        scan.nextLine();
        System.out.print("\033[1A\033[2K");
        System.out.flush();
    }

    public static void enterContnoDelay(){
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
            titleText();
            System.out.println("1) Start Game");
            System.out.println("2) Codex");
            System.out.println("0) Quit");
            System.out.print("Choose an option: ");
            int option = -1;
            if (!scan.hasNextInt()) {
                scan.nextLine();
                System.out.println();
                System.out.println("Invalid input.");
                enterContnoDelay();
                continue;
            }

            option = scan.nextInt();
            scan.nextLine();

            if (option == 0 || option == 1 || option == 2) {
                if (option == 0){
                    System.out.println();
                    clearScreen();
                    System.out.println("Farewell, until we meet again...");
                    delay();
                    return false;
                } else if (option == 1){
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
                } else if (option == 2){
                    showCodex();
                }
            } else {
                System.out.println();
                System.out.println("Invalid input.");
                enterContnoDelay();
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
    public static void showCodex() {
        while (true){
            clearScreen();
            int option = -1;
            System.out.println("Codex of"+GOLD+" Desert "+CORAL+"Wildlife"+RESET);
            System.out.println();
            System.out.println("1) Horned Lizards");
            System.out.println("2) Burrowing Owls");
            System.out.println("3) Desert Bighorn Sheep");
            System.out.println("4) Desert Tortoises");
            System.out.println("5) Desert Pupfish");
            System.out.println("6) Ground Squirrels");
            System.out.println("7) Sustainable Development Goals (SDGs)");
            System.out.println("0) Quit");
            System.out.print("Choose an option: ");
            if (!scan.hasNextInt()){
                scan.nextLine();
                System.out.println("Invalid input. Please enter a number.");
                enterContnoDelay();
                continue;
            }
            option = scan.nextInt();
            scan.nextLine();
            switch (option) {
                case 1:
                    showLizardCodex();
                    break;
                case 2:
                    showOwlCodex();
                    break;
                case 3:
                    showSheepCodex();
                    break;
                case 4:
                    showTortoiseCodex();
                    break;
                case 5:
                    showPupfishCodex();
                    break;
                case 6:
                    showSquirrelCodex();
                    break;
                case 7:
                    showSDGRelation();
                    break;
                case 0:
                    titleText();
                    return;
                default:
                    System.out.println("Invalid option. Please choose a valid option.");
                    enterContnoDelay();
                    clearScreen();
            }
        }
    }
    public static void showLizardCodex() {
        clearScreen();
        System.out.println(CORAL+"Flat-Tailed Horned Lizard (Phrynosoma mcallii)"+RESET);
        System.out.println(GOLD+"Description:"+RESET+" A small, desert-dwelling lizard with a flat tail and horn-like projections on its head.");
        System.out.println(GOLD+"Abilities:"+RESET+" Can camouflage itself in the sand and has a venomous bite.");
        System.out.println(GOLD+"Habitat:"+RESET+" Found in arid regions of the desert, often near sandy areas.");
        System.out.println();
        System.out.println(GOLD + "Real-World Impact from Data Center Construction:" + RESET );
        System.out.println("Land clearing for data center construction fragments its sandy habitat," 
                        +" while rising ground \ntemperatures disrupt its natural thermal balance and camouflage.");
        System.out.println();
        enterReturn();
    }
    public static void showOwlCodex() {
        clearScreen();
        System.out.println(CORAL+"Burrowing Owl (Athene cunicularia)"+RESET);
        System.out.println(GOLD+"Description:"+RESET+" A small owl that lives in burrows in the ground, often in open landscapes.");
        System.out.println(GOLD+"Abilities:"+RESET+" Can see in low light and has a sharp talon attack.");
        System.out.println(GOLD+"Habitat:"+RESET+" Found in grasslands, deserts, and other open areas where it can dig burrows.");
        System.out.println();
        System.out.println(GOLD + "Real-World Impact from Data Center Construction:" + RESET );
        System.out.println("Heavy machinery and large-scale land development destroy underground burrows and fragment "
                        +"\nthe open desert ecosystems these owls rely on to nest and hunt.");
        System.out.println();
        enterReturn();
    }
    public static void showSheepCodex() {
        clearScreen();
        System.out.println(CORAL+"Desert Bighorn Sheep (Ovis canadensis nelsoni)"+RESET);
        System.out.println(GOLD+"Description:"+RESET+" A large, muscular sheep with curved horns, adapted to desert environments.");
        System.out.println(GOLD+"Abilities:"+RESET+" Can charge at enemies and has strong defensive capabilities.");
        System.out.println(GOLD+"Habitat:"+RESET+" Found in rocky desert regions, often on cliffs and steep terrain.");
        System.out.println();
        System.out.println(GOLD + "Real-World Impact from Data Center Construction:" + RESET );
        System.out.println("Heavy water extraction for facility cooling depletes scarce desert waterholes, "
                        +"while \nsprawling infrastructure cuts off migration routes between rocky ranges.");
        enterReturn();
    }
    public static void showTortoiseCodex() {
        clearScreen();
        System.out.println(CORAL+"Mojave Desert Tortoise (Gopherus agassizii)"+RESET);
        System.out.println(GOLD+"Description:"+RESET+" A slow-moving reptile with a hard shell, native to the Mojave Desert.");
        System.out.println(GOLD+"Abilities:"+RESET+" Can retreat into its shell for protection and has a strong bite.");
        System.out.println(GOLD+"Habitat:"+RESET+" Found in desert scrublands and sandy areas, often burrowing underground.");
        System.out.println();
        System.out.println(GOLD + "Real-World Impact from Data Center Construction:" + RESET );
        System.out.println("Because it moves slowly and shelters in shallow burrows, it is highly vulnerable to "
                        +"\nconstruction vehicles, habitat loss, and extreme surface heat.");
        System.out.println();
        enterReturn();
    }
    public static void showPupfishCodex() {
        clearScreen();
        System.out.println(CORAL+"Desert Pupfish (Cyprinodon macularius)"+RESET);
        System.out.println(GOLD+"Description:"+RESET+" A small fish that can survive in extreme desert conditions, often in isolated pools.");
        System.out.println(GOLD+"Abilities:"+RESET+" Can survive in high salinity and temperature variations.");
        System.out.println(GOLD+"Habitat:"+RESET+" Found in desert springs, ponds, and other isolated water bodies.");
        System.out.println();
        System.out.println(GOLD + "Real-World Impact from Data Center Construction:" + RESET );
        System.out.println("Pumping groundwater to cool massive AI data centers lowers water tables, " +
                        "threatening to dry up the \nisolated desert springs where pupfish survive.");
        System.out.println();
        enterReturn();
    }
    public static void showSquirrelCodex() {
        clearScreen();
        System.out.println(CORAL+"Mojave Ground Squirrel (Xerospermophilus mohavensis)"+RESET);
        System.out.println(GOLD+"Description:"+RESET+" A small rodent that lives in burrows and is active during the day.");
        System.out.println(GOLD+"Abilities:"+RESET+" Can dig quickly and has sharp teeth for defense.");
        System.out.println(GOLD+"Habitat:"+RESET+" Found in desert grasslands and scrub areas, often near burrows.");
        System.out.println();
        System.out.println(GOLD + "Real-World Impact from Data Center Construction:" + RESET );
        System.out.println("Rising local temperatures and prolonged drought reduce native desert vegetation, "
                        +"\nstarving daytime foragers that depend on scrubland seeds and moisture.");
        System.out.println();
        enterReturn();
    }
    public static void showSDGRelation() {
        clearScreen();
        System.out.println("Our game, "+GREY+"Grey "+CYAN+"Oasis"+RESET+" is aligned with several Sustainable Development Goals (SDGs), including:");
        System.out.println();
        System.out.println(CYAN + "SDG 6 - Clean Water and Sanitation:" + RESET);
        System.out.println("Large-scale cooling and operational water demand in arid regions can strain groundwater "
                + "\nand surface springs vital to desert ecosystems.");
        System.out.println();
        System.out.println(GOLD + "SDG 13 - Climate Action:" + RESET);
        System.out.println("High energy consumption and heat output from expanding AI infrastructure compound "
                + "local heat \nstress and climate pressures in fragile environments.");
        System.out.println();
        System.out.println(CORAL + "SDG 15 - Life on Land:" + RESET);
        System.out.println("Site clearing, heavy machinery, and infrastructure sprawl fragment desert habitats "
                + "and \ndisrupt wildlife movement and survival.");
        System.out.println();
        enterReturn();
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
                    "\nScrap metal scatters across the sand as another outpost goes dark. The towering silhouette \nof the " +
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

            case "JOIN_LIZARD":
                passage(new String[] {
                    "\nSkittering across the warm sand with scales blended into the dunes, a " + CORAL + "Flat-Tailed Horned Lizard" + RESET + " " +
                    "\nanswers your call, ready to strike unseen and defend the " + GOLD + "desert" + RESET + " from invading machines."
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

            default:
                break;
        }
    }
    public static void playEnding(boolean isVictory) {
        if (isVictory == false) {
            showStory("BAD_END");
        } else {
            showStory("TRUE_END");
        }
    }
}
