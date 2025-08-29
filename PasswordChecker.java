public class PasswordChecker {
    protected int minLength, maxRepeat;
    protected boolean isVerified = false;

    public void setMinLength(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException("Недопустимая длина пароля");
        }
        this.minLength = minLength;
        isVerified = true;
    }

    public void setMaxRepeat(int maxRepeat) {
        if (maxRepeat <= 0) {
            throw new IllegalArgumentException("Недопустимое количество повторов символов в пароле");
        }
        this.maxRepeat = maxRepeat;
        isVerified = true;
    }

    public int getMinLength() {
        return minLength;
    }

    public int getMaxRepeat() {
        return maxRepeat;
    }

    boolean isChecked(String pass, int allowCount) {
        int count = 0;
        char prevCh = pass.charAt(0);
        for (char letter : pass.toCharArray()) {
            if (letter == prevCh) {
                count += 1;
            } else {
                count = 1;
            }
            if (count > allowCount) {
                return false;
            }
            prevCh = letter;

        }
        return true;

    }

    boolean verify(String password) {


        if (!isVerified) {
            throw new IllegalStateException("Не заданы параметры создаваемого пароля");
        }
        if (minLength > password.length()) {
            return false;
        }

        if (isChecked(password, getMaxRepeat())) {
            return true;
        } else {
            return false;
        }


    }
}
