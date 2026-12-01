package okhttp3;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends c0 {
    public final /* synthetic */ File b;
    public final /* synthetic */ v c;

    public z(File file, v vVar) {
        this.b = file;
        this.c = vVar;
    }

    @Override // okhttp3.c0
    public final long a() {
        return this.b.length();
    }

    @Override // okhttp3.c0
    @Nullable
    public final v b() {
        return this.c;
    }

    @Override // okhttp3.c0
    public final void d(@NotNull gz1.i iVar) throws IOException {
        File file = this.b;
        Logger logger = gz1.t.a;
        gz1.r rVarF = gz1.s.f(new FileInputStream(file));
        try {
            iVar.K(rVarF);
            rVarF.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(rVarF, th);
                throw th2;
            }
        }
    }
}
