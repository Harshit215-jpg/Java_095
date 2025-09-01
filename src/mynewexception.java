public class mynewexception {

    public static void main(String[] args) {
        userdefineexception obj = new userdefineexception();
        try{
            obj.validate(12);
        } catch (InvalidAgeExecption e) {
            System.out.println(e.getMessage());
        }
    }
}
