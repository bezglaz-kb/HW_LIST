import java.util.*;

public class Main {
    static List<String> toDoList = new ArrayList();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isWork = true;
        while (isWork) {
            printMenu();
            int choose = Integer.parseInt(scanner.nextLine());
            switch (choose) {
                case 0:
                    isWork = false;
                    break;
                case 1:
                    System.out.println();
                    System.out.print("Введите название задачи: ");
                    String input = scanner.nextLine();
                    toDoList.add(input);
                    System.out.print("Добавлено!");
                    printToDoList();
                    break;
                case 2:
                    printToDoList();
                    break;
                case 3:
                    System.out.println();
                    System.out.print("Введите номер для удаления: ");
                    int numDel = Integer.parseInt(scanner.nextLine());
                    if (numDel > 0 && numDel <= toDoList.size()) {
                        toDoList.remove(numDel - 1);
                        System.out.print("Удалено!");
                    } else {
                        System.out.print("Задача не найдена!");
                    }
                    printToDoList();
                    break;
                case 4:
                    System.out.println();
                    System.out.print("Введите задачу для удаления: ");
                    String taskDel = scanner.nextLine();
                    if (toDoList.remove(taskDel)) {
                        System.out.print("Удалено!");
                    } else {
                        System.out.print("Задача не найдена!");
                    }
                    printToDoList();
                    break;
                case 5:
                    System.out.println();
                    System.out.print("Введите ключевое слово для удаления: ");
                    String wordDel = scanner.nextLine().toLowerCase();
                    boolean removed = toDoList.removeIf(task -> task.toLowerCase().contains(wordDel));
                    if (removed) {
                        System.out.printf("Задачи, содержащие ''%s'', удалены!\n", wordDel);
                    } else {
                        System.out.print("Задач с таким словом не найдено!");
                    }
                    printToDoList();
                    break;
                default:
                    System.out.println("Некорректный ввод");
            }
        }
    }

    public static void printMenu() {
        System.out.println();
        System.out.print("Выберите операцию:\n" +
                "0. Выход из программы\n" +
                "1. Добавить дело\n" +
                "2. Показать дела\n" +
                "3. Удалить дело по номеру\n" +
                "4. Удалить дело по названию\n" +
                "5. Удалить дело по ключевому слову\n" +
                "Ваш выбор: ");
    }

    public static void printToDoList() {
        System.out.println();
        System.out.println("Ваш список дел: ");
        Iterator<String> it = toDoList.iterator();
        int i = 1;
        while (it.hasNext()) {
            System.out.println(i + ". " + it.next());
            i++;
        }
    }
}
