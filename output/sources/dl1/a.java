package dl1;

import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51382b;

    public a(String str, String str2) {
        this.f51381a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f51382b = str2;
    }

    @Override // dl1.d
    @Nonnull
    public final String a() {
        return this.f51381a;
    }

    @Override // dl1.d
    @Nonnull
    public final String b() {
        return this.f51382b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f51381a.equals(dVar.a()) && this.f51382b.equals(dVar.b());
    }

    public final int hashCode() {
        return ((this.f51381a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f51382b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f51381a);
        sb2.append(", version=");
        return a0.b(sb2, this.f51382b, "}");
    }
}
