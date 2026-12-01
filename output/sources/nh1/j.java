package nh1;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.datatransport.Priority;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f63032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Priority f63033c;

    public static final class a extends s.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f63034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f63035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Priority f63036c;

        public final j a() {
            String strConcat = this.f63034a == null ? " backendName" : "";
            if (this.f63036c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new j(this.f63034a, this.f63035b, this.f63036c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f63034a = str;
            return this;
        }
    }

    public j(String str, byte[] bArr, Priority priority) {
        this.f63031a = str;
        this.f63032b = bArr;
        this.f63033c = priority;
    }

    @Override // nh1.s
    public final String b() {
        return this.f63031a;
    }

    @Override // nh1.s
    @Nullable
    public final byte[] c() {
        return this.f63032b;
    }

    @Override // nh1.s
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Priority d() {
        return this.f63033c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f63031a.equals(sVar.b())) {
            return Arrays.equals(this.f63032b, sVar instanceof j ? ((j) sVar).f63032b : sVar.c()) && this.f63033c.equals(sVar.d());
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f63031a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ Arrays.hashCode(this.f63032b)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f63033c.hashCode();
    }
}
