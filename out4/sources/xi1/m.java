package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements w {
    public final Executor a;
    public final a b;
    public final b0 c;

    public m(@NonNull Executor executor, @NonNull a aVar, @NonNull b0 b0Var) {
        this.a = executor;
        this.b = aVar;
        this.c = b0Var;
    }

    @Override // xi1.w
    public final void a(@NonNull g gVar) {
        this.a.execute(new l(this, gVar));
    }

    @Override // xi1.w
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
