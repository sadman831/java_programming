public class StringInputConsole {
    public static void main(String[] args) {
        
        // Console object theke readLine() call kora
        String username = System.console().readLine("Enter username: ");
        
        // readPassword() char array return kore, so etake String e convert korte hoy
        char[] passwordArray = System.console().readPassword("Enter password: ");
        String password = new String(passwordArray);
        
        System.out.println("Username is: " + username);
        System.out.println("Password length: " + password.length());
    }
}