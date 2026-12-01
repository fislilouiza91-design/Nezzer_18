package com.aliexpress.w.library.page.mobile.changephone;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nChangePhoneNewBindPhoneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangePhoneNewBindPhoneFragment.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,67:1\n215#2,2:68\n11#3,4:70\n*S KotlinDebug\n*F\n+ 1 ChangePhoneNewBindPhoneFragment.kt\ncom/aliexpress/w/library/page/mobile/changephone/ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1\n*L\n48#1:68,2\n53#1:70,4\n*E\n"})
public final class ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1 extends BaseDataSource implements com.aliexpress.w.library.page.open.source.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();
    public final /* synthetic */ ChangePhoneNewBindPhoneFragment.a b;

    public ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1(ChangePhoneNewBindPhoneFragment.a aVar) {
        this.b = aVar;
    }

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493438689")) {
            iSurgeon.surgeon$dispatch("493438689", new Object[]{lVar, businessResult});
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

    public static final void h(ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1 changePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1, Map map, final l lVar) {
        changePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446380946")) {
            iSurgeon.surgeon$dispatch("-446380946", new Object[]{changePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1, map, lVar});
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ChangePhoneNewBindPhoneFragment.a aVar = changePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1.b;
            if (!zHasNext) {
                kotlin.l lVar2 = kotlin.l.a;
                new eb0.b(CardType.SINGLE_GOOD, (com.aliexpress.service.task.task.async.a) null, aVar, new b61.b() { // from class: com.aliexpress.w.library.page.mobile.changephone.a
                    public final void onBusinessResult(BusinessResult businessResult) {
                        ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1.g(businessResult, lVar);
                    }
                }, true).d(changePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1.a);
                return;
            } else {
                Map.Entry entry = (Map.Entry) it.next();
                aVar.putRequest((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    @Override // com.aliexpress.w.library.page.open.source.a
    @NotNull
    public final LiveData<com.alibaba.arch.c<OpenWalletData>> d(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386553288")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-386553288", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<OpenWalletData>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.mobile.changephone.ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1$bindPhone$1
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
                if (InstrumentAPI.support(iSurgeon2, "-527000912")) {
                    iSurgeon2.surgeon$dispatch("-527000912", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    ChangePhoneNewBindPhoneFragment$providerOpenBindPhoneModel$dataSource$1.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
