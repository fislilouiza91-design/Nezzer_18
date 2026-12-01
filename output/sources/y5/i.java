package y5;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f73791b = new HashSet();

    public i(int i12) {
        this.f73790a = i12;
    }

    public final boolean a(Object obj) {
        z5.a aVar = (z5.a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1753409964") ? ((Boolean) iSurgeon.surgeon$dispatch("1753409964", new Object[]{this, aVar})).booleanValue() : this.f73791b.contains(Integer.valueOf(aVar.hashCode()));
    }

    public final void b(e eVar, @NonNull Object obj, @NonNull String str) {
        z5.a aVar = (z5.a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1295006943")) {
            iSurgeon.surgeon$dispatch("-1295006943", new Object[]{this, eVar, aVar, str});
            return;
        }
        HashSet hashSet = this.f73791b;
        if (hashSet.contains(Integer.valueOf(aVar.hashCode())) || hashSet.size() >= this.f73790a) {
            return;
        }
        hashSet.add(Integer.valueOf(aVar.hashCode()));
        aVar.a();
    }

    public final void c(e eVar, @NonNull Object obj, @NonNull String str) {
        z5.a aVar = (z5.a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585468911")) {
            iSurgeon.surgeon$dispatch("1585468911", new Object[]{this, eVar, aVar, str});
            return;
        }
        HashSet hashSet = this.f73791b;
        if (hashSet.contains(Integer.valueOf(aVar.hashCode()))) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-357641412")) {
                iSurgeon2.surgeon$dispatch("-357641412", new Object[]{this, aVar});
            } else {
                hashSet.remove(Integer.valueOf(aVar.hashCode()));
            }
            aVar.b();
        }
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "807882071") ? ((Integer) iSurgeon.surgeon$dispatch("807882071", new Object[]{this})).intValue() : Math.max(0, this.f73790a - this.f73791b.size());
    }
}
