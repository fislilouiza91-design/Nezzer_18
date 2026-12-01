package we;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends DownsampleStrategy {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final DownsampleStrategy.SampleSizeRounding a(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113846419")) {
            return (DownsampleStrategy.SampleSizeRounding) iSurgeon.surgeon$dispatch("-2113846419", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        return Math.max(i11, i10) >= 16000 ? DownsampleStrategy.SampleSizeRounding.MEMORY : DownsampleStrategy.SampleSizeRounding.QUALITY;
    }

    public final float b(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445736619")) {
            return ((Float) iSurgeon.surgeon$dispatch("1445736619", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)})).floatValue();
        }
        if (Math.max(i10, i11) < 16000) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
        if (i13 > 16000) {
            i13 = 16000;
        }
        if (i12 > 16000) {
            i12 = 16000;
        }
        return Math.min((i13 * 1.0f) / i11, (i12 * 1.0f) / i10);
    }
}
