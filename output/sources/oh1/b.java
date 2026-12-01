package oh1;

import android.content.Context;
import androidx.annotation.NonNull;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f64310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vh1.a f64311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vh1.a f64312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f64313d;

    public b(Context context, vh1.a aVar, vh1.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f64310a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f64311b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f64312c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f64313d = str;
    }

    @Override // oh1.g
    public final Context a() {
        return this.f64310a;
    }

    @Override // oh1.g
    @NonNull
    public final String b() {
        return this.f64313d;
    }

    @Override // oh1.g
    public final vh1.a c() {
        return this.f64312c;
    }

    @Override // oh1.g
    public final vh1.a d() {
        return this.f64311b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f64310a.equals(gVar.a()) && this.f64311b.equals(gVar.d()) && this.f64312c.equals(gVar.c()) && this.f64313d.equals(gVar.b());
    }

    public final int hashCode() {
        return ((((((this.f64310a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f64311b.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f64312c.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f64313d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f64310a);
        sb2.append(", wallClock=");
        sb2.append(this.f64311b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f64312c);
        sb2.append(", backendName=");
        return a0.b(sb2, this.f64313d, "}");
    }
}
