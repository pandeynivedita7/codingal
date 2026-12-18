public Round(String[] names)
{
    competitorList = new ArrayList<Competitor>();

    for (int i = 0; i < names.length; i++)
    {
        Competitor c = new Competitor(names[i], i + 1);
        competitorList.add(c);
    }
}
//ArrayList<Competitor> CompetitorList = new ArrayList<Competitor>();


public ArrayList<Match> buildMatches()
{
    ArrayList<Match> matches = new ArrayList<Match>();

    int start = 0;

    // If odd, ignore the best-ranked competitor
    if (competitorList.size() % 2 == 1)
    {
        start = 1;
    }

    int end = competitorList.size() - 1;// last index

    while (start < end)// while start is less than end
    {
        Competitor first = competitorList.get(start);// get the competitor at the start index
        Competitor second = competitorList.get(end);// get the competitor at the end index

        matches.add(new Match(first, second));// add a new match with the two competitors to the matches list

        start++;
        end--;
    }

    return matches;
}
/*
Index:       0   1   2   3   4   5
             A   B   C   D   E   F
             
             A ↔ F
B ↔ E
C ↔ D
Index:       0   1   2   3   4
             A   B   C   D   E
            index 0 ignoreed
            B ↔ E
C ↔ D */




public SumOrSameGame(int numRows, int numCols)
{
    puzzle = new int[numRows][numCols];// create a 2D array with the specified number of rows and columns

    for (int row = 0; row < numRows; row++)// iterate through each row of the puzzle
    {
        for (int col = 0; col < numCols; col++)// iterate through each column of the puzzle
        {
            puzzle[row][col] = (int)(Math.random() * 9) + 1;// assign a random integer between 1 and 9 to the current cell in the puzzle
        }
    }
}

/*0.0<=random()<1.0
math.random()*9+1*/


public boolean clearPair(int row, int col)
{
    int value = puzzle[row][col];

    for (int r = row; r < puzzle.length; r++)
    {
        for (int c = 0; c < puzzle[r].length; c++)
        {
            if (r == row && c == col)
            {
                continue;
            }

            if (puzzle[r][c] == value ||
                puzzle[r][c] + value == 10)
            {
                puzzle[row][col] = 0;
                puzzle[r][c] = 0;

                return true;
            }
        }
    }

    return false;
}



