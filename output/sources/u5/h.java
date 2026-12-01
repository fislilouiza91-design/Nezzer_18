package u5;

import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(@NonNull ImageView imageView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069815059")) {
            iSurgeon.surgeon$dispatch("-1069815059", new Object[]{imageView, Integer.valueOf(i12)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        ColorFilter colorMatrixColorFilter = null;
        if (InstrumentAPI.support(iSurgeon2, "779372677")) {
            iSurgeon2.surgeon$dispatch("779372677", new Object[]{imageView, Integer.valueOf(i12), null});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1248411956")) {
            colorMatrixColorFilter = (ColorFilter) iSurgeon3.surgeon$dispatch("1248411956", new Object[]{Integer.valueOf(i12)});
        } else if (i12 == 1) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        }
        if (colorMatrixColorFilter != null) {
            imageView.setColorFilter(colorMatrixColorFilter);
        } else {
            imageView.clearColorFilter();
        }
    }
}
