package com.alibaba.global.payment.sdk.util;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835119952")) {
            return (String) iSurgeon.surgeon$dispatch("835119952", new Object[]{str, str2, str3});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "425764307")) {
            str = (String) iSurgeon2.surgeon$dispatch("425764307", new Object[]{str, str2});
        } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Uri uri = Uri.parse(str);
            Uri.Builder builder = new Uri.Builder();
            builder.scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).fragment(uri.getFragment());
            for (String str4 : uri.getQueryParameterNames()) {
                if (!str2.equals(str4)) {
                    builder.appendQueryParameter(str4, uri.getQueryParameter(str4));
                }
            }
            str = builder.toString();
        }
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) ? str : Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).toString();
    }
}
