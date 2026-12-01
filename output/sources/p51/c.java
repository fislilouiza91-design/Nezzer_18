package p51;

import com.aliexpress.service.task.task.BusinessResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c<T> extends hz0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BusinessResult f65532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f65533b;

    public c(@NotNull BusinessResult businessResult, T t7) {
        this.f65532a = businessResult;
        this.f65533b = t7;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.i.a(this.f65532a, cVar.f65532a) && kotlin.jvm.internal.i.a(this.f65533b, cVar.f65533b);
    }

    public final int hashCode() {
        int iHashCode = this.f65532a.hashCode() * 31;
        T t7 = this.f65533b;
        return iHashCode + (t7 == null ? 0 : t7.hashCode());
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ApiSuccessResponse(result=");
        sb2.append(this.f65532a);
        sb2.append(", data=");
        return anet.channel.session.h.c(sb2, this.f65533b, ')');
    }
}
