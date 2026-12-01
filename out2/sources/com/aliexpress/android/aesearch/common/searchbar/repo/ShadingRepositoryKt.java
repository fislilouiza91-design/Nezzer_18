package com.aliexpress.android.aesearch.common.searchbar.repo;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ShadingRepositoryKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final kotlin.e a = kotlin.f.b(new kv1.a<Handler>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ShadingRepositoryKt$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m395invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1962916728") ? (Handler) iSurgeon.surgeon$dispatch("-1962916728", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    public static void a(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423380943")) {
            iSurgeon.surgeon$dispatch("1423380943", new Object[]{aVar});
        } else {
            aVar.invoke();
        }
    }

    public static kotlin.l b(kv1.a aVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202923475")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-202923475", new Object[]{aVar, eVar});
        }
        aVar.invoke();
        return kotlin.l.a;
    }

    public static final void c(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462051194")) {
            iSurgeon.surgeon$dispatch("462051194", new Object[]{aVar});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-585619856") ? (Handler) iSurgeon2.surgeon$dispatch("-585619856", new Object[0]) : (Handler) a.getValue()).post(new n(aVar, 0));
        }
    }

    public static final void d(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485382913")) {
            iSurgeon.surgeon$dispatch("-1485382913", new Object[]{aVar});
        } else {
            d61.e.b().b(new o(aVar));
        }
    }
}
