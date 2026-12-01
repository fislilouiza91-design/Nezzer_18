package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface s0 {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f18593a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final r0 f18594b = new r0();

        public static void a(String it) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1806937810")) {
                iSurgeon.surgeon$dispatch("-1806937810", new Object[]{it});
            } else {
                kotlin.jvm.internal.i.f(it, "it");
            }
        }

        @NotNull
        public final s0 b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "999089933") ? (s0) iSurgeon.surgeon$dispatch("999089933", new Object[]{this}) : f18594b;
        }
    }

    void a(@NotNull String str);
}
