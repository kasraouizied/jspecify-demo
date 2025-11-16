package com.exteam.modern;

import com.exteam.legacy.OldLegacyCode;

public class callUnsafe {
    public static void exemple_call_all_null_methods_safe() {
        User user = new User("zied");
        GetSafeData getSafeCode = new GetSafeData();
        Integer data = getSafeCode.getSafeData("admin");
        if (data != null) {
            System.out.println("Longueur du nom: " + user.getNameLength());
        } else {
            System.err.println("Avertissement: Les données de OldLegacyCode.getUnsafeData(\"admin\") étaient nulles. Utilisation d'un ID par défaut.");
        }
    }

    public static void exemple_call_mix_null_methods_safe_unsafe() {
        User user = new User("zied");
        OldLegacyCode oldLegacyCode = new OldLegacyCode();
        Integer data = oldLegacyCode.getUnsafeData("admin");
        user.findUser(data.toString());
        System.out.println("Longueur du nom: " + user.getNameLength());
    }
}
