package Homework1;

import java.util.*;

public class MainTest{

    public static void main(String[] args)
    {
        String test1 = "Two households, both alike in dignity,\n" +
                "In fair Verona, where we lay our scene,\n" +
                "From ancient grudge break to new mutiny,\n" +
                "Where civil blood makes civil hands unclean.\n" +
                "From forth the fatal loins of these two foes\n" +
                "A pair of star-cross'd lovers take their life;\n" +
                "Whose misadventured piteous overthrows\n" +
                "Do with their death bury their parents' strife.\n" +
                "The fearful passage of their death-mark'd love,\n" +
                "And the continuance of their parents' rage,\n" +
                "Which, but their children's end, nought could remove,\n" +
                "Is now the two hours' traffic of our stage;\n" +
                "The which if you with patient ears attend,\n" +
                "What here shall miss, our toil shall strive to mend.\n";

        String test2 = "Who will believe my verse in time to come,\n" +
                "If it were fill'd with your most high deserts?\n" +
                "Though yet, heaven knows, it is but as a tomb\n" +
                "Which hides your life and shows not half your parts.\n" +
                "If I could write the beauty of your eyes\n" +
                "And in fresh numbers number all your graces,\n" +
                "The age to come would say 'This poet lies:\n" +
                "Such heavenly touches ne'er touch'd earthly faces.'\n" +
                "So should my papers yellow'd with their age\n" +
                "Be scorn'd like old men of less truth than tongue,\n" +
                "And your true rights be term'd a poet's rage\n" +
                "And stretched metre of an antique song:\n" +
                "\u2003But were some child of yours alive that time,\n" +
                "\u2003You should live twice; in it and in my rhyme.";
//        Main check1 = new Main(test1);
//        check1.prithee();

        Main check2 = new Main(test2);
        check2.prithee();
    }
}