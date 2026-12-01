package androidx.p003activity;

import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nOnBackPressedCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1855#2,2:86\n*S KotlinDebug\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n*L\n67#1:86,2\n*E\n"})
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<a> f1199b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a<l> f1200c;

    public n(boolean z12) {
        this.f1198a = z12;
    }

    @MainThread
    public abstract void a();

    @MainThread
    public final void b() {
        Iterator<T> it = this.f1199b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).cancel();
        }
    }

    @MainThread
    public final void c(boolean z12) {
        this.f1198a = z12;
        a<l> aVar = this.f1200c;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
