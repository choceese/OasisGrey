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
                // new MenuStory().intro();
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
    public static void passageIntro(String[] passage) {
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
        passageIntro(Intro1());
        System.out.println();
        passageIntro(Intro2());
        System.out.println();
        passageIntro(Intro3());
        System.out.println();
    }
    public static final String[] BadEnd1 = {
        "Alas, the "+CORAL+"last hope of "+GOLD+"the desert"+RESET+" has fallen in battle, and now, none shall be able to halt the \nconstruction "+
        "of the Data Center.",

        "With the completion of the Data Center, the humans successfully gave birth to "+GREY+"the most intelligent \ncreature the world will ever "+
        "see"+RESET+", and in "+GREY+"its"+RESET+" wake, the "+GREY+"artificial intelligence "+RESET+"brought forth the \ntotal drainage of the "+
        ""+CYAN+"waters"+RESET+" and the clearance of the entire "+GOLD+"desert"+RESET+", so no "+CORAL+"wildlife"+RESET+" could interfere \nwith "+
        GREY+"its"+RESET+" operations.",

        "One by one, the flora and "+CORAL+"fauna"+RESET+" of the "+GOLD+"desert"+RESET+" perished in the tides of sand. Engulfed in sorrow and \nguilt, you, "+
        "the Spirit of the Springs, eventually accepted your fate and perished in silence. Now, \nthe "+GOLD+"desert"+RESET+" has become a "+
        "lifeless graveyard, transformed into a "+GREY+"grey oasis of steel."+RESET
    };
    public static void passageBadEnd1(String[] passage) {
        clearScreen();
        for (int i = 0; i < passage.length; i++) {
            System.out.println(passage[i]);
            if (i < passage.length - 1) {
                delay();
            }
        }
        enterCont();
    }
    public static void badending1() {
        passageIntro(BadEnd1);
    }
}
