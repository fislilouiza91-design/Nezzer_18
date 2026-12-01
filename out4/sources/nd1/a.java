package nd1;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.rep.BonusListRepository;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import sd1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final BonusListRepository a;

    public a(@NotNull BonusListRepository bonusListRepository) {
        i.f(bonusListRepository, "rep");
        this.a = bonusListRepository;
    }

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172774230")) {
            return (T) iSurgeon.surgeon$dispatch("1172774230", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new d(this.a);
    }
}
