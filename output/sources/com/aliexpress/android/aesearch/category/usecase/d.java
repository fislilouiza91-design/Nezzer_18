package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface d {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f18558a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0173a f18559b = new C0173a();

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.category.usecase.d$a$a, reason: collision with other inner class name */
        public static final class C0173a implements d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.aliexpress.android.aesearch.category.usecase.d
            public final void a(@NotNull com.aliexpress.android.aesearch.category.usecase.a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-873822396")) {
                    iSurgeon.surgeon$dispatch("-873822396", new Object[]{this, aVar});
                }
            }

            @Override // com.aliexpress.android.aesearch.category.usecase.d
            public final void b(@NotNull b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1254591378")) {
                    iSurgeon.surgeon$dispatch("1254591378", new Object[]{this, bVar});
                }
            }
        }

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1975810995") ? (d) iSurgeon.surgeon$dispatch("-1975810995", new Object[]{this}) : f18559b;
        }
    }

    void a(@NotNull com.aliexpress.android.aesearch.category.usecase.a aVar);

    void b(@NotNull b bVar);
}
