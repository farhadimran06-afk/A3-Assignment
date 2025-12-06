public class Newpeople
{
    protected String fullName;
    protected int regNumber;
    protected String email;

    /**
     * Constructor
     * @param fn Full name
     * @param rn Registration number
     * @param email Email id
     */
    public Newpeople(String fn, int rn, String email)
    {
        this.fullName = fn;
        this.regNumber = rn;
        this.email = email;
    }

    public Newpeople() {
    }

    //Getter methods for Encapsulation
    /**
     * @return returns the full name
     */

    public String getFullName()

    {
        return fullName;
    }

    /**
     * @return returns the registration no.
     */

    public int getRegistrationNumber()
    {
        return regNumber;
    }

    /**
     * @return returns the email id
     */

    public String getEmail()
    {
        return email;
    }

    /**
     * standard string description
     */

    public String toString()
    {
        return "University Member : " + fullName + " ( " + regNumber + " )";
    }
}