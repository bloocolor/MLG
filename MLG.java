import java.util.Scanner;

public class MLG {
    public static void main(String[] args){

        // MAD LIBS GAME

        Scanner input = new Scanner(System.in);

        String verb;
        String adjective;
        String noun;
        String adjective1;
        String verb1;
        String adjective2;
        String noun1;

        System.out.println();
        System.out.println("Dave is ___ in New York");
        System.out.print("Enter a verb (action): ");
        verb = input.nextLine();

        System.out.println("While he is at ___ park");
        System.out.print("Enter an adjective (description): ");
        adjective = input.nextLine();

        System.out.println("And when someone ask his name, he said ___");
        System.out.print("Enter a noun (animal or person): ");
        noun = input.nextLine();

        System.out.println("And that someone goes to ___ place");
        System.out.print("Enter an adjective (description): ");
        adjective1 = input.nextLine();

        System.out.println("And this time, Dave is ___");
        System.out.print("And a verb (action): ");
        verb1 = input.nextLine();

        System.out.println("And finally, Dave is ___");
        System.out.print("Enter an adjective (description): ");
        adjective2 = input.nextLine();

        System.out.println("And after what happened, he's meeting with ___");
        System.out.print("Enter a noun (animal or person): ");
        noun1 = input.nextLine();

        System.out.println("Dave is" + verb + " in New York");
        System.out.println("While he is at " + adjective + " park");
        System.out.println("And when someone ask his name, he said " + noun);
        System.out.println("And that someone goes to " + adjective1 + " place");
        System.out.println("And this time, Dave is " + verb1);
        System.out.println("And finally, Dave is " + adjective2);
        System.out.println("And after what happened, he's meeting with " + noun1);

        input.close();

        //If you see some lacking, please tell me so that I can improve myself. Thank you - bloo
    }
}
