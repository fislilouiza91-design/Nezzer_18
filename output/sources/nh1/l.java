package nh1;

import androidx.annotation.NonNull;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kh1.b f63044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f63045b;

    public l(@NonNull kh1.b bVar, @NonNull byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f63044a = bVar;
        this.f63045b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f63044a.equals(lVar.f63044a)) {
            return Arrays.equals(this.f63045b, lVar.f63045b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f63044a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.f63045b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f63044a + ", bytes=[...]}";
    }
}
