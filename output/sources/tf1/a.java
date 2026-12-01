package tf1;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements ef1.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f69165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ef1.c f69166c;

    public a(int i12, ef1.c cVar) {
        this.f69165b = i12;
        this.f69166c = cVar;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f69165b == aVar.f69165b && this.f69166c.equals(aVar.f69166c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return m.h(this.f69165b, this.f69166c);
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f69166c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f69165b).array());
    }
}
