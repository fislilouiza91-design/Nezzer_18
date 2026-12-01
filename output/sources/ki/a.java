package ki;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.i;
import kotlin.reflect.l;
import nv1.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> implements d<Fragment, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f57755a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nv1.d
    public final void a(Fragment fragment, l property, Object obj) {
        i.g(property, "property");
        this.f57755a = obj;
    }

    @Override // nv1.c
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final T b(@NotNull Fragment fragment, @NotNull l<?> property) {
        i.g(property, "property");
        T t7 = this.f57755a;
        if (t7 != null) {
            return t7;
        }
        throw new IllegalStateException("should never call auto-cleared-value get when it might not be available");
    }
}
