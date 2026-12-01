package tf1;

import androidx.annotation.NonNull;
import anet.channel.session.h;
import java.security.MessageDigest;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements ef1.c {
    public final Object b;

    public d(@NonNull Object obj) {
        l.c(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return h.c(new StringBuilder("ObjectKey{object="), this.b, '}');
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(ef1.c.a));
    }
}
