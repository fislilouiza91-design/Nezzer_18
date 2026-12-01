package com.aliexpress.w.library.page.bonus.source;

import androidx.lifecycle.LiveData;
import com.alibaba.arch.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.bonus.bean.BonusHistoryDTO;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nBonusHistoryDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusHistoryDataSource.kt\ncom/aliexpress/w/library/page/bonus/source/BonusHistoryDataSource\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,48:1\n11#2,4:49\n*S KotlinDebug\n*F\n+ 1 BonusHistoryDataSource.kt\ncom/aliexpress/w/library/page/bonus/source/BonusHistoryDataSource\n*L\n45#1:49,4\n*E\n"})
public final class b extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639666684")) {
            iSurgeon.surgeon$dispatch("-1639666684", new Object[]{lVar, businessResult});
            return;
        }
        i.e(businessResult, "it");
        int i = businessResult.mResultCode;
        if (i != 0) {
            dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
        } else {
            Object data = businessResult.getData();
            if (!(data instanceof BonusHistoryDTO)) {
                data = null;
            }
            BonusHistoryDTO bonusHistoryDTO = (BonusHistoryDTO) data;
            dVar = bonusHistoryDTO != null ? new d(businessResult, bonusHistoryDTO) : new com.alibaba.arch.a(businessResult);
        }
        lVar.invoke(dVar);
    }

    public static final void h(b bVar, Map map, final l lVar) {
        final int i = 0;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148411830")) {
            iSurgeon.surgeon$dispatch("-1148411830", new Object[]{bVar, map, lVar});
            return;
        }
        ld1.a aVar = new ld1.a();
        for (String str : map.keySet()) {
            aVar.putRequest(str, (String) map.get(str));
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, aVar, new b61.b() { // from class: com.aliexpress.w.library.page.bonus.source.a
            public final void onBusinessResult(BusinessResult businessResult) {
                switch (i) {
                    case 0:
                        b.g(businessResult, (l) lVar);
                        break;
                    case 1:
                        hk0.c.a((hk0.a) lVar, businessResult);
                        break;
                    default:
                        q70.c.a.n((q70.c.a) lVar, businessResult);
                        break;
                }
            }
        }, true).d(bVar.a);
    }

    @NotNull
    public final LiveData i(@NotNull final LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717368300")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-717368300", new Object[]{this, linkedHashMap});
        }
        i.f(linkedHashMap, "params");
        return f(new l<l<? super com.alibaba.arch.c<BonusHistoryDTO>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.bonus.source.BonusHistoryDataSource$queryBonusHistory$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<BonusHistoryDTO>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<BonusHistoryDTO>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1893270964")) {
                    iSurgeon2.surgeon$dispatch("1893270964", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    b.h(this.this$0, linkedHashMap, lVar);
                }
            }
        });
    }
}
