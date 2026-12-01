package df;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import rf1.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends c<Drawable> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@Nullable Object obj) {
        Drawable drawable = (Drawable) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788425812")) {
            iSurgeon.surgeon$dispatch("-788425812", new Object[]{this, drawable});
        } else {
            ((k) this).b.setImageDrawable(drawable);
        }
    }
}
