package gf1;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends uf1.i<ef1.c, s<?>> implements i {
    public Engine a;

    @Override // gf1.i
    @SuppressLint({"InlinedApi"})
    public final void a(int i) {
        if (i >= 40) {
            clearMemory();
        } else if (i >= 20 || i == 15) {
            trimToSize(getMaxSize() / 2);
        }
    }

    @Override // gf1.i
    public final void b(@NonNull Engine engine) {
        this.a = engine;
    }

    @Override // gf1.i
    @Nullable
    public final /* bridge */ /* synthetic */ s c(@NonNull ef1.c cVar) {
        return (s) super.remove(cVar);
    }

    @Override // gf1.i
    @Nullable
    public final /* bridge */ /* synthetic */ s d(@NonNull ef1.c cVar, @Nullable s sVar) {
        return (s) super.put(cVar, sVar);
    }

    @Override // uf1.i
    public final int getSize(@Nullable s<?> sVar) {
        s<?> sVar2 = sVar;
        return sVar2 == null ? super.getSize(null) : sVar2.getSize();
    }

    @Override // uf1.i
    public final void onItemEvicted(@NonNull ef1.c cVar, @Nullable s<?> sVar) {
        s<?> sVar2 = sVar;
        Engine engine = this.a;
        if (engine == null || sVar2 == null) {
            return;
        }
        engine.onResourceRemoved(sVar2);
    }
}
