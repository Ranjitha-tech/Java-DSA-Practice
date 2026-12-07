class Voting {
    public static void main(String[] args) {
        int age = 20;
        String citizenship = "USA";

        if (age >= 18) {
            if (citizenship.equals("USA")) {
                System.out.println("You are eligible to vote.");
            } else {
                System.out.println("You must be a citizen of the USA to vote.");
            }
        } else {
            System.out.println("You must be at least 18 years old to vote.");
        }
    }
}