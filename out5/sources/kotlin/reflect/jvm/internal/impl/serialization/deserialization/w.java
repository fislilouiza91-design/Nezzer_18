package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import androidx.credentials.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w<T> {
    public final gw1.c a;
    public final gw1.c b;
    public final gw1.c c;
    public final gw1.c d;

    @NotNull
    public final String e;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.b f;

    public w(gw1.c cVar, gw1.c cVar2, gw1.c cVar3, gw1.c cVar4, @NotNull String filePath, @NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.i.f(filePath, "filePath");
        kotlin.jvm.internal.i.f(classId, "classId");
        this.a = cVar;
        this.b = cVar2;
        this.c = cVar3;
        this.d = cVar4;
        this.e = filePath;
        this.f = classId;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.a.equals(wVar.a) && kotlin.jvm.internal.i.a(this.b, wVar.b) && kotlin.jvm.internal.i.a(this.c, wVar.c) && this.d.equals(wVar.d) && kotlin.jvm.internal.i.a(this.e, wVar.e) && kotlin.jvm.internal.i.a(this.f, wVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        gw1.c cVar = this.b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        gw1.c cVar2 = this.c;
        return this.f.hashCode() + d1.a((this.d.hashCode() + ((iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 31)) * 31, 31, this.e);
    }

    @NotNull
    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.a + ", compilerVersion=" + this.b + ", languageVersion=" + this.c + ", expectedVersion=" + this.d + ", filePath=" + this.e + ", classId=" + this.f + ')';
    }
}
