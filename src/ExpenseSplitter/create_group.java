package ExpenseSplitter;
import java.sql.*;
import java.util.*;
public class create_group
{
    //creating table to store who spent how much
    static void creating(String group_name) throws Exception
    {
        Connection con=DBconnection.connection();
        String Query="Create table "+group_name+"(names varchar2(20) UNIQUE)";
        PreparedStatement ps=con.prepareStatement(Query);
        ps.executeUpdate();
        con.close();
        ps.close();
    }
    //Adding group members by creating rows in the table
    static void add_members(String group_name,Scanner sc) throws Exception
    {
        String Query="INSERT INTO "+group_name+" VALUES (?)";
        try(Connection con=DBconnection.connection();
            PreparedStatement ps=con.prepareStatement(Query))
        {
            while(true)
            {
                String member;
                System.out.println("Enter the name of group member: ");
                member=sc.nextLine();
                ps.setString(1,member);
                ps.executeUpdate();
                System.out.println("Do you want to add another memeber (yes/no):");
                String option=sc.nextLine();
                if(option.equalsIgnoreCase("no"))
                {
                    break;
                }
            }
        }
    }
    static void display(String group_name)throws Exception
    {
        try(Connection con=DBconnection.connection();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("Select * from "+group_name))
        {
            ResultSetMetaData rsmd=rs.getMetaData();
            int count=rsmd.getColumnCount();
            for(int i=1;i<=count;i++)
            {
                System.out.print(rsmd.getColumnName(i)+"   ");
            }
            System.out.println();
            while(rs.next())
            {
                System.out.print(rs.getString(1)+"   ");
                for(int i=2;i<=count;i++)
                {
                    System.out.print(rs.getInt(i)+"   ");
                }
                System.out.println();

            }
        }
        
    }
}