package com.aliexpress.w.library.page.home.source;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseGopDataSource;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.util.List;
import java.util.Map;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletHomePADDataSource extends BaseGopDataSource implements com.aliexpress.w.library.page.base.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @NotNull
    public final lt.e a = new lt.e(new DMContext(false, com.aidc.immortal.a.a), new lt.e.c[0]);

    @NotNull
    public final eb0.a b = new eb0.a();

    @NotNull
    public final b c = new b();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomePADDataSource a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1912776469") ? (WalletHomePADDataSource) iSurgeon.surgeon$dispatch("-1912776469", new Object[]{this}) : new WalletHomePADDataSource();
        }
    }

    public static final class b extends lt.e.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<zd1.a> a(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-24678425")) {
                return (List) iSurgeon.surgeon$dispatch("-24678425", new Object[]{this, iDMComponent});
            }
            if (i.a(iDMComponent.getContainerType(), "ahe")) {
                return q.b(new zd1.a(iDMComponent));
            }
            return null;
        }
    }

    public static void f(l lVar, final WalletHomePADDataSource walletHomePADDataSource, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719395466")) {
            iSurgeon.surgeon$dispatch("1719395466", new Object[]{lVar, walletHomePADDataSource, businessResult});
            return;
        }
        i.f(walletHomePADDataSource, "this$0");
        yd1.a.C0143a c0143a = yd1.a.a;
        i.e(businessResult, "businessResult");
        lVar.invoke(c0143a.a(businessResult, new l<JSONObject, lt.c>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomePADDataSource$renderPAD$3$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final lt.c invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "28297374")) {
                    return (lt.c) iSurgeon2.surgeon$dispatch("28297374", new Object[]{this, jSONObject});
                }
                i.f(jSONObject, "jsonObject");
                WalletHomePADDataSource walletHomePADDataSource2 = this.this$0;
                return walletHomePADDataSource2.e(walletHomePADDataSource2.c(), jSONObject);
            }
        }));
    }

    public static final void g(final WalletHomePADDataSource walletHomePADDataSource, Map map, final l lVar) {
        walletHomePADDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211435148")) {
            iSurgeon.surgeon$dispatch("1211435148", new Object[]{walletHomePADDataSource, map, lVar});
            return;
        }
        xd1.c cVar = new xd1.c();
        for (String str : map.keySet()) {
            cVar.putRequest(str, (String) map.get(str));
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(10013, (com.aliexpress.service.task.task.async.a) null, cVar, new b61.b() { // from class: com.aliexpress.w.library.page.home.source.f
            public final void onBusinessResult(BusinessResult businessResult) {
                WalletHomePADDataSource.f(lVar, walletHomePADDataSource, businessResult);
            }
        }, true).d(walletHomePADDataSource.b);
    }

    @Override // com.aliexpress.w.library.page.base.e
    @NotNull
    public final lt.e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697846001")) {
            return (lt.e) iSurgeon.surgeon$dispatch("1697846001", new Object[]{this});
        }
        lt.e eVar = this.a;
        eVar.c(this.c);
        return eVar;
    }

    @NotNull
    public final LiveData<yd1.a<lt.c>> h(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "156806486") ? (LiveData) iSurgeon.surgeon$dispatch("156806486", new Object[]{this, map}) : d(new l<l<? super yd1.a<? extends lt.c>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomePADDataSource$renderPAD$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1070401802")) {
                    iSurgeon2.surgeon$dispatch("-1070401802", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    WalletHomePADDataSource.g(this.this$0, map, lVar);
                }
            }
        });
    }
}
