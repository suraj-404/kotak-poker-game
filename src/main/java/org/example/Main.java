package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {




        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
    }
}

//
//- A "card" has two properties - "suite" and "rank".
//        - 4 "suites" - "Hearts", "Spades", "Clubs", "Diamonds"
//        - 13 "ranks" - "A" (Ace, 1) , "2", "3", "4", "5", "6", "7", "8", "9", "10", "J" (Jack, 11), "Q" (Queen, 12), "K" (King, 13)
//        - Total possible cards - 13 * 4 = 52 combinations
//  - Input will be in following form : `(suites, rank)`. For e.g. ("Hearts","A") , ("Spades", "10").
//        - Read up here - https://en.wikipedia.org/wiki/Standard_52-card_deck#:~:text=A%20standard%2052%2Dcard%20French,(i.e.%20double%20headed)%20images.
//
//        - A collection of five cards is called a "hand".
//        - A hand can have special characteristics (also called "ranking") like it being a "straight", "flush" etc.
//  - Read up here
//    - https://www.pokernews.com/poker-hands.htm
//        - https://www.uwindsor.ca/humanresources/sites/uwindsor.ca.humanresources/files/poker_hand_rankings_5_x_7_in.pdf
//
//        - TODO:
//        - Define a class "card" which takes "suite" and "rank" as Strings
//  - Define a class "hand" which has following two properties
//    * "cards" = list of 5 cards,
//        * "ranking" = best possible "ranking" (e.g. "straight", "flush")
//        - Write methods to check the following -
//        - getRanking: Method which return the "ranking" of a hand
//        (for now only consider "straight", "flush", "straight-flush", and "none")
//    - You can define the following helper methods:
//        - isFlush: Checks if a given "hand" is a "flush"
//        - isStraight: Checks if a given "hand" is a "straight"
//        - Important Note: While checking for "straight", "A" (Ace) can be used as both 1 or 14
