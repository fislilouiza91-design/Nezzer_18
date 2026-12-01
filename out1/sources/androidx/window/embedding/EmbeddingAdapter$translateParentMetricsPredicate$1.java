package androidx.window.embedding;

import android.graphics.Rect;
import android.os.Build;
import android.view.WindowMetrics;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "windowMetrics", "Landroid/view/WindowMetrics;", "invoke", "(Landroid/view/WindowMetrics;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class EmbeddingAdapter$translateParentMetricsPredicate$1 extends Lambda implements kv1.l<WindowMetrics, Boolean> {
    final /* synthetic */ SplitRule $splitRule;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$translateParentMetricsPredicate$1(SplitRule splitRule) {
        super(1);
        this.$splitRule = splitRule;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(e.a(obj));
    }

    @NotNull
    public final Boolean invoke(@NotNull WindowMetrics windowMetrics) {
        kotlin.jvm.internal.i.f(windowMetrics, "windowMetrics");
        SplitRule splitRule = this.$splitRule;
        splitRule.getClass();
        boolean z10 = false;
        if (Build.VERSION.SDK_INT > 30) {
            Rect rectA = SplitRule.a.f3689a.a(windowMetrics);
            int i10 = splitRule.f3685a;
            boolean z11 = i10 == 0 || rectA.width() >= i10;
            int i11 = splitRule.f3686b;
            boolean z12 = i11 == 0 || Math.min(rectA.width(), rectA.height()) >= i11;
            if (z11 && z12) {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }
}
