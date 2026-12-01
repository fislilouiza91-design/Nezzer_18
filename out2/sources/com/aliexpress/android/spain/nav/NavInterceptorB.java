package com.aliexpress.android.spain.nav;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import gh0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/spain/nav/NavInterceptorB;", "Lgh0/a;", "<init>", "()V", "region-spain_release"}, k = 1, mv = {1, 4, 2})
public final class NavInterceptorB implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431125861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-431125861", new Object[]{this, context, hVar, str, uri})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return "https://wwww.baidu.com".equals(str);
    }
}
