package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface o {

    public static final class a implements o {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f18586a = new a();

        @Override // com.aliexpress.android.aesearch.category.usecase.o
        public final void a(@NotNull gx.f fVar, @NotNull gx.h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1455938944")) {
                iSurgeon.surgeon$dispatch("1455938944", new Object[]{this, fVar, hVar});
            }
        }
    }

    void a(@NotNull gx.f fVar, @NotNull gx.h hVar);
}
