package com.aliexpress.w.library.page.bonus.source;

import androidx.lifecycle.LiveData;
import com.alibaba.arch.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.w.library.page.base.BaseDataSource;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import q70.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nBonusListDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusListDataSource.kt\ncom/aliexpress/w/library/page/bonus/source/BonusListDataSource\n+ 2 AeApiResponse.kt\ncom/alibaba/aliexpress/arch/AeApiResponse\n*L\n1#1,48:1\n11#2,4:49\n*S KotlinDebug\n*F\n+ 1 BonusListDataSource.kt\ncom/aliexpress/w/library/page/bonus/source/BonusListDataSource\n*L\n44#1:49,4\n*E\n"})
public final class BonusListDataSource extends BaseDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eb0.a a = new eb0.a();

    public static void g(BusinessResult businessResult, l lVar) {
        com.alibaba.arch.b dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1564045810")) {
            iSurgeon.surgeon$dispatch("-1564045810", new Object[]{lVar, businessResult});
            return;
        }
        i.e(businessResult, "it");
        int i = businessResult.mResultCode;
        if (i != 0) {
            dVar = i != 2 ? new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException()) : new com.alibaba.arch.b(businessResult, businessResult.getResultMsg(), businessResult.getException());
        } else {
            Object data = businessResult.getData();
            if (!(data instanceof BonusListDTO)) {
                data = null;
            }
            BonusListDTO bonusListDTO = (BonusListDTO) data;
            dVar = bonusListDTO != null ? new d(businessResult, bonusListDTO) : new com.alibaba.arch.a(businessResult);
        }
        lVar.invoke(dVar);
    }

    public static final void h(BonusListDataSource bonusListDataSource, Map map, final l lVar) {
        final int i = 0;
        bonusListDataSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113800064")) {
            iSurgeon.surgeon$dispatch("-2113800064", new Object[]{bonusListDataSource, map, lVar});
            return;
        }
        ld1.b bVar = new ld1.b();
        for (String str : map.keySet()) {
            bVar.putRequest(str, (String) map.get(str));
        }
        kotlin.l lVar2 = kotlin.l.a;
        new eb0.b(AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR, (com.aliexpress.service.task.task.async.a) null, bVar, new b61.b() { // from class: com.aliexpress.w.library.page.bonus.source.c
            public final void onBusinessResult(BusinessResult businessResult) {
                switch (i) {
                    case 0:
                        BonusListDataSource.g(businessResult, (l) lVar);
                        break;
                    default:
                        h.a.n((h.a) lVar, businessResult);
                        break;
                }
            }
        }, true).d(bonusListDataSource.a);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.c<BonusListDTO>> i(@NotNull final Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878950218")) {
            return (LiveData) iSurgeon.surgeon$dispatch("878950218", new Object[]{this, map});
        }
        i.f(map, "params");
        return f(new l<l<? super com.alibaba.arch.c<BonusListDTO>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.w.library.page.bonus.source.BonusListDataSource$queryBonusList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((l<? super com.alibaba.arch.c<BonusListDTO>, kotlin.l>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull l<? super com.alibaba.arch.c<BonusListDTO>, kotlin.l> lVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1148327696")) {
                    iSurgeon2.surgeon$dispatch("-1148327696", new Object[]{this, lVar});
                } else {
                    i.f(lVar, "setter");
                    BonusListDataSource.h(this.this$0, map, lVar);
                }
            }
        });
    }
}
