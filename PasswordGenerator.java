package zad1;

import java.util.Random;

public class PasswordGenerator {
    private static final String CHAR = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPRSTUVWXYZ0123456789!@#&()–[{}]:;',?/*~$^+=<>";
    public String generate(int length) {
        Random random = new Random();
        StringBuilder stringbuilder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int RandomChar = random.nextInt(CHAR.length());
            stringbuilder.append(CHAR.charAt(RandomChar));
        }
        return stringbuilder.toString();
    }
}
