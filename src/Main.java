import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<User> listOfUser = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void initialize() {
        listOfUser.add(new User(
                "John",
                "Doe",
                'L',
                "Jl. Merpati No. 1 RT 1 RW 1, Banten",
                "admin",
                "admin"
        ));
    }

    public static void handleLogin() {
        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        try {
            for (User u : listOfUser) {
                try {
                    if (u.login(username, password)) {
                        System.out.println("Selamat Datang " + u.greeting());
                        return;
                    }
                } catch (ExcessiveFailedLoginException e) {
                    System.out.println(e.getMessage());
                    return;
                }
            }
            throw new AuthenticationException("Username / password salah");
        } catch (AuthenticationException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleSignUp() {
        System.out.print("Nama Depan : ");
        String first = sc.nextLine();

        System.out.print("Nama Belakang : ");
        String last = sc.nextLine();

        System.out.print("Jenis Kelamin (L/P) : ");
        char gender = sc.nextLine().toUpperCase().charAt(0);

        System.out.print("Alamat : ");
        String address = sc.nextLine();

        System.out.print("Username : ");
        String username = sc.nextLine();

        for (User u : listOfUser) {
            if (u.getUserName().equals(username)) {
                System.out.println("Username sudah terdaftar");
                return;
            }
        }

        System.out.print("Password : ");
        String password = sc.nextLine();

        if (password.length() < 6 ||
                password.length() > 16 ||
                !password.matches(".*[A-Z].*") ||
                !password.matches(".*[a-z].*") ||
                !password.matches(".*[0-9].*")) {
            System.out.println("Password harus mengandung huruf besar, angka, minimum 6 karakter dan maksimal 16 karakter");
            return;
        }

        listOfUser.add(new User(first, last, gender, address, username, password));
        System.out.println("User berhasil didaftarkan");
    }

    public static void main(String[] args) {
        initialize();
        int pilihan = 0;

        while (true) {
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.print("Pilihan = ");
            pilihan = Integer.parseInt(sc.nextLine());

            switch (pilihan) {
                case 1:
                    System.out.println("Menu Login");
                    handleLogin();
                    break;
                case 2:
                    System.out.println("Menu Sign Up");
                    handleSignUp();
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }

            System.out.println();
        }
    }
}
