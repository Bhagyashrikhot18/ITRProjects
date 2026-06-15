package Exception;

public class Voting {

    public static void main(String[] args)  throws Exception {

            int age = 17;
            if (age <= 18) {
                throw new Exception("not valid for voting");
            }
            else{
                System.out.println("valid for voting");
            }

    }
}
