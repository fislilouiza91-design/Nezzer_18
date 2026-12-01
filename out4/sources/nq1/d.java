package nq1;

import com.facebook.AuthenticationTokenClaims;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface d {

    public static final class a {

        @NotNull
        public d a;
    }

    void a(@NotNull String str);

    void b(@NotNull String str, @NotNull String str2, @Nullable String str3);

    void c(@NotNull String str);

    void d(@NotNull String str);

    void e(@NotNull String str, @NotNull Map<String, String> map, boolean z);

    void f(@NotNull String str, @NotNull String str2);

    void g(@NotNull String str, boolean z);

    void h();

    void onEnd();

    void onError(@NotNull Exception exc);

    public static final class b implements d {

        @NotNull
        public static final b a = new b();

        @Override // nq1.d
        public final void a(@NotNull String str) {
            i.f(str, "comment");
        }

        @Override // nq1.d
        public final void b(@NotNull String str, @NotNull String str2, @Nullable String str3) {
            i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
            i.f(str2, "value");
        }

        @Override // nq1.d
        public final void c(@NotNull String str) {
            i.f(str, "text");
        }

        @Override // nq1.d
        public final void d(@NotNull String str) {
            i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        }

        @Override // nq1.d
        public final void e(@NotNull String str, @NotNull Map<String, String> map, boolean z) {
            i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
            i.f(map, "attributes");
        }

        @Override // nq1.d
        public final void f(@NotNull String str, @NotNull String str2) {
            i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
            i.f(str2, "data");
        }

        @Override // nq1.d
        public final void g(@NotNull String str, boolean z) {
            i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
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
