//Ethan Tang | 4B
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static Scanner input = new Scanner(System.in);
    public static void main(String args[]){
        System.out.println("Working Directory: " + System.getProperty("user.dir"));
        String filePath="laptop_price.csv";
        Deque<String> laptops = new Deque<>();
        int lineNum;
        int columnNum;
        System.out.println("How many lines do you want to read?");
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
            line=br.readLine();

            for(int i = 0 ; i<lineNum && line!=null; i++){
                String column = line.split(",")[columnNum-1];
                if (line.length()>columnNum-1){
                    laptops.push(column);
                }
                line=br.readLine();
            }
            br.close();

        }catch(IOException e){
            e.printStackTrace();
        }
        System.out.println("Enter the number of laptops to remove: (If none, return 0)");
        while(true){
            try{
                int remove=Integer.parseInt(input.nextLine());
                if (remove>lineNum){
                    throw new Exception();
                }
                for (int i = 0; i < remove; i++){
                    laptops.pop();
                }
                break;
            }catch (Exception e){
                System.out.println("input a valid integer not greater than the number of laptops");
            }
        }
        double ans = Double.parseDouble(laptops.peekStart());
        for(int i = 1; i < laptops.size(); i++){
            if(Double.parseDouble(laptops.peekStart())<ans){
                ans = Double.parseDouble(laptops.peekStart());
            }
            laptops.remove();
        } 
        System.out.println("The lowest price is: "+ans); 
    }
}   
