package com.aliexpress.w.library.page.mobile.changephone;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nChangePhoneSmsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangePhoneSmsFragment.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneSMSDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,152:1\n215#2,2:153\n215#2,2:155\n11#3,4:157\n11#3,4:161\n*S KotlinDebug\n*F\n+ 1 ChangePhoneSmsFragment.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneSMSDataSource\n*L\n121#1:153,2\n145#1:155,2\n125#1:157,4\n149#1:161,4\n*E\n"})
public final class ChangePhoneSMSDataSource extends BaseDataSource implements com.aliexpress.w.library.page.open.source.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797667173")) {
            iSurgeon.surgeon$dispatch("-797667173", new Object[]{lVar, businessResult});
            return;
        }
        i.e(businessResult, "it");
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

    public static void h(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070259210")) {
            iSurgeon.surgeon$dispatch("-1070259210", new Object[]{lVar, businessResult});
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

    public static final void i(ChangePhoneSMSDataSource changePhoneSMSDataSource, Map map, final l lVar) {
        changePhoneSMSDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135484172")) {
            iSurgeon.surgeon$dispatch("-1135484172", new Object[]{changePhoneSMSDataSource, map, lVar});
            return;
        }
        d dVar = new d();
        for (Map.Entry entry : map.entrySet()) {
            dVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(10004, (com.aliexpress.service.task.task.async.a) null, dVar, new b61.b() { // from class: com.aliexpress.w.library.page.mobile.changephone.c
            public final void onBusinessResult(BusinessResult businessResult) {
                ChangePhoneSMSDataSource.g(businessResult, lVar);
            }
        }, true).d(changePhoneSMSDataSource.a);
    }

    public static final void j(ChangePhoneSMSDataSource changePhoneSMSDataSource, Map map, l lVar) {
        changePhoneSMSDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896765724")) {
            iSurgeon.surgeon$dispatch("896765724", new Object[]{changePhoneSMSDataSource, map, lVar});
            return;
        }
        e eVar = new e();
        for (Map.Entry entry : map.entrySet()) {
            eVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(CardType.SINGLE_GOOD, (com.aliexpress.service.task.task.async.a) null, eVar, new com.aliexpress.android.home.base.debug.d(lVar, 1), true).d(changePhoneSMSDataSource.a);
    }

    @Override // com.aliexpress.w.library.page.open.source.d
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> b(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142541850")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-142541850", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.mobile.changephone.ChangePhoneSMSDataSource$verifySmsCode$1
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
                if (InstrumentAPI.support(iSurgeon2, "-647872794")) {
                    iSurgeon2.surgeon$dispatch("-647872794", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    ChangePhoneSMSDataSource.j(this.this$0, map, lVar);
                }
            }
        });
    }

    @Override // com.aliexpress.w.library.page.open.source.d
    @NotNull
    public final LiveData<com.alibaba.arch.c<SmsResp>> e(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-644678722")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-644678722", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<SmsResp>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.mobile.changephone.ChangePhoneSMSDataSource$requestSmsCode$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<SmsResp>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<SmsResp>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1125747488")) {
                    iSurgeon2.surgeon$dispatch("-1125747488", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    ChangePhoneSMSDataSource.i(this.this$0, map, lVar);
                }
            }
        });
    }
}
