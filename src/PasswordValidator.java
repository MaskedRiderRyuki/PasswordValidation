// ดูโจทย์ spec และวิธีทำใน README.md
public class PasswordValidator {

    static final int MIN_LEN = 8;
    static final int MAX_LEN = 20;

    static boolean validate(String pw) {
        // TODO: implement ตาม spec ใน README.md (R1-R6)
        if (pw==null) throw new IllegalArgumentException();

        if(pw.length()<MIN_LEN) return false;

        if(pw.length()>MAX_LEN) return false;

        boolean haslower = false;
        boolean hasupper = false;
        for(int i =0;i < pw.length();i++){
            if(Character.isLowerCase(pw.charAt(i))) haslower = true;
            if(Character.isUpperCase(pw.charAt(i))) hasupper = true;
        }
        return hasupper && haslower;
    }
}
