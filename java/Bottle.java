public Account(String requestedName)
{
    if (isAvailable(requestedName))
    {
        username = requestedName;
    }
    else
    {
        int count = 1;

        while (!isAvailable(requestedName + count))
        {
            count++;
        }

        username = requestedName + count;
    }
}

===============================================================================
public String getShortenedName()
{
    String result = "";

    for (int i = 0; i < username.length(); i++)
    {
        if (username.charAt(i) != '-')
        {
            if (i + 1 < username.length() &&
                username.charAt(i + 1) == '-')
            {
                continue;
            }

            result += username.charAt(i);
        }
    }

    return result;
}
========================================================================
public class Bottle
{
    private double capacity;
    private double amount;

    public Bottle(double cap)
    {
        capacity = cap;
        amount = cap;
    }

    public double updateAmount(double used)
    {
        amount = amount - used;

        if (amount < 0.25 * capacity)
        {
            amount = capacity;
        }

        return amount;
    }
}

============================================================
public int moreHistoryThanMathAbsences()
{
    int count = 0;

    for (int i = 0; i < historyList.size(); i++)
    {
        CourseRecord history = historyList.get(i);

        for (int j = 0; j < mathList.size(); j++)
        {
            CourseRecord math = mathList.get(j);

            if (history.getStudentID().equals(math.getStudentID()))
            {
                if (history.getAbsences() > math.getAbsences())
                {
                    count++;
                }
            }
        }
    }

    return count;
}
