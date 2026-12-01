package oh1;

import androidx.annotation.Nullable;
import com.lazada.msg.ui.data.model.CardType;
import java.util.ArrayList;
import java.util.Arrays;
import nh1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends f {
    public final ArrayList a;
    public final byte[] b;

    public a() {
        throw null;
    }

    public a(ArrayList arrayList, byte[] bArr) {
        this.a = arrayList;
        this.b = bArr;
    }

    @Override // oh1.f
    public final Iterable<m> a() {
        return this.a;
    }

    @Override // oh1.f
    @Nullable
    public final byte[] b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.a.equals(fVar.a())) {
            return Arrays.equals(this.b, fVar instanceof a ? ((a) fVar).b : fVar.b());
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + "}";
    }
}
