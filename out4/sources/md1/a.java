package md1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.BonusListDTO;
import com.aliexpress.w.library.page.bonus.bean.BonusType;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BonusType a;

    @NotNull
    public final BonusListDTO b;

    public a(@NotNull BonusType bonusType, @NotNull BonusListDTO bonusListDTO) {
        i.f(bonusType, "type");
        i.f(bonusListDTO, "resp");
        this.a = bonusType;
        this.b = bonusListDTO;
    }

    @NotNull
    public final BonusListDTO a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197245078") ? (BonusListDTO) iSurgeon.surgeon$dispatch("197245078", new Object[]{this}) : this.b;
    }

    @NotNull
    public final BonusType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-453810929") ? (BonusType) iSurgeon.surgeon$dispatch("-453810929", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1223354284")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1223354284", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "73675787") ? ((Integer) iSurgeon.surgeon$dispatch("73675787", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842399065")) {
            return (String) iSurgeon.surgeon$dispatch("1842399065", new Object[]{this});
        }
        return "ListData(type=" + this.a + ", resp=" + this.b + ')';
    }
}
