package kotlin.reflect.jvm.internal.impl.load.kotlin;

import aa0.z0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f58755a;

    public static final class a {
        @JvmStatic
        @NotNull
        public static y a(@NotNull hw1.d dVar) {
            if (dVar instanceof hw1.d.b) {
                hw1.d.b bVar = (hw1.d.b) dVar;
                String name = bVar.f55337a;
                kotlin.jvm.internal.i.f(name, "name");
                String desc = bVar.f55338b;
                kotlin.jvm.internal.i.f(desc, "desc");
                return new y(name.concat(desc));
            }
            if (!(dVar instanceof hw1.d.a)) {
                throw new NoWhenBranchMatchedException();
            }
            hw1.d.a aVar = (hw1.d.a) dVar;
            String name2 = aVar.f55335a;
            kotlin.jvm.internal.i.f(name2, "name");
            String desc2 = aVar.f55336b;
            kotlin.jvm.internal.i.f(desc2, "desc");
            return new y(ah1.e.a('#', name2, desc2));
        }
    }

    public y(String str) {
        this.f58755a = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.i.a(this.f58755a, ((y) obj).f58755a);
    }

    public final int hashCode() {
        return this.f58755a.hashCode();
    }

    @NotNull
    public final String toString() {
        return z0.b(new StringBuilder("MemberSignature(signature="), this.f58755a, ')');
    }
}
