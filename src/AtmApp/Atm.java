package AtmApp;

public class Atm {
    public static void main(String[] args){
        atmDatabase myDb = new atmDatabase();
        Display display = new Display();
        display.verifyUser(myDb);

        //display.start();
    }
}
/*To Add
    pin change
    transaction details %10s
    admin -> amount transfer toS

learning
    creating a atmDatabase obj in main method -> def constructor->adds all user to list
    verifying by passing ONLY the created atmDatabase obj to the function, that function can access that class method and objects via this obj
    InputMismatchException , input.next() to clear the wrong buffer
 */

