public class Main {

    public static void main(String[] args) {

        int myVariable = 50;
        myVariable++;
        myVariable--;

        System.out.println("This is my variable " + myVariable);
        System.out.println("This is" +
                " still another " +
                "statement.");

        int anotherVariable = 50;
        myVariable--;
        System.out.println("This is my other variable " + myVariable);

        if (myVariable == 0) {
            System.out.println("It's now zero");
        }
    }
}
