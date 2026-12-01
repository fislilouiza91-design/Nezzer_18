package qb;

import com.ahe.android.hybridengine.r0;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.b;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public l<? super d, kotlin.l> f15444a;

    public final void a(@NotNull b bVar) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1976645082")) {
            iSurgeon.surgeon$dispatch("1976645082", new Object[]{this, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-265181927")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-265181927", new Object[]{this, bVar})).booleanValue();
        } else if (i.a(bVar.b(), "refreshData")) {
            if (bVar.c().a0() instanceof a) {
                r0 r0VarA0 = bVar.c().a0();
                i.d(r0VarA0, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
                l<? super d, kotlin.l> lVar = ((a) r0VarA0).f15444a;
                if (lVar != null) {
                    lVar.invoke(new d(SearchEventType.BUS_CARD_REFRESH_DATA, bVar, null, new Object[0], 4));
                }
            }
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1510215543")) {
            iSurgeon3.surgeon$dispatch("-1510215543", new Object[]{this, bVar});
            return;
        }
        if (bVar.c().a0() instanceof a) {
            r0 r0VarA1 = bVar.c().a0();
            i.d(r0VarA1, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.ahe.AHESearchUserContext");
            l<? super d, kotlin.l> lVar2 = ((a) r0VarA1).f15444a;
            if (lVar2 != null) {
                lVar2.invoke(new d(bVar.b(), bVar, null, new Object[0], 4));
            }
        }
    }

    @Nullable
    public final l<d, kotlin.l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "513426291") ? (l) iSurgeon.surgeon$dispatch("513426291", new Object[]{this}) : this.f15444a;
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-310568781")) {
            iSurgeon.surgeon$dispatch("-310568781", new Object[]{this, str});
        }
    }

    public final void d(@Nullable l<? super d, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1543029893")) {
            iSurgeon.surgeon$dispatch("1543029893", new Object[]{this, lVar});
        } else {
            this.f15444a = lVar;
        }
    }
}
