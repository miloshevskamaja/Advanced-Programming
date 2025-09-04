package aud7.ddv;

public class AccountNotAllowedException extends Exception {
    public AccountNotAllowedException(int amount) {
        super(String.format("Receipt with amount %d is not allowed to be scanned",amount));
    }
}
