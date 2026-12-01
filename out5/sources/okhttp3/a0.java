package okhttp3;

import java.io.IOException;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends c0 {
    public final /* synthetic */ ByteString b;
    public final /* synthetic */ v c;

    public a0(ByteString byteString, v vVar) {
        this.b = byteString;
        this.c = vVar;
    }

    @Override // okhttp3.c0
    public final long a() {
        return this.b.size();
    }

    @Override // okhttp3.c0
    @Nullable
    public final v b() {
        return this.c;
    }

    @Override // okhttp3.c0
    public final void d(@NotNull gz1.i iVar) throws IOException {
        iVar.d0(this.b);
    }
}
