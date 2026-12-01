package yy1;

import gz1.y;
import okhttp3.e0;
import okhttp3.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends e0 {
    public final String c;
    public final long d;
    public final y e;

    public h(@Nullable String str, long j, @NotNull y yVar) {
        this.c = str;
        this.d = j;
        this.e = yVar;
    }

    @Override // okhttp3.e0
    public final long h() {
        return this.d;
    }

    @Override // okhttp3.e0
    @Nullable
    public final v i() {
        String str = this.c;
        if (str == null) {
            return null;
        }
        v.f.getClass();
        return v.a.b(str);
    }

    @Override // okhttp3.e0
    @NotNull
    public final gz1.j n() {
        return this.e;
    }
}
