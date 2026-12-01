package com.aliexpress.w.library.page.home.source;

import androidx.lifecycle.LiveData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.home.bean.WalletDTO;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nWalletHomeDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletHomeDataSource.kt\ncom/aliexpress/w/library/page/home/source/WalletHomeDataSource\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,51:1\n215#2,2:52\n11#3,4:54\n*S KotlinDebug\n*F\n+ 1 WalletHomeDataSource.kt\ncom/aliexpress/w/library/page/home/source/WalletHomeDataSource\n*L\n44#1:52,2\n48#1:54,4\n*E\n"})
public final class WalletHomeDataSource extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927616780")) {
            iSurgeon.surgeon$dispatch("927616780", new Object[]{lVar, businessResult});
            return;
        }
        i.e(businessResult, "it");
        int i = businessResult.mResultCode;
        if (i != 0) {
            dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
        } else {
            Object data = businessResult.getData();
            if (!(data instanceof WalletDTO)) {
                data = null;
            }
            WalletDTO walletDTO = (WalletDTO) data;
            dVar = walletDTO != null ? new com.alibaba.arch.d(businessResult, walletDTO) : new com.alibaba.arch.a(businessResult);
        }
        lVar.invoke(dVar);
    }

    public static final void h(WalletHomeDataSource walletHomeDataSource, Map map, final l lVar) {
        walletHomeDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808501981")) {
            iSurgeon.surgeon$dispatch("-808501981", new Object[]{walletHomeDataSource, map, lVar});
            return;
        }
        xd1.e eVar = new xd1.e();
        for (Map.Entry entry : map.entrySet()) {
            eVar.putRequest((String) entry.getKey(), (String) entry.getValue());
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(100012, (com.aliexpress.service.task.task.async.a) null, eVar, new b61.b() { // from class: com.aliexpress.w.library.page.home.source.e
            public final void onBusinessResult(BusinessResult businessResult) {
                WalletHomeDataSource.g(businessResult, lVar);
            }
        }, true).d(walletHomeDataSource.a);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.c<WalletDTO>> i(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636121235")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1636121235", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<WalletDTO>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.source.WalletHomeDataSource$openWalletStatus$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<WalletDTO>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<WalletDTO>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2025533075")) {
                    iSurgeon2.surgeon$dispatch("2025533075", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    WalletHomeDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
