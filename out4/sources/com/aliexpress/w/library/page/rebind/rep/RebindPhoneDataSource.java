package com.aliexpress.w.library.page.rebind.rep;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nRebindPhoneDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RebindPhoneDataSource.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindPhoneDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,58:1\n215#2,2:59\n11#3,4:61\n*S KotlinDebug\n*F\n+ 1 RebindPhoneDataSource.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindPhoneDataSource\n*L\n51#1:59,2\n55#1:61,4\n*E\n"})
public final class RebindPhoneDataSource extends BaseDataSource implements com.aliexpress.w.library.page.open.source.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486166963")) {
            iSurgeon.surgeon$dispatch("1486166963", new Object[]{lVar, businessResult});
            return;
        }
        i.e(businessResult, "it");
        int i = businessResult.mResultCode;
        if (i != 0) {
            dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
        } else {
            Object data = businessResult.getData();
            if (!(data instanceof OpenWalletData)) {
                data = null;
            }
            OpenWalletData openWalletData = (OpenWalletData) data;
            dVar = openWalletData != null ? new com.alibaba.arch.d(businessResult, openWalletData) : new com.alibaba.arch.a(businessResult);
        }
        lVar.invoke(dVar);
    }

    public static final void h(RebindPhoneDataSource rebindPhoneDataSource, Map map, l lVar) {
        rebindPhoneDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497219292")) {
            iSurgeon.surgeon$dispatch("497219292", new Object[]{rebindPhoneDataSource, map, lVar});
            return;
        }
        c cVar = new c();
        for (Map.Entry entry : map.entrySet()) {
            cVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(CardType.SINGLE_GOOD, (com.aliexpress.service.task.task.async.a) null, cVar, new com.aliexpress.module.share.service.a(lVar, 1), true).d(rebindPhoneDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.a
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> d(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629111206")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1629111206", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.rep.RebindPhoneDataSource$bindPhone$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-431048802")) {
                    iSurgeon2.surgeon$dispatch("-431048802", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    RebindPhoneDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
