import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        clear_terminal();
        
        System.out.println("Which promotion would you like to take over?");
        System.out.println("1. WWE");
        System.out.println("2. WCW");
        System.out.println("3. ECW");
        
        System.out.println("");

        Scanner scanner = new Scanner(System.in);
        int promotion = scanner.nextInt();

        clear_terminal();

        switch(promotion) {
            case 1:
                System.out.println("WWE");
                break;
            case 2:
                System.out.println("WCW");
                break;
            case 3:
                System.out.println("ECW");
                break;
            default:
                main(null);
        }

        display_task_menu(scanner);
    }

    public static void clear_terminal() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void create_schedule() {}

    public static void sign_free_agents() {}

    public static void display_task_menu(Scanner scanner) {
        System.out.println("1. Create Schedule");
        System.out.println("2. Sign Free Agents");

        System.out.println("");

        int menu_task_selection = scanner.nextInt();

        if(menu_task_selection == 1) {
            create_schedule();
        } else if(menu_task_selection == 2) {
            sign_free_agents();
        } else {
            System.out.println("");
            System.err.println("Please enter an integer between 1 and 2.");
            System.out.println("");
            display_task_menu(scanner);
        }
    }
}
