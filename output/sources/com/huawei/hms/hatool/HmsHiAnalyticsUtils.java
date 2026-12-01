package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HmsHiAnalyticsUtils {
    public static void enableLog() {
        o1.a();
    }

    public static boolean getInitFlag() {
        return m1.b();
    }

    public static void init(Context context, boolean z12, boolean z13, boolean z14, String str, String str2) {
        new n1(context).a(z12).c(z13).b(z14).a(0, str).a(1, str).a(str2).a();
    }

    public static void onEvent(Context context, String str, String str2) {
        m1.a(context, str, str2);
    }

    public static void onReport() {
        m1.c();
    }

    public static void onStreamEvent(int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        m1.b(i12, str, linkedHashMap);
    }

    public static void onEvent(int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        m1.a(i12, str, linkedHashMap);
    }
}
