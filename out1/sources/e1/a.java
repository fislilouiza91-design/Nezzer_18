package e1;

import android.content.Context;
import android.content.Intent;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: e1.a$a, reason: collision with other inner class name */
    public static final class C0109a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Serializable f12973a;

        public C0109a(Serializable serializable) {
            this.f12973a = serializable;
        }
    }

    @NotNull
    public abstract Intent a(@NotNull Context context, I i10);

    @Nullable
    public C0109a<O> b(@NotNull Context context, I i10) {
        return null;
    }

    public abstract O c(int i10, @Nullable Intent intent);
}
