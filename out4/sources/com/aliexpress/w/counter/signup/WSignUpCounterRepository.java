package com.aliexpress.w.counter.signup;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.j;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseGopDataSource;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.dp.http.ResCode;
import java.util.List;
import java.util.Map;
import kotlin.collections.q;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WSignUpCounterRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kotlin.e a = f.b(new kv1.a<WSignUpCounterDatSource>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$dataSource$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final WSignUpCounterRepository.WSignUpCounterDatSource m0invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1561796294") ? (WSignUpCounterRepository.WSignUpCounterDatSource) iSurgeon.surgeon$dispatch("1561796294", new Object[]{this}) : new WSignUpCounterRepository.WSignUpCounterDatSource();
        }
    });

    public static final class WSignUpCounterDatSource extends BaseGopDataSource {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final lt.e a;

        @NotNull
        public final eb0.a b;

        public static final class a extends lt.e.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final List<zd1.a> a(@NotNull IDMComponent iDMComponent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-510144188")) {
                    return (List) iSurgeon.surgeon$dispatch("-510144188", new Object[]{this, iDMComponent});
                }
                String containerType = iDMComponent.getContainerType();
                if (i.a(containerType, "ahe") ? true : i.a(containerType, "native")) {
                    return q.b(new zd1.a(iDMComponent));
                }
                return null;
            }
        }

        public WSignUpCounterDatSource() {
            a aVar = new a();
            lt.e eVar = new lt.e(new DMContext(true, com.aidc.immortal.a.a), new lt.e.c[0]);
            eVar.c(aVar);
            this.a = eVar;
            this.b = new eb0.a();
        }

        public static void f(l lVar, final WSignUpCounterDatSource wSignUpCounterDatSource, BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1183198005")) {
                iSurgeon.surgeon$dispatch("-1183198005", new Object[]{lVar, wSignUpCounterDatSource, businessResult});
                return;
            }
            i.f(wSignUpCounterDatSource, "this$0");
            yd1.a.C0143a c0143a = yd1.a.a;
            i.e(businessResult, "businessResult");
            lVar.invoke(c0143a.a(businessResult, new l<JSONObject, lt.c>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$WSignUpCounterDatSource$async$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @NotNull
                public final lt.c invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1213568033")) {
                        return (lt.c) iSurgeon2.surgeon$dispatch("1213568033", new Object[]{this, jSONObject});
                    }
                    i.f(jSONObject, "jsonObject");
                    WSignUpCounterRepository.WSignUpCounterDatSource wSignUpCounterDatSource2 = this.this$0;
                    return wSignUpCounterDatSource2.e(wSignUpCounterDatSource2.c(), jSONObject);
                }
            }));
        }

        public static void g(l lVar, final WSignUpCounterDatSource wSignUpCounterDatSource, BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1176269634")) {
                iSurgeon.surgeon$dispatch("1176269634", new Object[]{lVar, wSignUpCounterDatSource, businessResult});
                return;
            }
            i.f(wSignUpCounterDatSource, "this$0");
            yd1.a.C0143a c0143a = yd1.a.a;
            i.e(businessResult, "businessResult");
            lVar.invoke(c0143a.a(businessResult, new l<JSONObject, lt.c>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$WSignUpCounterDatSource$render$2$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @NotNull
                public final lt.c invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1307407114")) {
                        return (lt.c) iSurgeon2.surgeon$dispatch("1307407114", new Object[]{this, jSONObject});
                    }
                    i.f(jSONObject, "jsonObject");
                    WSignUpCounterRepository.WSignUpCounterDatSource wSignUpCounterDatSource2 = this.this$0;
                    return wSignUpCounterDatSource2.e(wSignUpCounterDatSource2.c(), jSONObject);
                }
            }));
        }

        public static final void h(final WSignUpCounterDatSource wSignUpCounterDatSource, IDMComponent iDMComponent, Map map, final l lVar) {
            wSignUpCounterDatSource.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-415260201")) {
                iSurgeon.surgeon$dispatch("-415260201", new Object[]{wSignUpCounterDatSource, iDMComponent, map, lVar});
                return;
            }
            DMContext dMContext = wSignUpCounterDatSource.a.a;
            iDMComponent.record();
            String strAsyncRequestData = dMContext.getEngine().asyncRequestData(dMContext, iDMComponent);
            d dVar = new d();
            dVar.putRequest("params", strAsyncRequestData);
            new eb0.b(1005, (com.aliexpress.service.task.task.async.a) null, dVar, new b61.b() { // from class: com.aliexpress.w.counter.signup.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    WSignUpCounterRepository.WSignUpCounterDatSource.f(lVar, wSignUpCounterDatSource, businessResult);
                }
            }, true).d(wSignUpCounterDatSource.b);
        }

        public static final void i(WSignUpCounterDatSource wSignUpCounterDatSource, Map map, l lVar) {
            wSignUpCounterDatSource.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1113315789")) {
                iSurgeon.surgeon$dispatch("-1113315789", new Object[]{wSignUpCounterDatSource, map, lVar});
                return;
            }
            e eVar = new e();
            for (String str : map.keySet()) {
                eVar.putRequest(str, (String) map.get(str));
            }
            kotlin.l lVar2 = kotlin.l.a;
            new eb0.b(ResCode.URL_REQUEST_SVS_ERROR, (com.aliexpress.service.task.task.async.a) null, eVar, new com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.b(lVar, wSignUpCounterDatSource, 1), true).d(wSignUpCounterDatSource.b);
        }

        @NotNull
        public final lt.e c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1466326223") ? (lt.e) iSurgeon.surgeon$dispatch("-1466326223", new Object[]{this}) : this.a;
        }

        @NotNull
        public final LiveData j(@NotNull final IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            final Map map = null;
            if (InstrumentAPI.support(iSurgeon, "1425325719")) {
                return (LiveData) iSurgeon.surgeon$dispatch("1425325719", new Object[]{this, iDMComponent, null});
            }
            i.f(iDMComponent, "component");
            return d(new l<l<? super yd1.a<? extends lt.c>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$WSignUpCounterDatSource$asyncData$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((l<? super yd1.a<lt.c>, kotlin.l>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull l<? super yd1.a<lt.c>, kotlin.l> lVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1068777299")) {
                        iSurgeon2.surgeon$dispatch("-1068777299", new Object[]{this, lVar});
                    } else {
                        i.f(lVar, "setter");
                        WSignUpCounterRepository.WSignUpCounterDatSource.h(this.this$0, iDMComponent, map, lVar);
                    }
                }
            });
        }

        @NotNull
        public final LiveData<yd1.a<lt.c>> k(@NotNull final Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1949553556") ? (LiveData) iSurgeon.surgeon$dispatch("-1949553556", new Object[]{this, map}) : d(new l<l<? super yd1.a<? extends lt.c>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$WSignUpCounterDatSource$renderPage$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((l<? super yd1.a<lt.c>, kotlin.l>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull l<? super yd1.a<lt.c>, kotlin.l> lVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1488103026")) {
                        iSurgeon2.surgeon$dispatch("1488103026", new Object[]{this, lVar});
                    } else {
                        i.f(lVar, "setter");
                        WSignUpCounterRepository.WSignUpCounterDatSource.i(this.this$0, map, lVar);
                    }
                }
            });
        }
    }

    public static void a(WSignUpCounterRepository$renderData$1$1 wSignUpCounterRepository$renderData$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877511726")) {
            iSurgeon.surgeon$dispatch("-1877511726", new Object[]{wSignUpCounterRepository$renderData$1$1, obj});
        } else {
            wSignUpCounterRepository$renderData$1$1.invoke(obj);
        }
    }

    public static void b(WSignUpCounterRepository$asyncData$1$1 wSignUpCounterRepository$asyncData$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564897096")) {
            iSurgeon.surgeon$dispatch("-1564897096", new Object[]{wSignUpCounterRepository$asyncData$1$1, obj});
        } else {
            wSignUpCounterRepository$asyncData$1$1.invoke(obj);
        }
    }

    @NotNull
    public final LiveData c(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2134551926")) {
            return (LiveData) iSurgeon.surgeon$dispatch("2134551926", new Object[]{this, iDMComponent, null});
        }
        i.f(iDMComponent, "component");
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.e, (Object) null));
        d0Var.n(d().j(iDMComponent), new com.alibaba.global.payment.ui.viewholder2.d(new l<yd1.a<? extends lt.c>, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$asyncData$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((yd1.a<lt.c>) obj);
                return kotlin.l.a;
            }

            public final void invoke(yd1.a<lt.c> aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "360333589")) {
                    iSurgeon2.surgeon$dispatch("360333589", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, 5));
        return d0Var;
    }

    public final WSignUpCounterDatSource d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "227192848") ? (WSignUpCounterDatSource) iSurgeon.surgeon$dispatch("227192848", new Object[]{this}) : (WSignUpCounterDatSource) this.a.getValue();
    }

    @NotNull
    public final lt.e e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "137479974") ? (lt.e) iSurgeon.surgeon$dispatch("137479974", new Object[]{this}) : d().c();
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<lt.c>> f(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782242470")) {
            return (LiveData) iSurgeon.surgeon$dispatch("782242470", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.e, (Object) null));
        d0Var.n(d().k(map), new j(new l<yd1.a<? extends lt.c>, kotlin.l>() { // from class: com.aliexpress.w.counter.signup.WSignUpCounterRepository$renderData$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((yd1.a<lt.c>) obj);
                return kotlin.l.a;
            }

            public final void invoke(yd1.a<lt.c> aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2118734483")) {
                    iSurgeon2.surgeon$dispatch("-2118734483", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, 6));
        return d0Var;
    }
}
