package nh1;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends s {
    public final String a;
    public final byte[] b;
    public final Priority c;

    public static final class a extends s.a {
        public String a;
        public byte[] b;
        public Priority c;

        public final j a() {
            String strConcat = this.a == null ? " backendName" : "";
            if (this.c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new j(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }
    }

    public j(String str, byte[] bArr, Priority priority) {
        this.a = str;
        this.b = bArr;
        this.c = priority;
    }

    @Override // nh1.s
    public final String b() {
        return this.a;
    }

    @Override // nh1.s
    @Nullable
    public final byte[] c() {
        return this.b;
    }

    @Override // nh1.s
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Priority d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.a.equals(sVar.b())) {
            return Arrays.equals(this.b, sVar instanceof j ? ((j) sVar).b : sVar.c()) && this.c.equals(sVar.d());
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.b)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c.hashCode();
    }
}
