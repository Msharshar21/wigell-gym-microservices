package se.wigell.wigell_gym.services;

import org.springframework.stereotype.Service;

@Service
public class CurrencyService {
    private static final double RATE_SEK_TO_EUR = 0.09; // ثابت كما هو مطلوب
    public double toEuro(double sek) {
        return Math.round(sek * RATE_SEK_TO_EUR * 100.0) / 100.0;
    }
}
