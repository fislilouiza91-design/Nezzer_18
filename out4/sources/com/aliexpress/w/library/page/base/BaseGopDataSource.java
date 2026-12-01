package com.aliexpress.w.library.page.base;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class BaseGopDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final <T> LiveData<yd1.a<T>> d(@NotNull final l<? super l<? super yd1.a<? extends T>, kotlin.l>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1953944651") ? (LiveData) iSurgeon.surgeon$dispatch("-1953944651", new Object[]{this, lVar}) : new LiveData<yd1.a<? extends T>>(lVar) { // from class: com.aliexpress.w.library.page.base.BaseGopDataSource$asGopLiveData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final AtomicBoolean l = new AtomicBoolean(false);
            public final /* synthetic */ Lambda m;

            {
                this.m = (Lambda) lVar;
            }

            public final void h() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-397682299")) {
                    iSurgeon2.surgeon$dispatch("-397682299", new Object[]{this});
                } else if (this.l.compareAndSet(false, true)) {
                    this.m.invoke(new l<yd1.a<? extends T>, kotlin.l>() { // from class: com.aliexpress.w.library.page.base.BaseGopDataSource$asGopLiveData$1$onActive$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((yd1.a) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull yd1.a<? extends T> aVar) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1527382208")) {
                                iSurgeon3.surgeon$dispatch("1527382208", new Object[]{this, aVar});
                            } else {
                                i.f(aVar, "it");
                                m(aVar);
                            }
                        }
                    });
                }
            }
        };
    }

    @NotNull
    public final lt.c e(@NotNull lt.e eVar, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "886608058")) {
            return (lt.c) iSurgeon.surgeon$dispatch("886608058", new Object[]{this, eVar, jSONObject});
        }
        i.f(eVar, "parser");
        return eVar.b(jSONObject);
    }
}
