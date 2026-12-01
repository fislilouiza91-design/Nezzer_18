package tf1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements ef1.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f69168b = new c();

    @Override // ef1.c
    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof ef1.c) && obj.hashCode() == super.hashCode();
    }

    public final String toString() {
        return "EmptySignature";
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
    }
}
