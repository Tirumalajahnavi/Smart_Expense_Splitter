package ExpenseSplitter;
import java.sql.*;

public class settlements {
    static void paid_by_each(String group_name) throws Exception
    {
        try(Connection con=DBconnection.connection())
        {
            String Que="SELECT COUNT(*) FROM USER_TAB_COLUMNS WHERE TABLE_NAME=? AND COLUMN_NAME=?";
            try(PreparedStatement p=con.prepareStatement(Que)){
                p.setString(1,group_name);
                p.setString(2,"total");
                try(ResultSet r=p.executeQuery())
                {
                    r.next();
                    if(r.getInt(1)==0)
                    {
                        String Query="ALTER TABLE "+group_name+" ADD total int";
                        try(PreparedStatement ps=con.prepareStatement(Query)){
                        ps.executeUpdate();
                    }
                    }
                }
            }
            String Query1="SELECT * FROM "+group_name;
            try(PreparedStatement ps1=con.prepareStatement(Query1);
                ResultSet rs=ps1.executeQuery()){
                ResultSetMetaData rsmd=rs.getMetaData();
                int count=rsmd.getColumnCount();
                int sum=0;
                while(rs.next())
                {
                    sum=0;
                    for(int i=1;i<=count;i++)
                    {
                        String column=rsmd.getColumnName(i);
                        if(!column.equalsIgnoreCase("names") && !column.equalsIgnoreCase("total"))
                        {
                            sum=sum+rs.getInt(i);
                        }
                    }
                    String Query2="UPDATE "+group_name+" SET total=? WHERE names=?";
                    try(PreparedStatement ps2=con.prepareStatement(Query2))
                    {
                        ps2.setInt(1, sum);
                        ps2.setString(2,rs.getString(1));
                        ps2.executeUpdate();
                    }
                }
                create_group.display(group_name);
                try(ResultSet rs1=ps1.executeQuery()){
                    while(rs1.next())
                    {
                        System.out.println(rs1.getString(1)+" Paid total of "+rs1.getInt("total"));
                    }
                }

            }
        }
    }
    static void total_bill(String group_name) throws Exception
    {
        try(Connection con=DBconnection.connection())
        {
            String Query="SELECT SUM(total) FROM "+group_name;
            try(PreparedStatement ps=con.prepareStatement(Query);
                ResultSet rs=ps.executeQuery()){
                    rs.next();
                    System.out.println("The total bill is: "+rs.getInt(1));
                    String Query1="SELECT COUNT(*) FROM "+group_name;
                    try(PreparedStatement ps1=con.prepareStatement(Query1);
                        ResultSet rs1=ps1.executeQuery()){
                        rs1.next();
                        if(rs1.getInt(1)>0)
                        {
                            System.out.println("The bill for each person is: "+(rs.getInt(1)/rs1.getInt(1)));
                        }
                        else
                        {
                            System.out.println("The group is empty.");
                        }
                    }
                }
        }
    }
}
