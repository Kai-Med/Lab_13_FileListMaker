import javax.sound.sampled.Line;
import java.io.IOException;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main
{
  static ArrayList<String> list = new ArrayList<>();
  static Scanner in = new Scanner(System.in);

  static boolean needsToBeSaved = false;
  static String currentFileName = "";

  public static void main(String[] args) {
      boolean done = false;

      while (!done) {
          System.out.println("\nFILE LIST MAKER");
          System.out.println("A - ADD");
          System.out.println("D - Delete");
          System.out.println("I - Insert");
          System.out.println("M - Move");
          System.out.println("O - Open");
          System.out.println("S - Save");
          System.out.println("C - Clear");
          System.out.println("V - View");
          System.out.println("Q - Quit");

          System.out.print("Enter choice: ");
          String choice = in.nextLine().trim().toUpperCase();

          try {
              switch (choice) {
                  case "A":
                      addItem();
                      break;
                  case "D":
                      deleteItem();
                      break;
                  case "I":
                      insertItem();
                      break;
                  case "M":
                      moveItem();
                      break;
                  case "O":
                      openFile();
                      break;
                  case "S":
                      saveFile();
                      break;
                  case "C":
                      clearList();
                      break;
                  case "V":
                      viewList();
                      break;
                  case "Q":
                      if (!needsToBeSaved || checkSave())
                          done = true;
                      break;
                  default:
                      System.out.println("Invalid choice.");
              }
          } catch (IOException e) {
              System.out.println("File error: " + e.getMessage());
          }
      }
      System.out.println("Goodbye!");
  }

  public static void addItem() {
      System.out.print("Enter item: ");
      list.add(in.nextLine());
      needsToBeSaved = true;
  }

  public static void deleteItem() {
      viewList();

      if (list.isEmpty()) return;

      System.out.print("Enter index to delete: ");
      int index = Integer.parseInt(in.nextLine());

      if (index >= 0 && index < list.size()) {
          list.remove(index);
          needsToBeSaved = true;
      } else
          System.out.print("Enter index: ");

      if (index >= 0 && index <= list.size())
      {
          System.out.print("Enter item: ");
          String item = in.nextLine();
          list.add(index, item);
          needsToBeSaved = true;
      }
      else
      {
          System.out.println("Invalid index.");
      }
  }

  public static void insertItem() {
      viewList();

      System.out.print("Enter index: ");
      int index = Integer.parseInt(in.nextLine());

      if (index >= 0 && index <= list.size()) {
          System.out.print("Enter item: ");
          String item = in.nextLine();
          list.add(index, item);
          needsToBeSaved = true;
      } else
          System.out.println("Invalid index.");
  }

  public static void moveItem() {
      viewList();

      if (list.isEmpty()) return;

      System.out.print("Enter index of item to move: ");
      int oldIndex = Integer.parseInt(in.nextLine());

      System.out.print("Enter new index: ");
      int newIndex = Integer.parseInt(in.nextLine());

      if (oldIndex >= 0 && oldIndex < list.size() &&
              newIndex >= 0 && newIndex < list.size()) {
          String item = list.remove(oldIndex);
          list.add(newIndex, item);
          needsToBeSaved = true;
      } else
          System.out.println("Invalid index.");
  }

  public static void viewList() {
      System.out.println("\nYOUR LIST");

      for (int i = 0; i < list.size(); i++) {
          System.out.println(i + "." + list.get(i));
      }

      if (list.isEmpty())
          System.out.println("List is empty.");
  }

  public static void clearList() {
      if (!list.isEmpty()) {
          list.clear();
          needsToBeSaved = true;
      }
  }
  public static void saveFile() throws IOException {
      if (currentFileName.isEmpty()) {
          System.out.print("Enter filename: ");
          currentFileName = in.nextLine().trim();

          if (!currentFileName.toLowerCase().endsWith(".txt"))
              currentFileName += ".txt";
      }

      Path path = Paths.get(currentFileName);
      Files.write(path, list);

      needsToBeSaved = false;

      System.out.println("File saved: " + currentFileName);
  }

  public static void openFile() throws IOException {
      if (needsToBeSaved) {
          System.out.println("You have unsaved changes.");
          if (!checkSave())
              return;
      }
      System.out.print("Enter filename to open: ");
      String filename = in.nextLine().trim();

      if (!filename.toLowerCase().endsWith(".txt"))
          filename += ".txt";

      Path path = Paths.get(filename);

      ArrayList<String> loadedList =
              new ArrayList<>(Files.readAllLines(path));

      list = loadedList;
      currentFileName = filename;
      needsToBeSaved = false;

      System.out.println("File loaded successfully.");
  }

  public static boolean checkSave() throws IOException
  {
      System.out.print("Save changes? (Y/N/C: ");
      String answer = in.nextLine().trim().toUpperCase();

      if (answer.equals("Y")) {
          saveFile();
          return !needsToBeSaved;
      }
      else if (answer.equals("N")) {
          return true;
      }
      else {
          return false;
      }
  }
}
