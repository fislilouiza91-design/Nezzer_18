package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static String a(@NotNull c cVar, @NotNull String url) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-833876674")) {
                return (String) iSurgeon.surgeon$dispatch("-833876674", new Object[]{cVar, url});
            }
            kotlin.jvm.internal.i.f(url, "url");
            return com.aliexpress.adc.utils.j.f15930a.a(com.aliexpress.adc.utils.g.c(url));
        }

        public static void b(@NotNull c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-909464992")) {
                iSurgeon.surgeon$dispatch("-909464992", new Object[]{cVar});
            }
        }
    }

    @Nullable
    byte[] a(@NotNull String str);

    void b();

    boolean c(@NotNull String str);
}
