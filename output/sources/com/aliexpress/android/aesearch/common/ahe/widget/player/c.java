package com.aliexpress.android.aesearch.common.ahe.widget.player;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.net.URI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final String a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813034799")) {
            return (String) iSurgeon.surgeon$dispatch("-813034799", new Object[]{str});
        }
        try {
            if (ib0.a.c().a("feed_enable_h265", true)) {
                URI uri = new URI(str);
                String query = uri.getQuery();
                return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), query == null ? "definition=h265&from=android" : query.concat("&definition=h265&from=android"), uri.getFragment()).toString();
            }
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA != null) {
                l.d("VideoH265Utils", thA, new Object[0]);
            }
        }
        return str;
    }
}
