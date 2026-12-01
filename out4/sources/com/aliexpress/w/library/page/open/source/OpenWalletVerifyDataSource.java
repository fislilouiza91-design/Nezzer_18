package com.aliexpress.w.library.page.open.source;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nOpenWalletVerifyDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenWalletVerifyDataSource.kt\ncom/aliexpress/w/library/page/open/source/OpenWalletVerifyDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,74:1\n215#2,2:75\n215#2,2:77\n11#3,4:79\n11#3,4:83\n*S KotlinDebug\n*F\n+ 1 OpenWalletVerifyDataSource.kt\ncom/aliexpress/w/library/page/open/source/OpenWalletVerifyDataSource\n*L\n47#1:75,2\n65#1:77,2\n51#1:79,4\n69#1:83,4\n*E\n"})
public final class OpenWalletVerifyDataSource extends BaseDataSource implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, kv1.l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-284886154")) {
            iSurgeon.surgeon$dispatch("-284886154", new Object[]{lVar, businessResult});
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

    public static void h(BusinessResult businessResult, kv1.l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074061083")) {
            iSurgeon.surgeon$dispatch("2074061083", new Object[]{lVar, businessResult});
            return;
        }
        kotlin.jvm.internal.i.e(businessResult, "it");
        int i = businessResult.mResultCode;
        if (i != 0) {
            dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
        } else {
            Object data = businessResult.getData();
            if (!(data instanceof SmsResp)) {
                data = null;
            }
            SmsResp smsResp = (SmsResp) data;
            dVar = smsResp != null ? new com.alibaba.arch.d(businessResult, smsResp) : new com.alibaba.arch.a(businessResult);
        }
        lVar.invoke(dVar);
    }

    public static final void i(OpenWalletVerifyDataSource openWalletVerifyDataSource, Map map, final kv1.l lVar) {
        openWalletVerifyDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69264780")) {
            iSurgeon.surgeon$dispatch("-69264780", new Object[]{openWalletVerifyDataSource, map, lVar});
            return;
        }
        je1.d dVar = new je1.d();
        for (Map.Entry entry : map.entrySet()) {
            dVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AKAbilityErrorCode.ABILITY_ERROR_INPUT_ERROR, (com.aliexpress.service.task.task.async.a) null, dVar, new b61.b() { // from class: com.aliexpress.w.library.page.open.source.j
            public final void onBusinessResult(BusinessResult businessResult) {
                OpenWalletVerifyDataSource.h(businessResult, lVar);
            }
        }, true).d(openWalletVerifyDataSource.a);
    }

    public static final void j(OpenWalletVerifyDataSource openWalletVerifyDataSource, Map map, kv1.l lVar) {
        openWalletVerifyDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147050084")) {
            iSurgeon.surgeon$dispatch("-1147050084", new Object[]{openWalletVerifyDataSource, map, lVar});
            return;
        }
        je1.c cVar = new je1.c();
        for (Map.Entry entry : map.entrySet()) {
            cVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, cVar, new com.aliexpress.android.order.usecase.a(lVar), true).d(openWalletVerifyDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.d
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> b(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881912730")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-881912730", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.source.OpenWalletVerifyDataSource$verifySmsCode$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1426294938")) {
                    iSurgeon2.surgeon$dispatch("-1426294938", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "setter");
                    OpenWalletVerifyDataSource.j(this.this$0, map, lVar);
                }
            }
        });
    }

    @Override // com.aliexpress.w.library.page.open.source.d
    @NotNull
    public final LiveData<com.alibaba.arch.c<SmsResp>> e(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2090339522")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-2090339522", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        return f(new kv1.l<kv1.l<? super com.alibaba.arch.c<SmsResp>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.source.OpenWalletVerifyDataSource$requestSmsCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kv1.l<? super com.alibaba.arch.c<SmsResp>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull kv1.l<? super com.alibaba.arch.c<SmsResp>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "512969824")) {
                    iSurgeon2.surgeon$dispatch("512969824", new Object[]{this, lVar});
                } else {
                    kotlin.jvm.internal.i.f(lVar, "setter");
                    OpenWalletVerifyDataSource.i(this.this$0, map, lVar);
                }
            }
        });
    }
}
