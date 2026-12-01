package e1;

import android.content.Context;
import android.content.Intent;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    public static final class C0503a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Serializable f51823a;

        public C0503a(Serializable serializable) {
            this.f51823a = serializable;
        }
    }

    @NotNull
    public abstract Intent a(@NotNull Context context, I i12);

    @Nullable
    public C0503a<O> b(@NotNull Context context, I i12) {
        return null;
    }

    public abstract O c(int i12, @Nullable Intent intent);
}
