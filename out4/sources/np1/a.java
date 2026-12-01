package np1;

import android.graphics.drawable.GradientDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends GradientDrawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004999146")) {
            iSurgeon.surgeon$dispatch("-2004999146", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        int intrinsicWidth = getIntrinsicWidth();
        int i5 = i3 - i;
        if (intrinsicWidth > 0 && i5 > intrinsicWidth) {
            int i6 = (i5 - intrinsicWidth) / 2;
            i += i6;
            i3 -= i6;
        }
        int intrinsicHeight = getIntrinsicHeight();
        int i7 = i4 - i2;
        if (intrinsicHeight > 0 && i7 > intrinsicHeight) {
            int i8 = (i7 - intrinsicHeight) / 2;
            i2 += i8;
            i4 -= i8;
        }
        super.setBounds(i, i2, i3, i4);
    }
}
