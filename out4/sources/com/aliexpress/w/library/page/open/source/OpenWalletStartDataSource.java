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
@SourceDebugExtension({"SMAP\nOpenWalletStartDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletStartDataSource.kt\ncom/aliexpress/w/library/page/open/source/OpenWalletStartDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,50:1\n215#2,2:51\n11#3,4:53\n*S KotlinDebug\n*F\n+ 1 OpenWalletStartDataSource.kt\ncom/aliexpress/w/library/page/open/source/OpenWalletStartDataSource\n*L\n43#1:51,2\n47#1:53,4\n*E\n"})
public final class OpenWalletStartDataSource extends BaseDataSource implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, kv1.l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614419146")) {
            iSurgeon.surgeon$dispatch("1614419146", new Object[]{lVar, businessResult});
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

    public static final void h(OpenWalletStartDataSource openWalletStartDataSource, Map map, final kv1.l lVar) {
        final int i = 0;
        openWalletStartDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954949669")) {
            iSurgeon.surgeon$dispatch("1954949669", new Object[]{openWalletStartDataSource, map, lVar});
            return;
        }
        je1.c cVar = new je1.c();
        for (Map.Entry entry : map.entrySet()) {
            cVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, cVar, new b61.b() { // from class: com.aliexpress.w.library.page.open.source.h
            public final void onBusinessResult(BusinessResult businessResult) {
                switch (i) {
                    case 0:
                        OpenWalletStartDataSource.g(businessResult, (kv1.l) lVar);
                        break;
                    default:
                        dt0.a.b((ct0.d) lVar, businessResult);
                        break;
                }
            }
        }, true).d(openWalletStartDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.c
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> c(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903576721")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-903576721", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.source.OpenWalletStartDataSource$requestRenderData$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1406277589")) {
                    iSurgeon2.surgeon$dispatch("-1406277589", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "setter");
                    OpenWalletStartDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
