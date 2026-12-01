package com.aliexpress.adc.utils;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean a(@NotNull Uri uri, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476779072")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1476779072", new Object[]{uri, str, Boolean.FALSE})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "<this>");
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter == null) {
            return false;
        }
        return queryParameter.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) || queryParameter.equalsIgnoreCase("yes") || queryParameter.equals("1");
    }

    @NotNull
    public static final Uri b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515026282")) {
            return (Uri) iSurgeon.surgeon$dispatch("-515026282", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, "<this>");
        Uri uri = Uri.parse(str);
        kotlin.jvm.internal.i.e(uri, "parse(this)");
        return uri;
    }
}
