public class userdefineexception {

    public void validate(int age) throws InvalidAgeExecption {
        if (age < 10 ){
            throw new InvalidAgeExecption("Invalid Age");
        }
        else System.out.println("Elegible is vote");
    }
}
