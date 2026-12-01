package com.aliexpress.component.ahe.preview;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.preview.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gh0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEPreviewInterceptor implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NonNull Context context, @Nullable h hVar, @NonNull String str, @Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050528610")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2050528610", new Object[]{this, context, hVar, str, uri})).booleanValue();
        }
        if (uri == null || !"true".equals(uri.getQueryParameter("ahePreview"))) {
            return false;
        }
        d.a(context, str);
        return true;
    }
}
