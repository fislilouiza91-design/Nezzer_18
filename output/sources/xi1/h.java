package xi1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f73066a = new b0();

    public final void a(@NonNull Exception exc) {
        this.f73066a.r(exc);
    }

    public final void b(@Nullable TResult tresult) {
        this.f73066a.s(tresult);
    }

    public final boolean c(@NonNull Exception exc) {
        b0 b0Var = this.f73066a;
        b0Var.getClass();
        com.google.android.gms.common.internal.g.j(exc, "Exception must not be null");
        synchronized (b0Var.f73058a) {
            try {
                if (b0Var.f73060c) {
                    return false;
                }
                b0Var.f73060c = true;
                b0Var.f73063f = exc;
                b0Var.f73059b.b(b0Var);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean d(@Nullable TResult tresult) {
        b0 b0Var = this.f73066a;
        synchronized (b0Var.f73058a) {
            try {
                if (b0Var.f73060c) {
                    return false;
                }
                b0Var.f73060c = true;
                b0Var.f73062e = tresult;
                b0Var.f73059b.b(b0Var);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
