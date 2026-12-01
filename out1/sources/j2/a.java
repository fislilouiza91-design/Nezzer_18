package j2;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p002lifecycle.f1;
import androidx.p002lifecycle.x;
import k2.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: j2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0142a<D> {
        @MainThread
        void a(@NonNull c<D> cVar);

        @MainThread
        void b(@NonNull c<D> cVar, D d10);

        @NonNull
        @MainThread
        c c(int i10);
    }

    @NonNull
    public static b b(@NonNull x xVar) {
        return new b(xVar, ((f1) xVar).getViewModelStore());
    }

    @MainThread
    public abstract void a(int i10);

    @Nullable
    public abstract c c();

    @NonNull
    @MainThread
    public abstract c d(int i10, @NonNull InterfaceC0142a interfaceC0142a);

    @NonNull
    @MainThread
    public abstract c e(int i10, @NonNull InterfaceC0142a interfaceC0142a);
}
