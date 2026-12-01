package okhttp3;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 extends c0 {
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ v c;
    public final /* synthetic */ int d;

    public b0(byte[] bArr, v vVar, int i) {
        this.b = bArr;
        this.c = vVar;
        this.d = i;
    }

    @Override // okhttp3.c0
    public final long a() {
        return this.d;
    }

    @Override // okhttp3.c0
    @Nullable
    public final v b() {
        return this.c;
    }

    @Override // okhttp3.c0
    public final void d(@NotNull gz1.i iVar) throws IOException {
        iVar.X(this.d, this.b);
    }
}
