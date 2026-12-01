package androidx.p002lifecycle;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "view", "Landroidx/lifecycle/f1;", "invoke", "(Landroid/view/View;)Landroidx/lifecycle/f1;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class C0249ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2 extends Lambda implements l<View, f1> {
    public static final C0249ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2 INSTANCE = new C0249ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2();

    public C0249ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2() {
        super(1);
    }

    @Nullable
    public final f1 invoke(@NotNull View view) {
        i.f(view, "view");
        Object tag = view.getTag(2131368492);
        if (tag instanceof f1) {
            return (f1) tag;
        }
        return null;
    }
}
