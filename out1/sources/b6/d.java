package b6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d<ExposeKey, ExposeData> implements g<ExposeKey, ExposeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f4488a;

    public d(@Nullable String str) {
        if (str == null) {
            this.f4488a = "default_exposure";
        } else {
            this.f4488a = str;
        }
    }

    @Override // b6.g
    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-421507565")) {
            iSurgeon.surgeon$dispatch("-421507565", new Object[]{this});
        } else {
            ((d6.d) this).c().prepare();
        }
    }

    @Override // b6.g
    public void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921254907")) {
            iSurgeon.surgeon$dispatch("-1921254907", new Object[]{this});
        } else {
            ((d6.d) this).c().destroy();
        }
    }

    @Override // b6.g
    @NonNull
    public final String key() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2007511955") ? (String) iSurgeon.surgeon$dispatch("-2007511955", new Object[]{this}) : this.f4488a;
    }
}
