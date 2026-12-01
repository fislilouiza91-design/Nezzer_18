package v50;

import android.graphics.drawable.BitmapDrawable;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends DraweeSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int i;
    public final int j;

    public a(@Nullable String str, int i, int i2) {
        super(str, i, i2);
        this.i = i;
        this.j = i2;
    }

    public final void c(@Nullable BitmapDrawable bitmapDrawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057417389")) {
            iSurgeon.surgeon$dispatch("2057417389", new Object[]{this, bitmapDrawable});
            return;
        }
        int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
        int i = this.j;
        d(intrinsicHeight > 0 ? (int) ((bitmapDrawable.getIntrinsicWidth() / bitmapDrawable.getIntrinsicHeight()) * i) : this.i, i);
        super.c(bitmapDrawable);
    }
}
