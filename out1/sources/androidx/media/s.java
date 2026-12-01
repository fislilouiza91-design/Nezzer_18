package androidx.media;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f3094a;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        return this.f3094a.equals(((s) obj).f3094a);
    }

    public final int hashCode() {
        return this.f3094a.hashCode();
    }
}
