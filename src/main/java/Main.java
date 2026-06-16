import java.util.Scanner;
import java.io.File;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("$ ");
            String command = scanner.nextLine();

            if (command.equals("exit")) {
                break;
            }

            if (command.startsWith("echo")) {
                System.out.println(command.substring(5));
                continue;
            }

            if (command.startsWith("type")) {

                String arg = command.substring(5);

                if (arg.equals("echo") || arg.equals("exit") || arg.equals("type")) {
                    System.out.println(arg + " is a shell builtin");
                    continue;
                }

                String pathEnv = System.getenv("PATH");
                String[] dirs = pathEnv.split(File.pathSeparator);

                boolean found = false;

                for (String dir : dirs) {

                    File file = new File(dir, arg);

                    if (file.exists() && file.canExecute()) {
                        System.out.println(arg + " is " + file.getAbsolutePath());
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println(arg + ": not found");
                }

                continue;
            }

            String[] parts = command.split(" ");
            String cmd = parts[0];

            String pathEnv = System.getenv("PATH");
            String[] dirs = pathEnv.split(File.pathSeparator);

            boolean executed = false;

            for (String dir : dirs) {

                File file = new File(dir, cmd);

                if (file.exists() && file.canExecute()) {

                    String[] cmdWithPath = parts.clone();
                    cmdWithPath[0] = file.getAbsolutePath();

                    ProcessBuilder pb = new ProcessBuilder(cmdWithPath);
                    pb.inheritIO();

                    Process process = pb.start();
                    process.waitFor();

                    executed = true;
                    break;
                }
            }

            if (executed) {
                continue;
            }

            System.out.println(command + ": command not found");
        }
    }
}