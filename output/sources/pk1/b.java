package pk1;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, Object> f65786b;

    public b(String str, Map<Class<?>, Object> map) {
        this.f65785a = str;
        this.f65786b = map;
    }

    @NonNull
    public static b a(@NonNull String str) {
        return new b(str, Collections.EMPTY_MAP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f65785a.equals(bVar.f65785a) && this.f65786b.equals(bVar.f65786b);
    }

    public final int hashCode() {
        return this.f65786b.hashCode() + (this.f65785a.hashCode() * 31);
    }

    @NonNull
    public final String toString() {
        return "FieldDescriptor{name=" + this.f65785a + ", properties=" + this.f65786b.values() + "}";
    }
}
