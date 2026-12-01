package tf1;

import androidx.annotation.NonNull;
import anet.channel.session.h;
import java.security.MessageDigest;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements ef1.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f69169b;

    public d(@NonNull Object obj) {
        l.c(obj, "Argument must not be null");
        this.f69169b = obj;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f69169b.equals(((d) obj).f69169b);
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return this.f69169b.hashCode();
    }

    public final String toString() {
        return h.c(new StringBuilder("ObjectKey{object="), this.f69169b, '}');
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f69169b.toString().getBytes(ef1.c.f52174a));
    }
}
