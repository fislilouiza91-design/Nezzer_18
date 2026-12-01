package com.aliexpress.w.library.page.open.rep;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import hc.f;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.r;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import uu1.l;
import uu1.m;
import uu1.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSimpleRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleRepository.kt\ncom/aliexpress/w/library/page/open/rep/SimpleRepository\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,89:1\n215#2,2:90\n215#2,2:92\n*S KotlinDebug\n*F\n+ 1 SimpleRepository.kt\ncom/aliexpress/w/library/page/open/rep/SimpleRepository\n*L\n84#1:90,2\n37#1:92,2\n*E\n"})
public final class SimpleRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b = "1.0";
    public final int c = 10004;

    public SimpleRepository(@NotNull String str) {
        this.a = str;
    }

    public static void a(SimpleRepository simpleRepository, Map map, final m mVar) {
        je1.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1901714331")) {
            iSurgeon.surgeon$dispatch("1901714331", new Object[]{simpleRepository, map, mVar});
            return;
        }
        i.f(simpleRepository, "this$0");
        i.f(map, "$params");
        f fVarE = f.e(simpleRepository.c);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "441054813")) {
            bVar = (je1.b) iSurgeon2.surgeon$dispatch("441054813", new Object[]{simpleRepository, map});
        } else {
            String str = simpleRepository.b;
            String str2 = simpleRepository.a;
            je1.b dVar = new d(str2, str2, str);
            AEApp aEApp = com.aidc.immortal.a.a;
            if (aEApp != null) {
                dVar.putRequest("wua", h.g(aEApp));
            }
            for (Map.Entry entry : map.entrySet()) {
                dVar.putRequest((String) entry.getKey(), (String) entry.getValue());
            }
            bVar = dVar;
        }
        fVarE.k(bVar).h(new b61.b() { // from class: com.aliexpress.w.library.page.open.rep.c
            public final void onBusinessResult(BusinessResult businessResult) {
                SimpleRepository.c(mVar, businessResult);
            }
        }, true).f().u();
    }

    public static com.alibaba.arch.i b(SimpleRepository$submit$2 simpleRepository$submit$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050861032")) {
            return (com.alibaba.arch.i) iSurgeon.surgeon$dispatch("-1050861032", new Object[]{simpleRepository$submit$2, obj});
        }
        i.f(simpleRepository$submit$2, "$tmp0");
        return (com.alibaba.arch.i) simpleRepository$submit$2.invoke(obj);
    }

    public static void c(m mVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19852220")) {
            iSurgeon.surgeon$dispatch("19852220", new Object[]{mVar, businessResult});
        } else if (businessResult == null) {
            com.alibaba.global.verifysdk.base.c.a("unknown error", mVar);
        } else {
            mVar.onNext(businessResult);
            mVar.onComplete();
        }
    }

    @NotNull
    public final l<com.alibaba.arch.i<OpenWalletData>> d(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425584679")) {
            return (l) iSurgeon.surgeon$dispatch("-1425584679", new Object[]{this, map});
        }
        i.f(map, "params");
        ObservableSubscribeOn observableSubscribeOnK = new ObservableCreate(new n() { // from class: com.aliexpress.w.library.page.open.rep.a
            public final void subscribe(m mVar) {
                SimpleRepository.a(this.a, map, mVar);
            }
        }).k(cv1.a.b);
        final SimpleRepository$submit$2 simpleRepository$submit$2 = SimpleRepository$submit$2.INSTANCE;
        return new r(observableSubscribeOnK, new yu1.h() { // from class: com.aliexpress.w.library.page.open.rep.b
            public final Object apply(Object obj) {
                return SimpleRepository.b(simpleRepository$submit$2, obj);
            }
        });
    }
}
