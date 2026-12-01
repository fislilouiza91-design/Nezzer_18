package com.aliexpress.android.ktx.arch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.LazyThreadSafetyMode;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AppKtKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final <T> e<T> a(@NotNull final kv1.a<? extends T> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2139677367")) {
            return (e) iSurgeon.surgeon$dispatch("-2139677367", new Object[]{aVar});
        }
        i.g(aVar, "init");
        return f.a(LazyThreadSafetyMode.NONE, new kv1.a<T>() { // from class: com.aliexpress.android.ktx.arch.AppKtKt$lazyAndroid$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final T invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "847727090") ? (T) iSurgeon2.surgeon$dispatch("847727090", new Object[]{this}) : (T) aVar.invoke();
            }
        });
    }
}
