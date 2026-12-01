package df;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import rf1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends c<Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@Nullable Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437957001")) {
            iSurgeon.surgeon$dispatch("-1437957001", new Object[]{this, bitmap});
        } else {
            ((k) this).b.setImageBitmap(bitmap);
        }
    }
}
