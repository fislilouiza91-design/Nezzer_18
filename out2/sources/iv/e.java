package iv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.ErrorLevel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements jv.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final jv.a a;

    @Nullable
    public e b;

    public e(@NotNull jv.a aVar) {
        this.a = aVar;
    }

    @Override // jv.a
    public final void a(@NotNull cv.b bVar, @NotNull ErrorLevel errorLevel) {
        e eVar;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1169161424")) {
            iSurgeon.surgeon$dispatch("-1169161424", new Object[]{this, bVar, errorLevel});
            return;
        }
        i.f(errorLevel, "errorLevel");
        this.a.a(bVar, errorLevel);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-826339312")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-826339312", new Object[]{this})).booleanValue();
        } else if (this.b == null) {
            zBooleanValue = false;
        }
        if (!zBooleanValue || (eVar = this.b) == null) {
            return;
        }
        eVar.a(bVar, errorLevel);
    }

    @NotNull
    public final e b(@NotNull jv.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764327617")) {
            return (e) iSurgeon.surgeon$dispatch("-764327617", new Object[]{this, aVar});
        }
        e eVar = new e(aVar);
        this.b = eVar;
        return eVar;
    }
}
