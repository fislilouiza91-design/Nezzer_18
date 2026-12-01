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
@SourceDebugExtension({"SMAP\nRebindWalletStartDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RebindWalletStartDataSource.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindWalletStartDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,57:1\n215#2,2:58\n11#3,4:60\n*S KotlinDebug\n*F\n+ 1 RebindWalletStartDataSource.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindWalletStartDataSource\n*L\n50#1:58,2\n54#1:60,4\n*E\n"})
public final class RebindWalletStartDataSource extends BaseDataSource implements com.aliexpress.w.library.page.open.source.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294178768")) {
            iSurgeon.surgeon$dispatch("294178768", new Object[]{lVar, businessResult});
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

    public static final void h(RebindWalletStartDataSource rebindWalletStartDataSource, Map map, final l lVar) {
        rebindWalletStartDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913684257")) {
            iSurgeon.surgeon$dispatch("-1913684257", new Object[]{rebindWalletStartDataSource, map, lVar});
            return;
        }
        f fVar = new f();
        for (Map.Entry entry : map.entrySet()) {
            fVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, fVar, new b61.b() { // from class: com.aliexpress.w.library.page.rebind.rep.e
            public final void onBusinessResult(BusinessResult businessResult) {
                RebindWalletStartDataSource.g(businessResult, lVar);
            }
        }, true).d(rebindWalletStartDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.c
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> c(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "328811817")) {
            return (LiveData) iSurgeon.surgeon$dispatch("328811817", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.rep.RebindWalletStartDataSource$requestRenderData$1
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
                if (InstrumentAPI.support(iSurgeon2, "293326949")) {
                    iSurgeon2.surgeon$dispatch("293326949", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    RebindWalletStartDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
