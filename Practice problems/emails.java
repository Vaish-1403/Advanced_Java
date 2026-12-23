import java.util.*;
import java.util.regex.*;
public class Main {
    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      StringBuilder para= new StringBuilder();

      while(sc.hasNextLine()){
        String line=sc.nextLine();  
    if(line.isEmpty())
      break;

      para.append(line).append(" ");
      }
       Pattern p = Pattern.compile(
            "\\b[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}\\b"
        );
       Matcher m = p.matcher(para.toString());
         ArrayList<String> emails = new ArrayList<>();
          while (m.find()) {
            emails.add(m.group());
        }
         System.out.println("Email IDs: " + emails);
      String result=para.toString().replaceAll("\\b[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}\\b"," ");
      System.out.print("The para without email...."+result);
    }
}
