package com.alibaba.aliexpress.android.newsearch.searchdoor.util;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gh0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w7.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/newsearch/searchdoor/util/SearchPreRequestProcessor;", "Lgh0/b;", "<init>", "()V", "module-search-entrance_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SearchPreRequestProcessor implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(@NotNull Context context, @Nullable h hVar, @NotNull String str, @Nullable Uri uri) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9112654")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("9112654", new Object[]{this, context, hVar, str, uri})).booleanValue();
        }
        i.f(context, "context");
        i.f(str, "url");
        if (uri != null) {
            String path = uri.getPath();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-731313165")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-731313165", new Object[]{this, path})).booleanValue();
            } else {
                zBooleanValue = (path == null || path.length() == 0 || (!t.t(path, "/w/wholesale-", false) && !t.t(path, "/wholesale", false))) ? false : true;
            }
            if (zBooleanValue) {
                String host = uri.getHost();
                if (host != null && w.u(host, "aliexpress.com", false)) {
                    a.d(context, str);
                    return true;
                }
            }
        }
        return false;
    }
}
