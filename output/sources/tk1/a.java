package tk1;

import com.lazada.msg.ui.data.model.CardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f69422b;

    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f69421a = str;
        this.f69422b = arrayList;
    }

    @Override // tk1.k
    public final List<String> a() {
        return this.f69422b;
    }

    @Override // tk1.k
    public final String b() {
        return this.f69421a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f69421a.equals(kVar.b()) && this.f69422b.equals(kVar.a());
    }

    public final int hashCode() {
        return ((this.f69421a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f69422b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f69421a + ", usedDates=" + this.f69422b + "}";
    }
}
