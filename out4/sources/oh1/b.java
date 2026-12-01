package oh1;

import android.content.Context;
import androidx.annotation.NonNull;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends g {
    public final Context a;
    public final vh1.a b;
    public final vh1.a c;
    public final String d;

    public b(Context context, vh1.a aVar, vh1.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // oh1.g
    public final Context a() {
        return this.a;
    }

    @Override // oh1.g
    @NonNull
    public final String b() {
        return this.d;
    }

    @Override // oh1.g
    public final vh1.a c() {
        return this.c;
    }

    @Override // oh1.g
    public final vh1.a d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a()) && this.b.equals(gVar.d()) && this.c.equals(gVar.c()) && this.d.equals(gVar.b());
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.b.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return a0.b(sb, this.d, "}");
    }
}
