package com.easybits.clientapi.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class LogMaskingUtil {

    public String maskEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "***";
        }
        String[] parts = email.split("@", 2);
        String user = parts[0];
        String maskedUser = user.length() <= 2
                ? user.charAt(0) + "***"
                : user.substring(0, 2) + "***";
        return maskedUser + "@" + parts[1];
    }

    public String maskPhone(String phone) {
        if (phone == null || phone.length() < 4) {
            return "***";
        }
        return "***" + phone.substring(phone.length() - 4);
    }

    public String maskTaxId(String taxId) {
        if (taxId == null) {
            return "***";
        }
        String digits = taxId.replaceAll("\\D", "");
        if (digits.length() != 11) {
            return "***";
        }
        return "***." + digits.substring(3, 6) + "." + digits.substring(6, 9) + "-**";
    }

    public String maskCep(String cep) {
        if (cep == null || cep.length() < 4) {
            return "***";
        }
        return cep.substring(0, Math.min(2, cep.length())) + "*****";
    }
}
