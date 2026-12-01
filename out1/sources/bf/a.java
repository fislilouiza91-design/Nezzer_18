package bf;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.load.resource.bitmap.i;
import ef1.c;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ue.b f4538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<d> f4539c;

    public final Bitmap b(@NonNull d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783797594")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("783797594", new Object[]{this, dVar, bitmap, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        this.f4539c = new WeakReference<>(dVar);
        return this.f4538b.a(this, bitmap, i10, i11);
    }

    @NonNull
    public final Bitmap c(int i10, int i11, Bitmap.Config config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908748025")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1908748025", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), config});
        }
        d dVar = this.f4539c.get();
        Bitmap bitmap = dVar != null ? dVar.get(i10, i11, config) : null;
        return bitmap == null ? Bitmap.createBitmap(i10, i11, config) : bitmap;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341036760")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-341036760", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f4538b.equals(((a) obj).f4538b);
        }
        return false;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718238943") ? ((Integer) iSurgeon.surgeon$dispatch("718238943", new Object[]{this})).intValue() : this.f4538b.getID().hashCode();
    }

    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236964428")) {
            iSurgeon.surgeon$dispatch("-236964428", new Object[]{this, messageDigest});
        } else {
            messageDigest.update(this.f4538b.getID().getBytes(c.a));
        }
    }
}
