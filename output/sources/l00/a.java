package l00;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final float a(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441160105")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1441160105", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).floatValue();
        }
        if (i13 <= 0 || i12 <= 0) {
            return 1.0f;
        }
        if (i12 >= i13) {
            return 0.0f;
        }
        return 1.0f - (i12 / i13);
    }

    public final int b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "719721808") ? ((Integer) iSurgeon.surgeon$dispatch("719721808", new Object[]{this, 0, Integer.valueOf(i12)})).intValue() : -i12;
    }

    public final int c(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2087203990") ? ((Integer) iSurgeon.surgeon$dispatch("-2087203990", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).intValue() : i12 + i13 + i14;
    }

    public final boolean d(@Nullable k00.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029688890")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1029688890", new Object[]{this, aVar})).booleanValue();
        }
        return aVar != null && aVar.b();
    }
}
