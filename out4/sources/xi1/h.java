package xi1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h<TResult> {
    public final b0 a = new b0();

    public final void a(@NonNull Exception exc) {
        this.a.r(exc);
    }

    public final void b(@Nullable TResult tresult) {
        this.a.s(tresult);
    }

    public final boolean c(@NonNull Exception exc) {
        b0 b0Var = this.a;
        b0Var.getClass();
        com.google.android.gms.common.internal.g.j(exc, "Exception must not be null");
        synchronized (b0Var.a) {
            try {
                if (b0Var.c) {
                    return false;
                }
                b0Var.c = true;
                b0Var.f = exc;
                b0Var.b.b(b0Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(@Nullable TResult tresult) {
        b0 b0Var = this.a;
        synchronized (b0Var.a) {
            try {
                if (b0Var.c) {
                    return false;
                }
                b0Var.c = true;
                b0Var.e = tresult;
                b0Var.b.b(b0Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
