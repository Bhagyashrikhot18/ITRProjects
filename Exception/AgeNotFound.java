package Exception;

 class AgeNotFound extends Exception {
    public static void main(String[] args)throws AgeNotFound {
        int age=17;
        if(age<=18){
            throw new AgeNotFound();
        }
        else{
            System.out.println("valid");
        }
    }
}
