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
@SourceDebugExtension({"SMAP\nOpenWalletValuePageDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletValuePageDataSource.kt\ncom/aliexpress/w/library/page/open/source/OpenWalletValuePageDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,49:1\n215#2,2:50\n11#3,4:52\n*S KotlinDebug\n*F\n+ 1 OpenWalletValuePageDataSource.kt\ncom/aliexpress/w/library/page/open/source/OpenWalletValuePageDataSource\n*L\n42#1:50,2\n46#1:52,4\n*E\n"})
public final class OpenWalletValuePageDataSource extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, kv1.l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234803719")) {
            iSurgeon.surgeon$dispatch("-1234803719", new Object[]{lVar, businessResult});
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

    public static final void h(OpenWalletValuePageDataSource openWalletValuePageDataSource, Map map, final kv1.l lVar) {
        openWalletValuePageDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935819690")) {
            iSurgeon.surgeon$dispatch("-935819690", new Object[]{openWalletValuePageDataSource, map, lVar});
            return;
        }
        je1.c cVar = new je1.c();
        for (Map.Entry entry : map.entrySet()) {
            cVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, cVar, new b61.b() { // from class: com.aliexpress.w.library.page.open.source.i
            public final void onBusinessResult(BusinessResult businessResult) {
                OpenWalletValuePageDataSource.g(businessResult, lVar);
            }
        }, true).d(openWalletValuePageDataSource.a);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> i(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970888672")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1970888672", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.source.OpenWalletValuePageDataSource$requestPage$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1896739618")) {
                    iSurgeon2.surgeon$dispatch("-1896739618", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "setter");
                    OpenWalletValuePageDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
