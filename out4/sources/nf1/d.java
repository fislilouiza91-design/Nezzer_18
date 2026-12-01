package nf1;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.s;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements ef1.h<c> {
    @Override // ef1.h
    @NonNull
    public final EncodeStrategy a(@NonNull ef1.f fVar) {
        return EncodeStrategy.SOURCE;
    }

    @Override // ef1.b
    public final boolean encode(@NonNull Object obj, @NonNull File file, @NonNull ef1.f fVar) throws Throwable {
        try {
            uf1.a.e(file, ((c) ((s) obj).get()).getBuffer());
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
