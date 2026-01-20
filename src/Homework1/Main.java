package Homework1;
import java.util.*;

public class Main {
    public String sonnet;
    public Main()
    {
        sonnet = "";
    }

    public Main(String s)
    {
        sonnet = s;
    }

    public void prithee()
    {
        String[] splitSonnet = sonnet.split("\\s+");
//        for(int i = 0; i < splitSonnet.length; i++)
//        {
//            splitSonnet[i] = splitSonnet[i].replace("\n", "");//trim();
//        }
        // System.out.println("THE TOTAL NUMBER OF WORDS IN THE SONNET: " + splitSonnet.length);

        int correct = 0;
        int incorrect = 0;
        while(correct < 3 && incorrect >= 0 && incorrect < 3) { // while no answer is correct and there exists less than 3 incorrect answers, loop
            final int randomStop1 = (int)(Math.random() * (splitSonnet.length - 1));
            final int randomStop2 = (int)(Math.random() * (splitSonnet.length - 1));
            final int randomStop3 = (int)(Math.random() * (splitSonnet.length - 1));
//            System.out.println("The words at these spots are:   " + randomStop1 +splitSonnet[randomStop1] + "      ,       " + randomStop2+splitSonnet[randomStop2] + "      ,       " + randomStop3+splitSonnet[randomStop3]);
//            System.out.println("--------");
            for (int i = 0; i < splitSonnet.length; i++) // -1 ?
            {
                if (i== randomStop1 || i == randomStop2 || i == randomStop3)// if i is at one of the random stopping points
                {
                    String nextWord = splitSonnet[i];
                    if(nextWord.endsWith(",") || nextWord.endsWith("."))
                    {
                        nextWord = nextWord.substring(0, nextWord.length() - 1);
                    }
                    System.out.print("___");

                    //System.out.println("THE NEXT WORD IS: " + nextWord);
                    Scanner input = new Scanner(System.in);
                    String word = input.nextLine();
                    if (!word.equals(nextWord)) {
                        System.out.println("WRONG!");
                        System.out.println("THE CORRECT WORD WAS: " + nextWord);
                        incorrect++;

                        break;
                    } else {
                        System.out.println("CORRECT!");
                        correct++;

                        //i++; // skip and go to next word
                    }
                    System.out.println("INCORRECT: "+ incorrect);
                    System.out.println("CORRECT: " + correct);
                }
//                if(i < splitSonnet.length && Character.isUpperCase(splitSonnet[i+1].charAt(0)))
//                {
//                    System.out.println(splitSonnet[i] + " "); // go to next line if previous word started with a capital letter (doesn't work for city names or people names)
//                }
//                else
                System.out.print(splitSonnet[i] + " ");
            }
        }
    }
}