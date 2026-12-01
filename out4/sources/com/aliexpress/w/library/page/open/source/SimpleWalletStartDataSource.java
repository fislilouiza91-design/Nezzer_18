package com.aliexpress.w.library.page.open.source;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSimpleWalletStartDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleWalletStartDataSource.kt\ncom/aliexpress/w/library/page/open/source/SimpleWalletStartDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,55:1\n215#2,2:56\n11#3,4:58\n*S KotlinDebug\n*F\n+ 1 SimpleWalletStartDataSource.kt\ncom/aliexpress/w/library/page/open/source/SimpleWalletStartDataSource\n*L\n48#1:56,2\n52#1:58,4\n*E\n"})
public final class SimpleWalletStartDataSource extends BaseDataSource implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a = "1.0";

    @NotNull
    public final eb0.a b = new eb0.a();

    public static void g(BusinessResult businessResult, kv1.l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039242334")) {
            iSurgeon.surgeon$dispatch("-1039242334", new Object[]{lVar, businessResult});
            return;
        }
        kotlin.jvm.internal.i.e(businessResult, "it");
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

    public static final void h(SimpleWalletStartDataSource simpleWalletStartDataSource, Map map, final kv1.l lVar) {
        simpleWalletStartDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674346419")) {
            iSurgeon.surgeon$dispatch("-674346419", new Object[]{simpleWalletStartDataSource, map, lVar});
            return;
        }
        l lVar2 = new l("mtop.aliexpress.wallet.portal.asyncRegister", "mtop.aliexpress.wallet.portal.asyncRegister", simpleWalletStartDataSource.a, 8);
        for (Map.Entry entry : map.entrySet()) {
            lVar2.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar3 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, lVar2, new b61.b() { // from class: com.aliexpress.w.library.page.open.source.k
            public final void onBusinessResult(BusinessResult businessResult) {
                SimpleWalletStartDataSource.g(businessResult, lVar);
            }
        }, true).d(simpleWalletStartDataSource.b);
    }

    @Override // com.aliexpress.w.library.page.open.source.c
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> c(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798160791")) {
            return (LiveData) iSurgeon.surgeon$dispatch("798160791", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.source.SimpleWalletStartDataSource$requestRenderData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kv1.l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull kv1.l<? super com.alibaba.arch.c<OpenWalletData>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1350875565")) {
                    iSurgeon2.surgeon$dispatch("-1350875565", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "setter");
                    SimpleWalletStartDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
