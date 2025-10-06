public class PhoneExampleTest {
    private static PhoneExample phoneExample;
    public static final String[] validPhone = new String[] {"(84)-(0978489648)", "(84)-(0363173800)"};
    public static final String[] invalidPhone = new String[] {"(a8)-(22222222)", "(84)-(22b22222)", "(84)-(9978489648)"};

    public static void main(String[] args) {
        phoneExample = new PhoneExample();
        for (String phone : validPhone) {
            boolean isvalid = phoneExample.validate(phone);
            System.out.println("Phone number is " + phone + " is valid " + isvalid);
        }
        for (String phone : invalidPhone) {
            boolean isvalid = phoneExample.validate(phone);
            System.out.println("Phone number is " + phone + " is valid: " + isvalid);
        }
    }
}
