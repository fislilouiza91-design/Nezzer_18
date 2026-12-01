package androidx.p002lifecycle;

import android.os.Bundle;
import androidx.p003savedstate.b;
import java.util.Map;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,221:1\n215#2,2:222\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n*L\n146#1:222,2\n*E\n"})
public final class SavedStateHandlesProvider implements b.InterfaceC0029b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f2867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Bundle f2869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e f2870d;

    public SavedStateHandlesProvider(@NotNull b bVar, @NotNull final f1 f1Var) {
        i.f(bVar, "savedStateRegistry");
        this.f2867a = bVar;
        this.f2870d = f.b(new a<p0>() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final p0 m82invoke() {
                return SavedStateHandleSupport.c(f1Var);
            }
        });
    }

    @Override // androidx.p003savedstate.b.InterfaceC0029b
    @NotNull
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2869c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((p0) this.f2870d.getValue()).f2944a.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleSaveState = ((o0) entry.getValue()).f2937e.saveState();
            if (!i.a(bundleSaveState, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleSaveState);
            }
        }
        this.f2868b = false;
        return bundle;
    }
}
