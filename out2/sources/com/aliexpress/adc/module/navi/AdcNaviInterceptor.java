package com.aliexpress.adc.module.navi;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.android.placeorder.types.DialogData;
import gh0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/adc/module/navi/AdcNaviInterceptor;", "Lgh0/a;", "<init>", "()V", "module-adc_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcNaviInterceptor implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43917435")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("43917435", new Object[]{this, context, hVar, str, uri})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1194092692")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1194092692", new Object[]{this, uri, context})).booleanValue();
        }
        try {
            Uri uriB = AdcUrlNavConfig.a.b(uri);
            if (uriB == null) {
                uriB = uri;
            }
            if (uriB != null && er.a.q(uriB)) {
                b.a.a();
                if (j.a.f() && sq.a.a.a(uri)) {
                    return true;
                }
                xq.a.a.c(context, uriB);
                return true;
            }
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA != null) {
                thA.printStackTrace();
            }
        }
        return false;
    }
}
