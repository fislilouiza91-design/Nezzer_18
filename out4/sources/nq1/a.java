package nq1;

import com.aliexpress.htmlspannable.HtmlSpannable;
import com.facebook.AuthenticationTokenClaims;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements d {
    public final /* synthetic */ d a;
    public final /* synthetic */ HtmlSpannable.processHtml.handler.2 b;

    public a(d.a aVar, HtmlSpannable.processHtml.handler.2 r2) {
        this.b = r2;
        this.a = aVar.a;
    }

    @Override // nq1.d
    public final void a(@NotNull String str) {
        i.f(str, "comment");
        this.a.a(str);
    }

    @Override // nq1.d
    public final void b(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        i.f(str2, "value");
        this.a.b(str, str2, str3);
    }

    @Override // nq1.d
    public final void c(@NotNull String str) {
        i.f(str, "text");
        this.a.c(str);
    }

    @Override // nq1.d
    public final void d(@NotNull String str) {
        i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        this.a.d(str);
    }

    @Override // nq1.d
    public final void e(@NotNull String str, @NotNull Map<String, String> map, boolean z) {
        i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        i.f(map, "attributes");
        this.a.e(str, map, z);
    }

    @Override // nq1.d
    public final void f(@NotNull String str, @NotNull String str2) {
        i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        i.f(str2, "data");
        this.a.f(str, str2);
    }

    @Override // nq1.d
    public final void g(@NotNull String str, boolean z) {
        i.f(str, AuthenticationTokenClaims.JSON_KEY_NAME);
        this.b.invoke(str, Boolean.valueOf(z));
    }

    @Override // nq1.d
    public final void h() {
        this.a.h();
    }

    @Override // nq1.d
    public final void onEnd() {
        this.a.onEnd();
    }

    @Override // nq1.d
    public final void onError(@NotNull Exception exc) {
        this.a.onError(exc);
    }
}
