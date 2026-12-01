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
    public ue.b f5903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<d> f5904c;

    @Override // com.bumptech.glide.load.resource.bitmap.i
    public final Bitmap b(@NonNull d dVar, @NonNull Bitmap bitmap, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "783797594")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("783797594", new Object[]{this, dVar, bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        this.f5904c = new WeakReference<>(dVar);
        return this.f5903b.a(this, bitmap, i12, i13);
    }

    @NonNull
    public final Bitmap c(int i12, int i13, Bitmap.Config config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908748025")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1908748025", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), config});
        }
        d dVar = this.f5904c.get();
        Bitmap bitmap = dVar != null ? dVar.get(i12, i13, config) : null;
        return bitmap == null ? Bitmap.createBitmap(i12, i13, config) : bitmap;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341036760")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-341036760", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f5903b.equals(((a) obj).f5903b);
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "718238943") ? ((Integer) iSurgeon.surgeon$dispatch("718238943", new Object[]{this})).intValue() : this.f5903b.getID().hashCode();
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-236964428")) {
            iSurgeon.surgeon$dispatch("-236964428", new Object[]{this, messageDigest});
        } else {
            messageDigest.update(this.f5903b.getID().getBytes(c.f52174a));
        }
    }
}
