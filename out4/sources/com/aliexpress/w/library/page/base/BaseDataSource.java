package com.aliexpress.w.library.page.base;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final <T> LiveData<com.alibaba.arch.c<T>> f(@NotNull final l<? super l<? super com.alibaba.arch.c<T>, kotlin.l>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-705224603") ? (LiveData) iSurgeon.surgeon$dispatch("-705224603", new Object[]{this, lVar}) : new LiveData<com.alibaba.arch.c<T>>(lVar) { // from class: com.aliexpress.w.library.page.base.BaseDataSource$asLiveData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final AtomicBoolean l = new AtomicBoolean(false);
            public final /* synthetic */ Lambda m;

            {
                this.m = (Lambda) lVar;
            }

            public final void h() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1847907603")) {
                    iSurgeon2.surgeon$dispatch("1847907603", new Object[]{this});
                } else if (this.l.compareAndSet(false, true)) {
                    this.m.invoke(new l<com.alibaba.arch.c<T>, kotlin.l>() { // from class: com.aliexpress.w.library.page.base.BaseDataSource$asLiveData$1$onActive$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((com.alibaba.arch.c) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull com.alibaba.arch.c<T> cVar) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1367288594")) {
                                iSurgeon3.surgeon$dispatch("-1367288594", new Object[]{this, cVar});
                            } else {
                                i.f(cVar, "it");
                                m(cVar);
                            }
                        }
                    });
                }
            }
        };
    }
}
