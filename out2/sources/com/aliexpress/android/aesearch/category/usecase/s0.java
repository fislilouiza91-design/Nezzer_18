package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface s0 {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ a a = new a();

        @NotNull
        public static final r0 b = new r0();

        public static void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1806937810")) {
                iSurgeon.surgeon$dispatch("-1806937810", new Object[]{str});
            } else {
                kotlin.jvm.internal.i.f(str, "it");
            }
        }

        @NotNull
        public final s0 b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "999089933") ? (s0) iSurgeon.surgeon$dispatch("999089933", new Object[]{this}) : b;
        }
    }

    void a(@NotNull String str);
}
