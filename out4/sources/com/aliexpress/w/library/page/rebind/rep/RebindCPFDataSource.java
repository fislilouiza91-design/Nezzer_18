package com.aliexpress.w.library.page.rebind.rep;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nRebindCPFDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RebindCPFDataSource.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindCPFDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,60:1\n215#2,2:61\n11#3,4:63\n*S KotlinDebug\n*F\n+ 1 RebindCPFDataSource.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindCPFDataSource\n*L\n52#1:61,2\n56#1:63,4\n*E\n"})
public final class RebindCPFDataSource extends BaseDataSource implements com.aliexpress.w.library.page.open.source.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692724239")) {
            iSurgeon.surgeon$dispatch("1692724239", new Object[]{lVar, businessResult});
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

    public static final void h(RebindCPFDataSource rebindCPFDataSource, Map map, final l lVar) {
        rebindCPFDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929422848")) {
            iSurgeon.surgeon$dispatch("-1929422848", new Object[]{rebindCPFDataSource, map, lVar});
            return;
        }
        b bVar = new b();
        for (Map.Entry entry : map.entrySet()) {
            bVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, bVar, new b61.b() { // from class: com.aliexpress.w.library.page.rebind.rep.a
            public final void onBusinessResult(BusinessResult businessResult) {
                RebindCPFDataSource.g(businessResult, lVar);
            }
        }, true).d(rebindCPFDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.b
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> a(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134424886")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-134424886", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.rep.RebindCPFDataSource$verifyCPF$1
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
                if (InstrumentAPI.support(iSurgeon2, "-617447356")) {
                    iSurgeon2.surgeon$dispatch("-617447356", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    RebindCPFDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
