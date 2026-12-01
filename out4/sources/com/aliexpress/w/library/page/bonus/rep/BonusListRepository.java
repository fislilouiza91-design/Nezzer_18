package com.aliexpress.w.library.page.bonus.rep;

import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.page.c;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.aliexpress.w.library.page.bonus.source.BonusListDataSource;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class BonusListRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final BonusListRepository c = new BonusListRepository(new BonusListDataSource());

    @NotNull
    public final BonusListDataSource a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final BonusListRepository a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1808540149") ? (BonusListRepository) iSurgeon.surgeon$dispatch("1808540149", new Object[]{this}) : BonusListRepository.c;
        }
    }

    public BonusListRepository(@NotNull BonusListDataSource bonusListDataSource) {
        this.a = bonusListDataSource;
    }

    public static void a(BonusListRepository$queryBonusList$1$1 bonusListRepository$queryBonusList$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1724201201")) {
            iSurgeon.surgeon$dispatch("1724201201", new Object[]{bonusListRepository$queryBonusList$1$1, obj});
        } else {
            bonusListRepository$queryBonusList$1$1.invoke(obj);
        }
    }

    @NotNull
    public final d0<i<BonusListDTO>> b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1113635084")) {
            return (d0) iSurgeon.surgeon$dispatch("-1113635084", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "params");
        final d0<i<BonusListDTO>> d0Var = new d0<>();
        d0Var.m(new i(h.e, (Object) null));
        d0Var.n(this.a.i(map), new c(new l<com.alibaba.arch.c<BonusListDTO>, kotlin.l>() { // from class: com.aliexpress.w.library.page.bonus.rep.BonusListRepository$queryBonusList$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((com.alibaba.arch.c<BonusListDTO>) obj);
                return kotlin.l.a;
            }

            public final void invoke(com.alibaba.arch.c<BonusListDTO> cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "74253606")) {
                    iSurgeon2.surgeon$dispatch("74253606", new Object[]{this, cVar});
                } else {
                    d0Var.m(cVar.a());
                }
            }
        }, 2));
        return d0Var;
    }
}
