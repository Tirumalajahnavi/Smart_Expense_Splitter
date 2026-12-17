package ExpenseSplitter;
import java.util.*;
import java.sql.*;

public class add_expense {
    //adding expenses by creating seperate column
    static void adding(String group_name,Scanner sc) throws Exception
    {
        try(Connection con=DBconnection.connection()){
        String desc;
        //to prevent entering duplicate descriptions
        while(true)
        {
            System.out.println("Enter the decription of the expense : ");
            desc=sc.nextLine();
            String Que="SELECT COUNT(*) FROM USER_TAB_COLUMNS WHERE TABLE_NAME=? AND COLUMN_NAME=?";
            try(PreparedStatement p=con.prepareStatement(Que)){
            p.setString(1,group_name);
            p.setString(2,desc);
            try(ResultSet r=p.executeQuery()){
            if(r.next() && r.getInt(1)>0)
            {
                System.out.println("Entered description is already used.Enter another: ");
            }
            else
            {
                break;
            }
        }
        }
        }
        String Query="ALTER TABLE "+group_name+" ADD "+desc+" int ";
        try(PreparedStatement ps=con.prepareStatement(Query)){
        ps.executeUpdate();
        String Query1="UPDATE "+group_name+" SET "+desc+" =0";
        try(PreparedStatement ps1=con.prepareStatement(Query1)){
        ps1.executeUpdate();
        while(true)
        {
            String name;
            //To prevent entering names which is not present in the table
            while(true)
            {
                System.out.println("Enter the name of group member who paid for "+desc);
                name=sc.nextLine();
                String Que1="SELECT COUNT(*) FROM "+group_name+" WHERE names= ?";
                try(PreparedStatement p1=con.prepareStatement(Que1)){
                p1.setString(1,name);
                try(ResultSet r1=p1.executeQuery()){
                if(r1.next() && r1.getInt(1)>0)
                {
                    break;
                }
                else
                {
                    System.out.println("Entered name does not exist in your group.please enter the correct name: ");
                }
            }
            }
            }
            int amount;
            //To prevent entering negative amounts
            while(true)
            {
                System.out.println("Enter the amount that is paid by "+name);
                amount=sc.nextInt();
                if(amount>0)
                {
                    break;
                } 
                else
                {
                    System.out.println("Enter the correct amount: ");
                }
            }
            sc.nextLine();
            String Query2="SELECT "+desc+" FROM "+group_name+" WHERE names=?";
            try(PreparedStatement ps2=con.prepareStatement(Query2)){
            ps2.setString(1,name);
            try(ResultSet rs=ps2.executeQuery()){
            rs.next();
            int prev=rs.getInt(1);
            String Query3="UPDATE "+group_name+" SET "+desc+" = ? WHERE names= ?";
            try(PreparedStatement ps3=con.prepareStatement(Query3)){
            ps3.setInt(1, (amount+prev));
            ps3.setString(2, name);
            ps3.executeUpdate();
            System.out.println("Does any other person paid for "+desc+" (yes/no): ");
            String answer=sc.nextLine();
            if(answer.equalsIgnoreCase("no"))
            {
                break;
            }
        }
        }
        }
        }
    }
    }
    }
    }
}
