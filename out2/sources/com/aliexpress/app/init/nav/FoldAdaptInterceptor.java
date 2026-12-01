package com.aliexpress.app.init.nav;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.k;
import gh0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/app/init/nav/FoldAdaptInterceptor;", "Lgh0/a;", "<init>", "()V", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FoldAdaptInterceptor implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final FoldAdaptInterceptor a = new FoldAdaptInterceptor();

    private FoldAdaptInterceptor() {
    }

    public final boolean a(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1036258058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1036258058", new Object[]{this, context, hVar, str, uri})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (!k.a() || !context.getClass().getName().equals("com.alibaba.aliexpresshd.home.ui.MainActivity") || !str.equals("https://m.aliexpress.com/home.htm")) {
            return false;
        }
        Nav.d(context).z("aecmd://home/nav/switch_bottom_bar?tab=home");
        return true;
    }
}
