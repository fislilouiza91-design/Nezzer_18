package wj1;

import androidx.annotation.NonNull;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f72147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f72148b;

    public c(File file, String str) {
        this.f72147a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.f72148b = str;
    }

    @Override // wj1.r
    @NonNull
    public final File a() {
        return this.f72147a;
    }

    @Override // wj1.r
    @NonNull
    public final String b() {
        return this.f72148b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f72147a.equals(rVar.a()) && this.f72148b.equals(rVar.b());
    }

    public final int hashCode() {
        int iHashCode = this.f72147a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        return (iHashCode * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f72148b.hashCode();
    }

    public final String toString() {
        return a0.b(androidx.appcompat.view.a.a("SplitFileInfo{splitFile=", this.f72147a.toString(), ", splitId="), this.f72148b, "}");
    }
}
