package com.aliexpress.w.library.page.home.source;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseGopDataSource;
import com.huawei.hms.common.internal.RequestManager;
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
public final class WalletHomeBonusDataSource extends BaseGopDataSource implements com.aliexpress.w.library.page.base.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @NotNull
    public final lt.e a = new lt.e(new DMContext(false, com.aidc.immortal.a.a), new lt.e.c[0]);

    @NotNull
    public final b b = new b();

    @NotNull
    public final eb0.a c = new eb0.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final WalletHomeBonusDataSource a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "184592211") ? (WalletHomeBonusDataSource) iSurgeon.surgeon$dispatch("184592211", new Object[]{this}) : new WalletHomeBonusDataSource();
        }
    }

    public static final class b extends lt.e.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<zd1.a> a(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1785687565")) {
                return (List) iSurgeon.surgeon$dispatch("-1785687565", new Object[]{this, iDMComponent});
            }
            if (i.a(iDMComponent.getContainerType(), "ahe")) {
                return q.b(new zd1.a(iDMComponent));
            }
            return null;
        }
    }

    public static void f(l lVar, final WalletHomeBonusDataSource walletHomeBonusDataSource, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "688604310")) {
            iSurgeon.surgeon$dispatch("688604310", new Object[]{lVar, walletHomeBonusDataSource, businessResult});
            return;
        }
        i.f(walletHomeBonusDataSource, "this$0");
        yd1.a.C0143a c0143a = yd1.a.a;
        i.e(businessResult, "businessResult");
        lVar.invoke(c0143a.a(businessResult, new l<JSONObject, lt.c>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeBonusDataSource$renderBonus$3$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final lt.c invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1865621498")) {
                    return (lt.c) iSurgeon2.surgeon$dispatch("-1865621498", new Object[]{this, jSONObject});
                }
                i.f(jSONObject, "jsonObject");
                WalletHomeBonusDataSource walletHomeBonusDataSource2 = this.this$0;
                return walletHomeBonusDataSource2.e(walletHomeBonusDataSource2.c(), jSONObject);
            }
        }));
    }

    public static final void g(final WalletHomeBonusDataSource walletHomeBonusDataSource, Map map, final l lVar) {
        final int i = 0;
        walletHomeBonusDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2092468788")) {
            iSurgeon.surgeon$dispatch("-2092468788", new Object[]{walletHomeBonusDataSource, map, lVar});
            return;
        }
        xd1.a aVar = new xd1.a();
        for (String str : map.keySet()) {
            aVar.putRequest(str, (String) map.get(str));
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(RequestManager.NOTIFY_CONNECT_FAILED, (com.aliexpress.service.task.task.async.a) null, aVar, new b61.b() { // from class: com.aliexpress.w.library.page.home.source.b
            public final void onBusinessResult(BusinessResult businessResult) {
                switch (i) {
                    case 0:
                        WalletHomeBonusDataSource.f((l) lVar, (WalletHomeBonusDataSource) walletHomeBonusDataSource, businessResult);
                        break;
                    default:
                        qi0.b.a((qi0.b) lVar, (qi0.b.a) walletHomeBonusDataSource, businessResult);
                        break;
                }
            }
        }, true).d(walletHomeBonusDataSource.c);
    }

    @Override // com.aliexpress.w.library.page.base.e
    @NotNull
    public final lt.e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917814939")) {
            return (lt.e) iSurgeon.surgeon$dispatch("-917814939", new Object[]{this});
        }
        lt.e eVar = this.a;
        eVar.c(this.b);
        return eVar;
    }

    @NotNull
    public final LiveData<yd1.a<lt.c>> h(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-281822570") ? (LiveData) iSurgeon.surgeon$dispatch("-281822570", new Object[]{this, map}) : d(new l<l<? super yd1.a<? extends lt.c>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeBonusDataSource$renderBonus$1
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
                if (InstrumentAPI.support(iSurgeon2, "129977950")) {
                    iSurgeon2.surgeon$dispatch("129977950", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    WalletHomeBonusDataSource.g(this.this$0, map, lVar);
                }
            }
        });
    }
}
