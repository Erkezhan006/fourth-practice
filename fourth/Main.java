package fourth;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите тип документа: report / resume / letter / invoice");

        String type = scanner.nextLine().toLowerCase();

        DocumentCreator creator;

        switch (type) {
            case "report":
                creator = new ReportCreator();
                break;
            case "resume":
                creator = new ResumeCreator();
                break;
            case "letter":
                creator = new LetterCreator();
                break;
            case "invoice":
                creator = new InvoiceCreator();
                break;
            default:
                System.out.println("Неизвестный тип документа");
                scanner.close();
                return;
        }

        creator.openDocument();

        scanner.close();
    }
}
