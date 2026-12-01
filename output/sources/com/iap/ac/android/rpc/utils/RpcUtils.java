package com.iap.ac.android.rpc.utils;

import android.net.Uri;
import android.os.Looper;
import android.taobao.windvane.embed.a;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iap.ac.android.rpc.constant.BodyFields;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcUtils {
    @NonNull
    public static String formatForUrlEncode(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter(BodyFields.OPERATION_TYPE, str);
        builder.appendQueryParameter("requestData", str2);
        builder.appendQueryParameter(BodyFields.TS, str3);
        if (!TextUtils.isEmpty(str4)) {
            builder.appendQueryParameter("sign", str4);
        }
        String string = builder.toString();
        return string.startsWith(WVUtils.URL_DATA_CHAR) ? string.substring(1) : string;
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @NonNull
    public static String logTag(@NonNull String str) {
        return a.c("Rpc-", str);
    }
}
