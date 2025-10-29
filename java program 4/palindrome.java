class palindrome {
    public static void main(String[] args) {
        String s = "121";
        String rev = new StringBuilder(s).reverse().toString();
        if (rev == s)
            System.out.println("palindrome");
        else
            System.out.println("not palindrome");

    }
}