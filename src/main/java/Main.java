import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("[A]dd");
        System.out.println("[D]elete");
        System.out.println("[I]nsert");
        System.out.println("[P]rint");
        System.out.println("[Q]uit");
        while(true) {

            String menuChoice = SafeInput.getRegExString(in, "Enter Your Choice [A,D,I,P,Q]", "^[AaDdIiPpQq]$");


            switch (menuChoice.toLowerCase()) {
                case "a":
                    add();
                    break;
                case "d":
                    delete();
                    break;
                case "i":
                    insert();
                    break;
                case "p":
                    print();
                    break;
                case "q":
                    quit();
                    break;
            }
        }
    }
    private static void add(){
        System.out.println("Add");
        list.add(SafeInput.getNonZeroLenString(in, "Enter A String"));
    }
    private static void delete(){
        System.out.println("Delete");
        print();
        list.remove(SafeInput.getRangedInt(in, "Enter the index to remove", 0, list.size()-1));
    }
    private static void insert(){
        System.out.println("Insert");
        list.add( SafeInput.getRangedInt(in, "Enter the index to insert into",0, list.size()-1),SafeInput.getNonZeroLenString(in, "Enter A String"));
    }
    private static void print(){
        for(int i = 0; i < list.size(); i++){
            System.out.println("["+i+"] "+list.get(i));
        }
    }
    private static void quit(){
        if(SafeInput.YNConfirm(in, "Do you want really want to quit?")){
            System.exit(0);
        }
    }

}
