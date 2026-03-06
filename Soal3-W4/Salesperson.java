public class Salesperson implements Comparable<Salesperson>
{
    private String firstName, lastName;
    private int totalSales;

    //------------------------------------------------------
    // Constructor
    //------------------------------------------------------
    public Salesperson(String first, String last, int sales)
    {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    //-------------------------------------------
    // Returns the sales person as a string.
    //-------------------------------------------
    public String toString()
    {
        return lastName + ", " + firstName + ": \t" + totalSales;
    }

    //-------------------------------------------
    // Returns true if the sales people have
    // the same name.
    //-------------------------------------------
    public boolean equals(Object other)
    {
        Salesperson otherPerson = (Salesperson) other;

        return lastName.equals(otherPerson.getLastName()) &&
               firstName.equals(otherPerson.getFirstName());
    }

    //--------------------------------------------------
    // Order is based on total sales with name breaking tie
    //--------------------------------------------------
    public int compareTo(Salesperson otherPerson)
    {
        int result;

        // compare total sales
        result = totalSales - otherPerson.getSales();

        // if sales are equal, compare last names
        if (result == 0)
        {
            result = lastName.compareTo(otherPerson.getLastName());

            // if last names also equal, compare first names
            if (result == 0)
            {
                result = firstName.compareTo(otherPerson.getFirstName());
            }
        }

        return result;
    }

    //-------------------------
    // First name accessor.
    //-------------------------
    public String getFirstName()
    {
        return firstName;
    }

    //-------------------------
    // Last name accessor.
    //-------------------------
    public String getLastName()
    {
        return lastName;
    }

    //-------------------------
    // Total sales accessor.
    //-------------------------
    public int getSales()
    {
        return totalSales;
    }
}
