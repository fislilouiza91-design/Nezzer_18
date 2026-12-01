package pe;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.s;
import ef1.f;
import ef1.g;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements g<InputStream, Bitmap> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f15302c;

    public c(ArrayList arrayList, a aVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f15300a = arrayList;
        this.f15301b = aVar;
        l.c(bVar, "Argument must not be null");
        this.f15302c = bVar;
    }

    public final boolean a(Object obj, f fVar) throws IOException {
        InputStream inputStream = (InputStream) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-244397152") ? ((Boolean) iSurgeon.surgeon$dispatch("-244397152", new Object[]{this, inputStream, fVar})).booleanValue() : ImageHeaderParser.ImageType.AVIF.equals(com.bumptech.glide.load.a.b(this.f15300a, inputStream, this.f15302c));
    }

    public final s b(Object obj, int i10, int i11, f fVar) throws IOException {
        InputStream inputStream = (InputStream) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1872954967") ? (s) iSurgeon.surgeon$dispatch("-1872954967", new Object[]{this, inputStream, Integer.valueOf(i10), Integer.valueOf(i11), fVar}) : this.f15301b.b(uf1.a.b(inputStream), i10, i11, fVar);
    }
}
