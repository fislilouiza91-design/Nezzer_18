package hw1;

import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d {

    public static final class a extends d {

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public a(@NotNull String name, @NotNull String desc) {
            i.f(name, "name");
            i.f(desc, "desc");
            this.a = name;
            this.b = desc;
        }

        @Override // hw1.d
        @NotNull
        public final String a() {
            return this.a + ':' + this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }
    }

    public static final class b extends d {

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public b(@NotNull String name, @NotNull String desc) {
            i.f(name, "name");
            i.f(desc, "desc");
            this.a = name;
            this.b = desc;
        }

        @Override // hw1.d
        @NotNull
        public final String a() {
            return this.a + this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }
    }

    @NotNull
    public abstract String a();

    @NotNull
    public final String toString() {
        return a();
    }
}
