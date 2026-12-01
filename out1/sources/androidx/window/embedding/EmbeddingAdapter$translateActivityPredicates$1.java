package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", CodeInputView.EMPTY_TEXT, "activity", "Landroid/app/Activity;", "invoke", "(Landroid/app/Activity;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class EmbeddingAdapter$translateActivityPredicates$1 extends Lambda implements kv1.l<Activity, Boolean> {
    final /* synthetic */ Set<a> $activityFilters;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbeddingAdapter$translateActivityPredicates$1(Set<a> set) {
        super(1);
        this.$activityFilters = set;
    }

    @NotNull
    public final Boolean invoke(@NotNull Activity activity) {
        boolean zA;
        ComponentName component;
        kotlin.jvm.internal.i.f(activity, "activity");
        Set<a> set = this.$activityFilters;
        boolean z10 = false;
        if (!(set != null) || !set.isEmpty()) {
            for (a aVar : set) {
                aVar.getClass();
                ComponentName componentName = aVar.f3690a;
                if (n.a(activity.getComponentName(), componentName)) {
                    zA = true;
                } else {
                    Intent intent = activity.getIntent();
                    zA = (intent == null || (component = intent.getComponent()) == null) ? false : n.a(component, componentName);
                }
                if (zA) {
                    z10 = true;
                    break;
                }
            }
        }
        return Boolean.valueOf(z10);
    }
}
