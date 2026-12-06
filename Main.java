import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choise;
        String choiseStr;
        //repeat until 4 is entered
        loop: while (true) {

            System.out.println("\n1) Create");
            System.out.println("2) Calculate");
            System.out.println("3) View");
            System.out.println("4) Exit");
            System.out.println("\nInput number from 1 till 4: ");

            choiseStr = sc.nextLine();
            //warns if an incorrect symbol was entered
            try {
                choise = Integer.parseInt(choiseStr);
                if (choise < 1 || choise > 4) {
                    throw new Exception();
                }
            }
            catch (Exception ex) {
                System.out.println("please, input number from 1 till 4");
                continue;
            }

            //number modes
            switch (choise) {
                case 1:
                    create();
                    break;
                case 2:
                    calculate();
                    break;
                case 3:
                    view();
                    break;
                case 4:
                    break loop;
            }
        }

        sc.close();

    }
    //create a binary file
    public static void create() {

        String filename;
        System.out.print("\nInput file name: ");
        filename = sc.nextLine();

        int count;
        String inputStr;

        System.out.print("input count of numbers: ");
        //checks whether the input was a number
        try {
            inputStr = sc.nextLine();
            count = Integer.parseInt(inputStr);
        }
        catch (Exception ex){
            System.out.println("input-output error");
            return;
        }
        //create a file and enter numbers into it
        try {
            DataOutputStream out = new DataOutputStream(
                    new FileOutputStream(filename));

            for (int i = 1; i <= count; i++) {
                System.out.print("input number: ");
                try {
                    inputStr = sc.nextLine();
                    int number = Integer.parseInt(inputStr);
                    out.writeInt(number);
                }
                catch (Exception e) {
                    System.out.println("input-output error");
                    break;
                }
            }

            out.close();
        }
        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

    }
    //delete the number associated with a specific file
    public static void calculate() {
        System.out.println("\nhello from calculate\n");
        String filename, number;
        DataInputStream in = null;
        System.out.print("input file name: ");
        //search a file
        filename = sc.nextLine();
        try {
            in = new DataInputStream(new FileInputStream(filename));
        }
        catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
            return;
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        int i;
        System.out.print("\ninput number: ");
        number = sc.nextLine();
        boolean read = false;
        //checks whether the file is readable
        while (!read) {
            try {
                i = in.readInt();
                numbers.add(i);
            }
            catch (EOFException e) {
                read = true;
            }
            catch (IOException e) {
                System.out.println("bad file format, not all numbers has been read succesfully");
                break;
            }
        }
        try {
            in.close();
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
        //delete a number
        try {
            int delete = Integer.parseInt(number);
            ArrayList<Integer> writer = new ArrayList<>();
            for (int j : numbers) {
                if (j != delete) {
                    writer.add(j);
                }
            }

            DataOutputStream out = new DataOutputStream( new FileOutputStream(filename));
            for (int j : writer) {
                out.writeInt(j);
            }
            out.close();
        }
        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }


    }
    //outputs the file content
    public static void view() {
        String filename;
        DataInputStream in = null;
        int i = 0;

        System.out.print("\nInput file name: ");
        filename = sc.nextLine();
        //search a file
        try {
            in = new DataInputStream(new FileInputStream(filename));
        }
        catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
            return;
        }

        System.out.print("\nContent of file: ");
        boolean EOF = false;
        //checks whether the file is readable and outputs the file content
        while (!EOF) {
            try {
                i = in.readInt();
                System.out.print(i + " ");
            }
            catch (EOFException e) {
                EOF = true;
            }
            catch (IOException e) {
                System.out.println("bad file format, not all numbers has been read succesfully");
                break;
            }
        }

        try {
            in.close();
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
    }


}
