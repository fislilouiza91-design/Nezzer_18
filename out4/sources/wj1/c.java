package wj1;

import androidx.annotation.NonNull;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends r {
    public final File a;
    public final String b;

    public c(File file, String str) {
        this.a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.b = str;
    }

    @Override // wj1.r
    @NonNull
    public final File a() {
        return this.a;
    }

    @Override // wj1.r
    @NonNull
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.a.equals(rVar.a()) && this.b.equals(rVar.b());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        return (iHashCode * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.b.hashCode();
    }

    public final String toString() {
        return a0.b(androidx.appcompat.view.a.a("SplitFileInfo{splitFile=", this.a.toString(), ", splitId="), this.b, "}");
    }
}
