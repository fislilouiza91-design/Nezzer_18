package hw1;

import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f55335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f55336b;

        public a(@NotNull String name, @NotNull String desc) {
            i.f(name, "name");
            i.f(desc, "desc");
            this.f55335a = name;
            this.f55336b = desc;
        }

        @Override // hw1.d
        @NotNull
        public final String a() {
            return this.f55335a + ':' + this.f55336b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.f55335a, aVar.f55335a) && i.a(this.f55336b, aVar.f55336b);
        }

        public final int hashCode() {
            return this.f55336b.hashCode() + (this.f55335a.hashCode() * 31);
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f55337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f55338b;

        public b(@NotNull String name, @NotNull String desc) {
            i.f(name, "name");
            i.f(desc, "desc");
            this.f55337a = name;
            this.f55338b = desc;
        }

        @Override // hw1.d
        @NotNull
        public final String a() {
            return this.f55337a + this.f55338b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.f55337a, bVar.f55337a) && i.a(this.f55338b, bVar.f55338b);
        }

        public final int hashCode() {
            return this.f55338b.hashCode() + (this.f55337a.hashCode() * 31);
        }
    }

    @NotNull
    public abstract String a();

    @NotNull
    public final String toString() {
        return a();
    }
}
