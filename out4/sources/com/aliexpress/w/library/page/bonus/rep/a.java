package com.aliexpress.w.library.page.bonus.rep;

import androidx.lifecycle.d0;
import com.alibaba.arch.c;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusHistoryDTO;
import com.aliexpress.w.library.page.bonus.source.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    static {
        new eb0.a();
    }

    public a(@NotNull b bVar) {
        this.a = bVar;
    }

    public static void a(BonusHistoryRepository$queryBonusHistory$1$1 bonusHistoryRepository$queryBonusHistory$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2047584111")) {
            iSurgeon.surgeon$dispatch("-2047584111", new Object[]{bonusHistoryRepository$queryBonusHistory$1$1, obj});
        } else {
            bonusHistoryRepository$queryBonusHistory$1$1.invoke(obj);
        }
    }

    @NotNull
    public final d0 b(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1503497388")) {
            return (d0) iSurgeon.surgeon$dispatch("-1503497388", new Object[]{this, linkedHashMap});
        }
        i.f(linkedHashMap, "params");
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.e, (Object) null));
        d0Var.n(this.a.i(linkedHashMap), new com.aliexpress.android.placeorder.ui.b(new l<c<BonusHistoryDTO>, kotlin.l>() { // from class: com.aliexpress.w.library.page.bonus.rep.BonusHistoryRepository$queryBonusHistory$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((c<BonusHistoryDTO>) obj);
                return kotlin.l.a;
            }

            public final void invoke(c<BonusHistoryDTO> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1570341120")) {
                    iSurgeon2.surgeon$dispatch("-1570341120", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 2));
        return d0Var;
    }
}
