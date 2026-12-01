package nq1;

import com.aliexpress.htmlspannable.HtmlSpannable$processHtml$handler$3;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HtmlSpannable$processHtml$handler$3 f63240b;

    public c(d.a aVar, HtmlSpannable$processHtml$handler$3 htmlSpannable$processHtml$handler$3) {
        this.f63240b = htmlSpannable$processHtml$handler$3;
        this.f63239a = aVar.f63241a;
    }

    @Override // nq1.d
    public final void a(@NotNull String comment) {
        i.f(comment, "comment");
        this.f63239a.a(comment);
    }

    @Override // nq1.d
    public final void b(@NotNull String name, @NotNull String value, @Nullable String str) {
        i.f(name, "name");
        i.f(value, "value");
        this.f63239a.b(name, value, str);
    }

    @Override // nq1.d
    public final void c(@NotNull String text) {
        i.f(text, "text");
        invoke(text);
    }

    @Override // nq1.d
    public final void d(@NotNull String name) {
        i.f(name, "name");
        this.f63239a.d(name);
    }

    @Override // nq1.d
    public final void e(@NotNull String name, @NotNull Map<String, String> attributes, boolean z12) {
        i.f(name, "name");
        i.f(attributes, "attributes");
        this.f63239a.e(name, attributes, z12);
    }

    @Override // nq1.d
    public final void f(@NotNull String name, @NotNull String data) {
        i.f(name, "name");
        i.f(data, "data");
        this.f63239a.f(name, data);
    }

    @Override // nq1.d
    public final void g(@NotNull String name, boolean z12) {
        i.f(name, "name");
        this.f63239a.g(name, z12);
    }

    @Override // nq1.d
    public final void h() {
        this.f63239a.h();
    }

    @Override // nq1.d
    public final void onEnd() {
        this.f63239a.onEnd();
    }

    @Override // nq1.d
    public final void onError(@NotNull Exception exc) {
        this.f63239a.onError(exc);
    }
}
