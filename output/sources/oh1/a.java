package oh1;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;
import java.util.ArrayList;
import java.util.Arrays;
import nh1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f64308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f64309b;

    public a() {
        throw null;
    }

    public a(ArrayList arrayList, byte[] bArr) {
        this.f64308a = arrayList;
        this.f64309b = bArr;
    }

    @Override // oh1.f
    public final Iterable<m> a() {
        return this.f64308a;
    }

    @Override // oh1.f
    @Nullable
    public final byte[] b() {
        return this.f64309b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f64308a.equals(fVar.a())) {
            return Arrays.equals(this.f64309b, fVar instanceof a ? ((a) fVar).f64309b : fVar.b());
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f64308a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.f64309b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f64308a + ", extras=" + Arrays.toString(this.f64309b) + "}";
    }
}
