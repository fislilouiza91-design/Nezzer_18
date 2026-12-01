package androidx.window.flow;

import androidx.window.extensions.layout.WindowLayoutInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/window/extensions/layout/WindowLayoutInfo;", "value", "Lkotlin/l;", "invoke", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class ExtensionWindowLayoutInfoBackend$registerLayoutChangeCallback$1$2$disposableToken$1 extends Lambda implements l<WindowLayoutInfo, kotlin.l> {
    final /* synthetic */ a.C0032a $consumer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionWindowLayoutInfoBackend$registerLayoutChangeCallback$1$2$disposableToken$1(a.C0032a c0032a) {
        super(1);
        this.$consumer = c0032a;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((WindowLayoutInfo) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull WindowLayoutInfo windowLayoutInfo) {
        i.f(windowLayoutInfo, "value");
        this.$consumer.getClass();
        throw null;
    }
}
