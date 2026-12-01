package com.aliexpress.android.aeflash.health.tools;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17547a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull String pageUrl) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1374273629")) {
                return (String) iSurgeon.surgeon$dispatch("-1374273629", new Object[]{this, pageUrl});
            }
            i.f(pageUrl, "pageUrl");
            if (pageUrl.length() <= 1500) {
                return pageUrl;
            }
            String strSubstring = pageUrl.substring(0, 1500);
            i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
    }
}
