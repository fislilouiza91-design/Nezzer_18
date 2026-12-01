package td0;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Drawable a(int i12, float f12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298249480")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-298249480", new Object[]{Integer.valueOf(i12), Float.valueOf(f12), Integer.valueOf(i13), Integer.valueOf(i14)});
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f12);
        gradientDrawable.setColor(i12);
        gradientDrawable.setStroke(i13, i14);
        return gradientDrawable;
    }
}
