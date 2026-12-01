package p51;

import com.aliexpress.service.task.task.BusinessResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a<T> extends hz0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BusinessResult f65530a;

    public a(@NotNull BusinessResult businessResult) {
        this.f65530a = businessResult;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.i.a(this.f65530a, ((a) obj).f65530a);
    }

    public final int hashCode() {
        return this.f65530a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ApiEmptyResponse(result=" + this.f65530a + ')';
    }
}
