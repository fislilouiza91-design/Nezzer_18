package j2;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004lifecycle.f1;
import androidx.p004lifecycle.x;
import k2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: j2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0655a<D> {
        @MainThread
        void a(@NonNull c<D> cVar);

        @MainThread
        void b(@NonNull c<D> cVar, D d12);

        @NonNull
        @MainThread
        c c(int i12);
    }

    @NonNull
    public static b b(@NonNull x xVar) {
        return new b(xVar, ((f1) xVar).getViewModelStore());
    }

    @MainThread
    public abstract void a(int i12);

    @Nullable
    public abstract c c();

    @NonNull
    @MainThread
    public abstract c d(int i12, @NonNull InterfaceC0655a interfaceC0655a);

    @NonNull
    @MainThread
    public abstract c e(int i12, @NonNull InterfaceC0655a interfaceC0655a);
}
