package df;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import rf1.j;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final <Z> j<Z> a(ImageView imageView, Class<?> cls, h hVar, we.b bVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127374600")) {
            return (j) iSurgeon.surgeon$dispatch("2127374600", new Object[]{this, imageView, cls, hVar, bVar, Boolean.valueOf(z10)});
        }
        if (Bitmap.class.equals(cls)) {
            return new a(imageView, hVar, bVar, z10);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new b(imageView, hVar, bVar, z10);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
