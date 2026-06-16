import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage

        Scanner scanner =new Scanner(System.in);

        while(true){
            System.out.print("$ ");
            String command=scanner.nextLine();

            if(command.equals("exit")){
                break;
            }

            if (command.startsWith("echo")){
                System.out.println(command.substring(5));
                continue;
            }

            if(command.startsWith("type")){
                String arg=command.substring(5);
                
                if(arg.equals("echo")||arg.equals("exit")||arg.equals("type")){
                    System.out.println(arg+" is a shell builtin");
                }
                else{
                    System.out.println(arg+": not found");
                }
                continue;
            }

            System.out.println(command+": command not found");
        }
    }
}
