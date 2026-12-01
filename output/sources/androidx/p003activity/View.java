package androidx.p003activity;

import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2, reason: from Kotlin metadata */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Landroidx/activity/m;", AbilitySpanImpl.INVOKE, "(Landroid/view/View;)Landroidx/activity/m;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class View extends Lambda implements l<android.view.View, m> {
    public static final View INSTANCE = new View();

    public View() {
        super(1);
    }

    @Override // kv1.l
    @Nullable
    public final m invoke(@NotNull android.view.View it) {
        i.f(it, "it");
        Object tag = it.getTag(2131365783);
        if (tag instanceof m) {
            return (m) tag;
        }
        return null;
    }
}
