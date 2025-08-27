import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> todos = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n=== МЕНЮ СПИСКА ДЕЛ ===");
            System.out.println("1. Добавить дело");
            System.out.println("2. Показать все дела");
            System.out.println("3. Удалить дело по номеру");
            System.out.println("4. Удалить дело по названию");
            System.out.println("5. Выход");
            System.out.print("Выберите операцию (1-5): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число от 1 до 5");
                continue;
            }

            switch (choice) {
                case 1 -> addTodo(scanner, todos);
                case 2 -> showTodos(todos);
                case 3 -> deleteTodoByNumber(scanner, todos);
                case 4 -> deleteTodoByText(scanner, todos);
                case 5 -> {
                    running = false;
                    System.out.println("Выход из программы. До свидания!");
                }
                default -> System.out.println("Ошибка: выберите число от 1 до 5");
            }
        }

        scanner.close();
    }

    private static void addTodo(Scanner scanner, List<String> todos) {
        System.out.print("Введите новое дело: ");
        String todo = scanner.nextLine().trim();

        if (todo.isEmpty()) {
            System.out.println("Ошибка: дело не может быть пустым");
            return;
        }

        if (todos.contains(todo)) {
            System.out.println("Ошибка: такое дело уже существует в списке");
            return;
        }

        todos.add(todo);
        System.out.println("Дело добавлено успешно!");
        showTodos(todos);
    }

    private static void showTodos(List<String> todos) {
        if (todos.isEmpty()) {
            System.out.println("Список дел пуст");
            return;
        }

        System.out.println("\n=== ВАШИ ДЕЛА ===");
        for (int i = 0; i < todos.size(); i++) {
            System.out.println((i + 1) + ". " + todos.get(i));
        }
    }

    private static void deleteTodoByNumber(Scanner scanner, List<String> todos) {
        if (todos.isEmpty()) {
            System.out.println("Список дел пуст, нечего удалять");
            return;
        }

        showTodos(todos);
        System.out.print("Введите номер дела для удаления: ");

        try {
            int number = Integer.parseInt(scanner.nextLine());
            if (number < 1 || number > todos.size()) {
                System.out.println("Ошибка: нет дела с номером " + number);
                return;
            }

            String removedTodo = todos.remove(number - 1);
            System.out.println("Дело '" + removedTodo + "' удалено успешно!");
            showTodos(todos);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите корректный номер");
        }
    }

    private static void deleteTodoByText(Scanner scanner, List<String> todos) {
        if (todos.isEmpty()) {
            System.out.println("Список дел пуст, нечего удалять");
            return;
        }

        System.out.print("Введите точный текст дела для удаления: ");
        String todoText = scanner.nextLine().trim();

        if (todoText.isEmpty()) {
            System.out.println("Ошибка: текст не может быть пустым");
            return;
        }

        if (todos.contains(todoText)) {
            todos.remove(todoText);
            System.out.println("Дело '" + todoText + "' удалено успешно!");
            showTodos(todos);
        } else {
            System.out.println("Ошибка: дело с текстом '" + todoText + "' не найдено");
        }
    }
}