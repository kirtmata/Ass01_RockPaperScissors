void main() {
//declare variables
    String userAMove;
    String userBMove;
    String userGameChoice = "y";
    Scanner in = new Scanner(System.in);


    do{
        do {
            System.out.println("User A enter your move (r,p,s)");
            userAMove = in.nextLine();
        }
        while (
                !userAMove.equalsIgnoreCase("R") &&
                !userAMove.equalsIgnoreCase("P") &&
                !userAMove.equalsIgnoreCase("S")
        );
        do {
            System.out.println("User B enter your move (r,p,s)");
            userBMove = in.nextLine();
        }
        while (
                (!userBMove.equalsIgnoreCase("R") &&
                        !userBMove.equalsIgnoreCase("P") &&
                        !userBMove.equalsIgnoreCase("S"))
        );

        if (userAMove.equalsIgnoreCase("R")){
            if (userBMove.equalsIgnoreCase("R")){
                System.out.println("Rock vs Rock, it's a tie.");
            } else if (userBMove.equalsIgnoreCase("P")) {
                System.out.println("Paper covers Rock. Player B wins!");
            } else {
                System.out.println("Rock breaks scissors. Player A wins!");
            }
        } else if (userAMove.equalsIgnoreCase("P")) {
            if (userBMove.equalsIgnoreCase("R")){
                System.out.println("Paper covers Rock. Player A wins!");
            } else if (userBMove.equalsIgnoreCase("P")) {
                System.out.println("Paper vs Paper, it's a tie.");
            } else {
                System.out.println("Scissors cut Paper. Player B wins!");
            }
        } else {
            if (userBMove.equalsIgnoreCase("R")){
                System.out.println("Rock breaks Scissors. Player B wins!");
            } else if (userBMove.equalsIgnoreCase("P")) {
                System.out.println("Scissors cut Paper. Player A wins!");
            } else {
                System.out.println("Scissors vs Scissors, it's a tie.");
            }
        }
        System.out.println("Would you like to play again? (Y/N)");
        userGameChoice = in.nextLine();
    }

    while (userGameChoice.equalsIgnoreCase("y"));
}