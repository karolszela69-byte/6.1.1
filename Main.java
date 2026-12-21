import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Service s = new Service();
        Scanner scanner = new Scanner(System.in);
        int wybor = -1;

        while (wybor != 0) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Dodaj nowego studenta");
            System.out.println("2 - Wypisz wszystkich studentów");
            System.out.println("3 - Wyszukaj studenta po numerze albumu");
            System.out.println("4 - Usuń studenta (po numerze albumu)");
            System.out.println("5 - Zaktualizuj dane studenta (po numerze albumu)");
            System.out.println("0 - Wyjście");
            System.out.print("Wybierz opcję: ");

            wybor = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (wybor) {
                    case 1:
                        System.out.print("Podaj numer albumu: ");
                        String album = scanner.nextLine();
                        System.out.print("Podaj imię: ");
                        String name = scanner.nextLine();
                        System.out.print("Podaj nazwisko: ");
                        String surname = scanner.nextLine();
                        System.out.print("Podaj wiek: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Podaj datę urodzenia (YYYY-MM-DD): ");
                        String birthDate = scanner.nextLine();

                        s.addStudent(new Student(album, name, surname, age, birthDate));
                        System.out.println("Student dodany.");
                        break;

                    case 2:
                        Collection<Student> students = s.getStudents();
                        System.out.println("\nLista studentów:");
                        for (Student current : students) {
                            System.out.println(current.ToString());
                        }
                        break;

                    case 3:
                        System.out.print("Podaj numer albumu do wyszukania: ");
                        String searchAlbum = scanner.nextLine();
                        Student found = s.findStudentByAlbumNumber(searchAlbum);
                        if (found != null) {
                            System.out.println("Znaleziono: " + found.ToString());
                        } else {
                            System.out.println("Nie znaleziono studenta.");
                        }
                        break;

                    case 4:
                        System.out.print("Podaj numer albumu do usunięcia: ");
                        String delAlbum = scanner.nextLine();
                        if (s.deleteStudentByAlbumNumber(delAlbum)) {
                            System.out.println("Student został usunięty.");
                        } else {
                            System.out.println("Nie znaleziono studenta.");
                        }
                        break;

                    case 5:
                        System.out.print("Podaj numer albumu do aktualizacji: ");
                        String updAlbum = scanner.nextLine();
                        Student existing = s.findStudentByAlbumNumber(updAlbum);
                        if (existing == null) {
                            System.out.println("Nie znaleziono studenta.");
                        } else {
                            System.out.print("Podaj nowe imię: ");
                            String newName = scanner.nextLine();
                            System.out.print("Podaj nowe nazwisko: ");
                            String newSurname = scanner.nextLine();
                            System.out.print("Podaj nowy wiek: ");
                            int newAge = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Podaj nową datę urodzenia (YYYY-MM-DD): ");
                            String newBirthDate = scanner.nextLine();

                            s.updateStudentByAlbumNumber(updAlbum, newName, newSurname, newAge, newBirthDate);
                            System.out.println("Dane zaktualizowane.");
                        }
                        break;

                    case 0:
                        System.out.println("Koniec programu.");
                        break;

                    default:
                        System.out.println("Nieznana opcja.");
                }
            } catch (IOException e) {
                System.out.println("Błąd operacji na pliku: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
