package p51;

import com.aliexpress.service.task.task.BusinessResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b<T> extends hz0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BusinessResult f65531a;

    public b(@NotNull BusinessResult result) {
        kotlin.jvm.internal.i.f(result, "result");
        this.f65531a = result;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.i.a(this.f65531a, ((b) obj).f65531a);
    }

    public final int hashCode() {
        return this.f65531a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ApiErrorResponse(result=" + this.f65531a + ')';
    }
}
