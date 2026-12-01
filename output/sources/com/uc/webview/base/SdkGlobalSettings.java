package com.uc.webview.base;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@com.uc.webview.base.annotations.Interface
public class SdkGlobalSettings {

    @com.uc.webview.base.annotations.Interface
    public interface Interface {
        String get(int i12);

        Map<Integer, String> getModified();

        boolean isAccessible(int i12, String str);

        boolean set(int i12, String str);
    }

    public static String[] getSdkSettingKeys() {
        return KeyIdMap.f49143a;
    }

    public static String getUniqueId() {
        return "a7867db4574f5aa1a129de32874c7ba69731a4f2";
    }

    public static boolean isAccessible(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return isAccessibleExactMatch(str, str2);
    }

    private static boolean isAccessibleExactMatch(String str, String str2) {
        for (String str3 : str2.split("\\^\\^")) {
            if (str.equals(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    public static Interface switchToCore(Interface r1) {
        return m.switchToCore(r1);
    }
}
