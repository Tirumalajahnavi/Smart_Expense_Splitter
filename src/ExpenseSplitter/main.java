package ExpenseSplitter;
import java.util.*;
public class main
{
    public static void main(String[] args) throws Exception
    {
        Scanner sc=new Scanner(System.in);
        String group_name;
        System.out.println("Enter group name: ");
        group_name=sc.nextLine();
        create_group.creating(group_name);
        create_group.add_members(group_name,sc);
        add_expense.adding(group_name,sc);
        settlements.paid_by_each(group_name);
        settlements.total_bill(group_name);
        sc.close();
    }
}