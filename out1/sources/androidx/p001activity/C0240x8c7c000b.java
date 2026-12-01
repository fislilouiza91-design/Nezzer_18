package androidx.p001activity;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.activity.ViewTreeOnBackPressedDispatcherOwner$findViewTreeOnBackPressedDispatcherOwner$2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "Landroidx/activity/p;", "invoke", "(Landroid/view/View;)Landroidx/activity/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class C0240x8c7c000b extends Lambda implements l<View, p> {
    public static final C0240x8c7c000b INSTANCE = new C0240x8c7c000b();

    public C0240x8c7c000b() {
        super(1);
    }

    @Nullable
    public final p invoke(@NotNull View view) {
        i.f(view, "it");
        Object tag = view.getTag(2131368490);
        if (tag instanceof p) {
            return (p) tag;
        }
        return null;
    }
}
