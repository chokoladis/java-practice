package ToDoList;

import java.util.ArrayList;
import java.util.Scanner;

class Main {

  final int ADD = 1;
  final int UPDATE = 2;
  final int DELETE = 3;
  final int LOOK_ALL = 4;

  private ArrayList<String> List;

  public Main() {
    List = new ArrayList<String>();
  }

  void main() {

    IO.println(String.format("Hello and welcome!"));

    showMenu();
  }

  void showMenu()
  {
    Scanner scanner = new Scanner(System.in);

    while(true) {
      IO.println(String.format("-------\nMenu\n1-add task\n2-update\n3-delete\n4-view all tasks\n{empty}-exit\n"));

      String command = scanner.nextLine();

      if (command.isEmpty())
        break;

      try {
        switch (Integer.parseInt(command))
        {
          case ADD:
            writeTask(scanner);
            break;
          case UPDATE:
            updateTask(scanner);
            break;
          case DELETE:
            deleteTask(scanner);
            break;
          case LOOK_ALL:
            getAllTasks();
            break;
          default:
            IO.println("Error: incorrect code");
            break;
        }
      } catch (Throwable error) {
        IO.println("Error, try again: " + error.toString());
      }
    }

    IO.println("Bye и Всего ХОРО-ШЕ-ГО");
  }

  void writeTask(Scanner scanner)
  {
    IO.println("Write the task \n");
    String task = scanner.nextLine();

    List.add(task);
  }

  void getAllTasks()
  {
    IO.println(String.format("All tasks: \n"));

    for (int i = 0; i < List.size(); i++) {
      IO.println(String.format("%d - %s", i, List.get(i)));
    }
  }

  void updateTask(Scanner scanner)
  {
    IO.println("Choose the task");
    getAllTasks();

    try {
      Integer taskId = Integer.parseInt(scanner.nextLine());
      IO.println(taskId);
      IO.println("Set new value");
      String taskName = scanner.nextLine();
      List.set(taskId, taskName);
    } catch (Error|Exception error) {
      IO.println("Exception!");
    }
  }

  void deleteTask(Scanner scanner)
  {
    IO.println("Choose the task for delete");
    getAllTasks();

    try {
      String taskId = scanner.nextLine();
      List.remove(taskId);
    } catch (Error|Exception error) {
      IO.println("Exception! "+ error.getMessage());
    }

  }
}