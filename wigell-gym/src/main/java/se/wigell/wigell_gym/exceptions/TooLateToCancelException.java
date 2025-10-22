package se.wigell.wigell_gym.exceptions;
public class TooLateToCancelException extends RuntimeException {
    public TooLateToCancelException(String msg){ super(msg); }
}