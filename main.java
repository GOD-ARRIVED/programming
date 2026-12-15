import java.util.Scanner;

public class bookOrder
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        bookPrice latest = null;
        int choice = 0;

        while (choice != 3)
        {
            System.out.println();
            System.out.println("1. Create a transaction");
            System.out.println("2. Show the latest receipt");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1)
            {
                bookPrice created = readOrder(input);
                if (created != null)
                {
                    latest = created;
                    System.out.println("Transaction saved.");
                }
            }
            else if (choice == 2)
            {
                if (latest == null)
                {
                    System.out.println("No transaction exists yet.");
                }
                else
                {
                    latest.printReceipt();
                }
            }
            else if (choice == 3)
            {
                System.out.println("Goodbye.");
            }
            else
            {
                System.out.println("Unknown menu number. Please choose 1, 2 or 3.");
            }
        }
        input.close();
    }

    private static bookPrice readOrder(Scanner input)
    {
        System.out.print("Customer name: ");
        String Customer = input.nextLine();

        System.out.print("Quantity (1-3): ");
        int quantity = input.nextInt();
        if (quantity < 1 || quantity > 3)
        {
            System.out.println("Rejected: quantity must be 1, 2 or 3.");
            return null;
        }

        System.out.print("Discount (1 = yes, 0 = no): ");
        int discount = input.nextInt();
        if (discount != 0 && discount != 1)
        {
            System.out.println(" discount choice must be 0 or 1.");
            return null;
        }

        return new bookPrice(Customer, quantity, discount == 1);
    }
}
