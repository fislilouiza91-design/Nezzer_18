package we;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends DownsampleStrategy {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
    public final DownsampleStrategy.SampleSizeRounding a(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113846419")) {
            return (DownsampleStrategy.SampleSizeRounding) iSurgeon.surgeon$dispatch("-2113846419", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
        }
        return Math.max(i13, i12) >= 16000 ? DownsampleStrategy.SampleSizeRounding.MEMORY : DownsampleStrategy.SampleSizeRounding.QUALITY;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
    public final float b(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445736619")) {
            return ((Float) iSurgeon.surgeon$dispatch("1445736619", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)})).floatValue();
        }
        if (Math.max(i12, i13) < 16000) {
            int iMin = Math.min(i13 / i15, i12 / i14);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
        if (i15 > 16000) {
            i15 = 16000;
        }
        if (i14 > 16000) {
            i14 = 16000;
        }
        return Math.min((i15 * 1.0f) / i13, (i14 * 1.0f) / i12);
    }
}
