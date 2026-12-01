package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v<TResult, TContinuationResult> implements e<TContinuationResult>, d, b, w {
    public final Executor a;
    public final f b;
    public final b0 c;

    public v(@NonNull Executor executor, @NonNull f fVar, @NonNull b0 b0Var) {
        this.a = executor;
        this.b = fVar;
        this.c = b0Var;
    }

    @Override // xi1.w
    public final void a(@NonNull g gVar) {
        this.a.execute(new com.google.android.gms.measurement.internal.l(this, gVar, 2));
    }

    @Override // xi1.b
    public final void b() {
        this.c.t();
    }

    @Override // xi1.d
    public final void onFailure(@NonNull Exception exc) {
        this.c.r(exc);
    }

    @Override // xi1.e
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.c.s(tcontinuationresult);
    }

    @Override // xi1.w
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
