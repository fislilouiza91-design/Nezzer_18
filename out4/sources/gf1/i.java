package gf1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface i {

    public interface a {
        void onResourceRemoved(@NonNull s<?> sVar);
    }

    void a(int i);

    void b(@NonNull Engine engine);

    @Nullable
    s<?> c(@NonNull ef1.c cVar);

    void clearMemory();

    @Nullable
    s<?> d(@NonNull ef1.c cVar, @Nullable s<?> sVar);

    long getCurrentSize();

    long getMaxSize();

    void setSizeMultiplier(float f);
}
