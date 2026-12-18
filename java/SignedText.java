public class SignedText
{
    private String firstName;
    private String lastName;

    public SignedText(String first, String last)
    {
        firstName = first;
        lastName = last;
    }

    public String getSignature()
    {
        if (firstName.equals(""))
        {
            return lastName;
        }
        else
        {
            return firstName.substring(0, 1) + "-" + lastName;
        }//SignedText st = new SignedText("henri", "dubois");h-dubois
    }

    public String addSignature(String text)
    {
        String signature = getSignature();

        if (text.endsWith(signature))
        {
            return text;
        }
        else if (text.startsWith(signature))
        {
            return text.substring(signature.length()) + signature;
        }
        else
        {
            return text + signature;
        }
    }
}