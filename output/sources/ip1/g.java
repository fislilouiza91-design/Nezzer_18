package ip1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends a<g> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ip1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26226732")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-26226732", new Object[]{this})).intValue();
        }
        return 5;
    }

    @Override // ip1.a
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076583430")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2076583430", new Object[]{this})).intValue();
        }
        return 5;
    }

    public final g f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448079206")) {
            return (g) iSurgeon.surgeon$dispatch("1448079206", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f56522a.put("videoDuration", Integer.valueOf(i12));
        return this;
    }

    public final g g(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410476025")) {
            return (g) iSurgeon.surgeon$dispatch("410476025", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f56522a.put("height", Integer.valueOf(i12));
        return this;
    }

    public final g h(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637132928")) {
            return (g) iSurgeon.surgeon$dispatch("1637132928", new Object[]{this, str});
        }
        this.f56524c.put("localPreviewImagePath", str);
        return this;
    }

    public final g i(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617902052")) {
            return (g) iSurgeon.surgeon$dispatch("-1617902052", new Object[]{this, str});
        }
        this.f56524c.put("localVideoPath", str);
        return this;
    }

    public final g j(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "674230342")) {
            return (g) iSurgeon.surgeon$dispatch("674230342", new Object[]{this, Integer.valueOf(i12)});
        }
        this.f56522a.put("width", Integer.valueOf(i12));
        return this;
    }
}
