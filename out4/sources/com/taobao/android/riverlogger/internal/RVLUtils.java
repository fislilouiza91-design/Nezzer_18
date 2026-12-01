package com.taobao.android.riverlogger.internal;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RVLUtils {
    public static final String RVLModuleName = "RiverLogger";
    private static boolean _isDebuggable = false;

    public static boolean isDebuggable() {
        return _isDebuggable;
    }

    @Nullable
    public static JSONObject parseJSON(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void setContext(@NonNull Context context) {
        if ((context.getApplicationInfo().flags & 2) != 0) {
            _isDebuggable = true;
        }
    }
}
