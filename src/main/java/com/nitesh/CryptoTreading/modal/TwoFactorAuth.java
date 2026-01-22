package com.nitesh.CryptoTreading.modal;

import com.nitesh.CryptoTreading.domain.VerificationType;
import lombok.Data;

@Data
public class TwoFactorAuth {
   private VerificationType sendTo;

    public boolean isEnabled(boolean b) {
        return false;
    }
}
