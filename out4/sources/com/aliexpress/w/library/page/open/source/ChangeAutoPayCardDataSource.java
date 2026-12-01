package com.aliexpress.w.library.page.open.source;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nChangeAutoPayCardDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeAutoPayCardDataSource.kt\ncom/aliexpress/w/library/page/open/source/ChangeAutoPayCardDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,36:1\n215#2,2:37\n11#3,4:39\n*S KotlinDebug\n*F\n+ 1 ChangeAutoPayCardDataSource.kt\ncom/aliexpress/w/library/page/open/source/ChangeAutoPayCardDataSource\n*L\n29#1:37,2\n33#1:39,4\n*E\n"})
public final class ChangeAutoPayCardDataSource extends BaseDataSource implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, kv1.l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-719312988")) {
            iSurgeon.surgeon$dispatch("-719312988", new Object[]{lVar, businessResult});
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

    public static final void h(ChangeAutoPayCardDataSource changeAutoPayCardDataSource, Map map, kv1.l lVar) {
        changeAutoPayCardDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289646987")) {
            iSurgeon.surgeon$dispatch("1289646987", new Object[]{changeAutoPayCardDataSource, map, lVar});
            return;
        }
        je1.a aVar = new je1.a();
        for (Map.Entry entry : map.entrySet()) {
            aVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new com.aliexpress.android.moduleaidetail.viewmodel.bottombar.f(1, lVar), true).d(changeAutoPayCardDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.c
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> c(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1489670187")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1489670187", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.source.ChangeAutoPayCardDataSource$requestRenderData$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1724205551")) {
                    iSurgeon2.surgeon$dispatch("-1724205551", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "setter");
                    ChangeAutoPayCardDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
