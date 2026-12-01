package com.uc.webview.export.extension;

import com.uc.webview.base.KeyIdMap;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class GlobalSettings extends com.uc.webview.base.GlobalSettings {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @Deprecated
    public static final int BUSINESS_INFO_TYPE_ACCESSIBLE_LIST = 1;

    @Deprecated
    public static final int BUSINESS_INFO_TYPE_CDPARAM = 2;
    public static final int SETTINGS_TYPE_BOOL = 0;
    public static final int SETTINGS_TYPE_FLOAT = 2;
    public static final int SETTINGS_TYPE_INT = 1;
    private static final int SETTINGS_TYPE_LIST = 4;
    public static final int SETTINGS_TYPE_STRING = 3;
    private static final GlobalSettings sInstance = new GlobalSettings();

    public static boolean containsKey(String str) {
        return KeyIdMap.getId(str) >= 0;
    }

    public static String get(String str, String str2) {
        return com.uc.webview.base.GlobalSettings.get(KeyIdMap.getId(str), str2);
    }

    public static boolean getBoolValue(String str) {
        return com.uc.webview.base.GlobalSettings.getBoolValue(KeyIdMap.getId(str));
    }

    public static List<String> getCoreCareSettingKeys(int i12) {
        int[] iArr = c.f49301a[i12];
        int i13 = iArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i14 = iArr[0]; i14 < i13; i14++) {
            arrayList.add(KeyIdMap.f49143a[i14]);
        }
        return arrayList;
    }

    public static float getFloatValue(String str) {
        return com.uc.webview.base.GlobalSettings.getFloatValue(KeyIdMap.getId(str));
    }

    public static String[] getInitKeyList() {
        return KeyIdMap.f49144b;
    }

    public static int getIntValue(String str) {
        return com.uc.webview.base.GlobalSettings.getIntValue(KeyIdMap.getId(str));
    }

    public static String getStringValue(String str) {
        return com.uc.webview.base.GlobalSettings.getStringValue(KeyIdMap.getId(str));
    }

    public static boolean isAccessible(String str, String str2) {
        return com.uc.webview.base.GlobalSettings.isAccessible(KeyIdMap.getId(str), str2);
    }

    public static boolean isRunningInWebViewSdk() {
        return getBoolValue(SettingKeys.IsRunningInWebViewSdk);
    }

    public static Set<String> keySet() {
        String[] strArr = KeyIdMap.f49143a;
        return q.f49236a.keySet();
    }

    public static GlobalSettings set(String str, boolean z12) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), z12);
        return sInstance;
    }

    @Deprecated
    public static void setBoolValue(String str, boolean z12) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), z12);
    }

    @Deprecated
    public static void setFloatValue(String str, float f12) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), f12);
    }

    @Deprecated
    public static void setIntValue(String str, int i12) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), i12);
    }

    @Deprecated
    public static void setStringValue(String str, String str2) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), str2);
    }

    public static void setValue(String str, String str2) {
        com.uc.webview.base.GlobalSettings.setValue(KeyIdMap.getId(str), str2);
    }

    public static boolean containsKey(int i12, String str) {
        int[] iArr = c.f49301a[i12];
        int id = KeyIdMap.getId(str);
        return id >= iArr[0] && id < iArr[1];
    }

    public static void setValue(String str, String[] strArr) {
        com.uc.webview.base.GlobalSettings.setValue(KeyIdMap.getId(str), strArr);
    }

    public static GlobalSettings set(String str, int i12) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), i12);
        return sInstance;
    }

    public static GlobalSettings set(String str, float f12) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), f12);
        return sInstance;
    }

    public static GlobalSettings set(String str, String str2) {
        com.uc.webview.base.GlobalSettings.set(KeyIdMap.getId(str), str2);
        return sInstance;
    }
}
