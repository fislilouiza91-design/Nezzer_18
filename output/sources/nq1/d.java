package nq1;

import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface d {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public d f63241a;
    }

    void a(@NotNull String str);

    void b(@NotNull String str, @NotNull String str2, @Nullable String str3);

    void c(@NotNull String str);

    void d(@NotNull String str);

    void e(@NotNull String str, @NotNull Map<String, String> map, boolean z12);

    void f(@NotNull String str, @NotNull String str2);

    void g(@NotNull String str, boolean z12);

    void h();

    void onEnd();

    void onError(@NotNull Exception exc);

    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f63242a = new b();

        @Override // nq1.d
        public final void a(@NotNull String comment) {
            i.f(comment, "comment");
        }

        @Override // nq1.d
        public final void b(@NotNull String name, @NotNull String value, @Nullable String str) {
            i.f(name, "name");
            i.f(value, "value");
        }

        @Override // nq1.d
        public final void c(@NotNull String text) {
            i.f(text, "text");
        }

        @Override // nq1.d
        public final void d(@NotNull String name) {
            i.f(name, "name");
        }

        @Override // nq1.d
        public final void e(@NotNull String name, @NotNull Map<String, String> attributes, boolean z12) {
            i.f(name, "name");
            i.f(attributes, "attributes");
        }

        @Override // nq1.d
        public final void f(@NotNull String name, @NotNull String data) {
            i.f(name, "name");
            i.f(data, "data");
        }

        @Override // nq1.d
        public final void g(@NotNull String name, boolean z12) {
            i.f(name, "name");
        }

        @Override // nq1.d
        public final void h() {
        }

        @Override // nq1.d
        public final void onEnd() {
        }

        @Override // nq1.d
        public final void onError(@NotNull Exception exc) {
        }
    }
}
