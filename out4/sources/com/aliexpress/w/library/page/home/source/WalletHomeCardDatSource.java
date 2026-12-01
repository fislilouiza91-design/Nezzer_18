package com.aliexpress.w.library.page.home.source;

import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseGopDataSource;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.dp.http.ResCode;
import java.util.List;
import java.util.Map;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletHomeCardDatSource extends BaseGopDataSource implements com.aliexpress.w.library.page.home.source.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @NotNull
    public final lt.e a = new lt.e(new DMContext(true, com.aidc.immortal.a.a), new lt.e.c[0]);

    @NotNull
    public final eb0.a b = new eb0.a();

    @NotNull
    public final b c = new b();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final com.aliexpress.w.library.page.home.source.a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1236846823") ? (com.aliexpress.w.library.page.home.source.a) iSurgeon.surgeon$dispatch("1236846823", new Object[]{this}) : new WalletHomeCardDatSource();
        }
    }

    public static final class b extends lt.e.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final List<zd1.a> a(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-846498802")) {
                return (List) iSurgeon.surgeon$dispatch("-846498802", new Object[]{this, iDMComponent});
            }
            if (i.a(iDMComponent.getContainerType(), "ahe")) {
                return q.b(new zd1.a(iDMComponent));
            }
            return null;
        }
    }

    public static void f(l lVar, final WalletHomeCardDatSource walletHomeCardDatSource, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601828597")) {
            iSurgeon.surgeon$dispatch("1601828597", new Object[]{lVar, walletHomeCardDatSource, businessResult});
            return;
        }
        i.f(walletHomeCardDatSource, "this$0");
        yd1.a.C0143a c0143a = yd1.a.a;
        i.e(businessResult, "businessResult");
        lVar.invoke(c0143a.a(businessResult, new l<JSONObject, lt.c>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeCardDatSource$renderCard$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final lt.c invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "131780132")) {
                    return (lt.c) iSurgeon2.surgeon$dispatch("131780132", new Object[]{this, jSONObject});
                }
                i.f(jSONObject, "jsonObject");
                WalletHomeCardDatSource walletHomeCardDatSource2 = this.this$0;
                return walletHomeCardDatSource2.e(walletHomeCardDatSource2.c(), jSONObject);
            }
        }));
    }

    public static void g(l lVar, final WalletHomeCardDatSource walletHomeCardDatSource, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038339384")) {
            iSurgeon.surgeon$dispatch("2038339384", new Object[]{lVar, walletHomeCardDatSource, businessResult});
            return;
        }
        i.f(walletHomeCardDatSource, "this$0");
        yd1.a.C0143a c0143a = yd1.a.a;
        i.e(businessResult, "businessResult");
        lVar.invoke(c0143a.a(businessResult, new l<JSONObject, lt.c>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeCardDatSource$renderRemoveCard$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final lt.c invoke(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-224298624")) {
                    return (lt.c) iSurgeon2.surgeon$dispatch("-224298624", new Object[]{this, jSONObject});
                }
                i.f(jSONObject, "jsonObject");
                WalletHomeCardDatSource walletHomeCardDatSource2 = this.this$0;
                return walletHomeCardDatSource2.e(walletHomeCardDatSource2.c(), jSONObject);
            }
        }));
    }

    public static final void h(final WalletHomeCardDatSource walletHomeCardDatSource, Map map, final l lVar) {
        walletHomeCardDatSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060737619")) {
            iSurgeon.surgeon$dispatch("-1060737619", new Object[]{walletHomeCardDatSource, map, lVar});
            return;
        }
        xd1.b bVar = new xd1.b();
        for (String str : map.keySet()) {
            bVar.putRequest(str, (String) map.get(str));
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(ResCode.URL_REQUEST_SVS_ERROR, (com.aliexpress.service.task.task.async.a) null, bVar, new b61.b() { // from class: com.aliexpress.w.library.page.home.source.d
            public final void onBusinessResult(BusinessResult businessResult) {
                WalletHomeCardDatSource.f(lVar, walletHomeCardDatSource, businessResult);
            }
        }, true).d(walletHomeCardDatSource.b);
    }

    public static final void i(final WalletHomeCardDatSource walletHomeCardDatSource, IDMComponent iDMComponent, Map map, final l lVar) {
        walletHomeCardDatSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404884593")) {
            iSurgeon.surgeon$dispatch("1404884593", new Object[]{walletHomeCardDatSource, iDMComponent, map, lVar});
            return;
        }
        DMContext dMContext = walletHomeCardDatSource.a.a;
        iDMComponent.record();
        JSONObject fields = iDMComponent.getFields();
        i.e(fields, "component.fields");
        fields.put("removeCardToken", map.get("removeCardToken"));
        String strAsyncRequestData = dMContext.getEngine().asyncRequestData(dMContext, iDMComponent);
        i.e(strAsyncRequestData, "str");
        xd1.d dVar = new xd1.d("mtop.aliexpress.wallet.card.removeCard", "mtop.aliexpress.wallet.card.removeCard", "1.0", "POST");
        dVar.putRequest("params", strAsyncRequestData);
        dVar.putRequest("alipayToken", APSecuritySdk.getInstance(com.aidc.immortal.a.a).getApdidToken());
        new eb0.b(1005, (com.aliexpress.service.task.task.async.a) null, dVar, new b61.b() { // from class: com.aliexpress.w.library.page.home.source.c
            public final void onBusinessResult(BusinessResult businessResult) {
                WalletHomeCardDatSource.g(lVar, walletHomeCardDatSource, businessResult);
            }
        }, true).d(walletHomeCardDatSource.b);
    }

    @Override // com.aliexpress.w.library.page.home.source.a
    @NotNull
    public final LiveData<yd1.a<lt.c>> a(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1695167491") ? (LiveData) iSurgeon.surgeon$dispatch("1695167491", new Object[]{this, map}) : d(new l<l<? super yd1.a<? extends lt.c>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeCardDatSource$renderMyCard$1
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
                if (InstrumentAPI.support(iSurgeon2, "294355983")) {
                    iSurgeon2.surgeon$dispatch("294355983", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    WalletHomeCardDatSource.h(this.this$0, map, lVar);
                }
            }
        });
    }

    @Override // com.aliexpress.w.library.page.home.source.a
    @NotNull
    public final LiveData<yd1.a<lt.c>> b(@NotNull final IDMComponent iDMComponent, @NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328204357")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1328204357", new Object[]{this, iDMComponent, map});
        }
        i.f(iDMComponent, "component");
        i.f(map, "params");
        return d(new l<l<? super yd1.a<? extends lt.c>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeCardDatSource$renderRemoveCard$1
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
                if (InstrumentAPI.support(iSurgeon2, "-16178889")) {
                    iSurgeon2.surgeon$dispatch("-16178889", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    WalletHomeCardDatSource.i(this.this$0, iDMComponent, map, lVar);
                }
            }
        });
    }

    @Override // com.aliexpress.w.library.page.base.e
    @NotNull
    public final lt.e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95147225")) {
            return (lt.e) iSurgeon.surgeon$dispatch("-95147225", new Object[]{this});
        }
        lt.e eVar = this.a;
        eVar.c(this.c);
        return eVar;
    }
}
