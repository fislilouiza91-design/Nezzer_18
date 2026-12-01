package com.aliexpress.service.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static JSONObject f39301a;

    public static boolean a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return Pattern.compile("[0-9]*").matcher(str).matches();
        } catch (Exception e12) {
            e12.printStackTrace();
            return false;
        }
    }
}
