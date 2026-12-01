package re;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.engine.s;
import ef1.f;
import ef1.g;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import jf1.i;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements g<InputStream, se.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f15664b;

    public b(ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f15663a = arrayList;
        l.c(bVar, "Argument must not be null");
        this.f15664b = bVar;
    }

    public final boolean a(@NonNull Object obj, @NonNull f fVar) throws IOException {
        InputStream inputStream = (InputStream) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52311802")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-52311802", new Object[]{this, inputStream, fVar})).booleanValue();
        }
        return true;
    }

    @Nullable
    public final s b(@NonNull Object obj, int i10, int i11, @NonNull f fVar) throws IOException {
        InputStream inputStream = (InputStream) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2063743229")) {
            return (s) iSurgeon.surgeon$dispatch("-2063743229", new Object[]{this, inputStream, Integer.valueOf(i10), Integer.valueOf(i11), fVar});
        }
        se.a aVar = new se.a();
        aVar.f15805a = uf1.a.d(uf1.a.b(inputStream));
        aVar.f15810f = com.bumptech.glide.load.a.b(this.f15663a, inputStream, this.f15664b);
        return new i(aVar);
    }
}
