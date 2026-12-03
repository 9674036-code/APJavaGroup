package LinkedList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);
    public static void main(String args[]){
        String filePath="/Users/9674036/Downloads/LinkedList/laptop_price.csv";
        ArrayList <String[]> laptops = new ArrayList();
        int lineNum;
        int columnNum;
        System.out.println("How many lines do you want to read");
        while(true){
            try{
                lineNum=Integer.parseInt(input.nextLine());
                System.out.println("Which column do you want to sort?");
                columnNum=Integer.parseInt(input.nextLine());
                break;
            }catch (Exception e){
                System.out.println("input an integer");
            }
        }   
        try{
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line=br.readLine();

            for(int i = 0 ; i<lineNum && line!=null; i++){
                String [] column = line.split(",");
                if (line.length()>columnNum-1){
                    laptops.add(column);
                }
                line=br.readLine();
            }
            br.close();

        }catch(IOException e){
            e.printStackTrace();
        }
        System.out.println(laptops);
    }
}   
