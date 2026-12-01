package np1;

import android.graphics.drawable.GradientDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends GradientDrawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004999146")) {
            iSurgeon.surgeon$dispatch("-2004999146", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        int intrinsicWidth = getIntrinsicWidth();
        int i16 = i14 - i12;
        if (intrinsicWidth > 0 && i16 > intrinsicWidth) {
            int i17 = (i16 - intrinsicWidth) / 2;
            i12 += i17;
            i14 -= i17;
        }
        int intrinsicHeight = getIntrinsicHeight();
        int i18 = i15 - i13;
        if (intrinsicHeight > 0 && i18 > intrinsicHeight) {
            int i19 = (i18 - intrinsicHeight) / 2;
            i13 += i19;
            i15 -= i19;
        }
        super.setBounds(i12, i13, i14, i15);
    }
}
