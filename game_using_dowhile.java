import java.util.Scanner;
public class game_using_dowhile {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        System.out.println("Lets play a game!");
        do{
            System.out.println("CHOOSE");
            switch (choice){
                case 1:
                    System.out.println("Satoru Gojo");
                    break;
                case 2:
                    System.out.println("suguru");
                    break;
                case 3:
                    System.out.println("yuji itadori");
                    break;
                case 4:
                    System.out.println("panda");
                    break;
                case 5:
                    System.out.println("megumi");
                    break;
                case 6:
                    System.out.println("nobara");
                    break;



                    
                default:
                    System.out.println("suguna");
                choice = sc.nextInt();
                break;
            
            }
            
        }while(choice <= 0);

        sc.close();
        }

    }
    

