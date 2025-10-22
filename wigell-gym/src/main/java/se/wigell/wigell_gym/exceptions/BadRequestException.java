package se.wigell.wigell_gym.exceptions;
public class BadRequestException extends RuntimeException {
    public BadRequestException(String msg){ super(msg); }
}