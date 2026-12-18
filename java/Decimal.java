class Decimal {

    private final int[] decimalNo = {
        1000, 900, 500, 400,
        100, 90, 50, 40,
        10, 9, 5, 4, 1
    };

    private final String[] romanNo = {
        "M", "CM", "D", "CD",
        "C", "XC", "L", "XL",
        "X", "IX", "V", "IV", "I"
    };
}
    private int decimalInp;

     public Decimal(int decimalInp) {
        this.decimalInp = decimalInp;
    }
    // convert Decimal to Roman
    public String convertDecimal() {

        int number = decimalInp;
        StringBuilder roman = new StringBuilder();
        for (int i = 0; i < decimalNo.length; i++) 
        {
            while (number >= decimalNo[i]) {// check if number is greater than or equal to decimalNo[i]
                number -= decimalNo[i];// subtract decimalNo[i] from number
                roman.append(romanNo[i]);// append romanNo[i] to roman
            }
        }