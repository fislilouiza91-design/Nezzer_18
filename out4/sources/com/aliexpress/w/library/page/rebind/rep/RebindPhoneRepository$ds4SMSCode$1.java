package com.aliexpress.w.library.page.rebind.rep;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nRebindPhoneRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RebindPhoneRepository.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindPhoneRepository$ds4SMSCode$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,68:1\n215#2,2:69\n11#3,4:71\n*S KotlinDebug\n*F\n+ 1 RebindPhoneRepository.kt\ncom/aliexpress/w/library/page/rebind/rep/RebindPhoneRepository$ds4SMSCode$1\n*L\n59#1:69,2\n63#1:71,4\n*E\n"})
public final class RebindPhoneRepository$ds4SMSCode$1 extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391897652")) {
            iSurgeon.surgeon$dispatch("-1391897652", new Object[]{lVar, businessResult});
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

    public static final void h(RebindPhoneRepository$ds4SMSCode$1 rebindPhoneRepository$ds4SMSCode$1, Map map, l lVar) {
        rebindPhoneRepository$ds4SMSCode$1.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205907555")) {
            iSurgeon.surgeon$dispatch("1205907555", new Object[]{rebindPhoneRepository$ds4SMSCode$1, map, lVar});
            return;
        }
        d dVar = new d();
        for (Map.Entry entry : map.entrySet()) {
            dVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(10004, (com.aliexpress.service.task.task.async.a) null, dVar, new com.aliexpress.module.home.v4.source.c(lVar, 1), true).d(rebindPhoneRepository$ds4SMSCode$1.a);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> i(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269036300")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-269036300", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository$ds4SMSCode$1$getSMSCode$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1487172476")) {
                    iSurgeon2.surgeon$dispatch("-1487172476", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    RebindPhoneRepository$ds4SMSCode$1.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
