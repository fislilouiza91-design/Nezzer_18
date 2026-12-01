package androidx.p001activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.MainThread;
import androidx.annotation.RequiresApi;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,317:1\n1747#2,3:318\n533#2,6:321\n*S KotlinDebug\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n*L\n194#1:318,3\n209#1:321,6\n*E\n"})
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Runnable f628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final j<n> f629b = new j<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final kv1.a<l> f630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final OnBackInvokedCallback f631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public OnBackInvokedDispatcher f632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f633f;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/v;", "Landroidx/activity/a;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class LifecycleOnBackPressedCancellable implements v, androidx.p001activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Lifecycle f634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final n f635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public b f636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f637d;

        public LifecycleOnBackPressedCancellable(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, @NotNull Lifecycle lifecycle, n nVar) {
            i.f(nVar, "onBackPressedCallback");
            this.f637d = onBackPressedDispatcher;
            this.f634a = lifecycle;
            this.f635b = nVar;
            lifecycle.a(this);
        }

        @Override // androidx.p001activity.a
        public final void cancel() {
            this.f634a.c(this);
            this.f635b.f671b.remove(this);
            b bVar = this.f636c;
            if (bVar != null) {
                bVar.cancel();
            }
            this.f636c = null;
        }

        @Override // androidx.p002lifecycle.v
        public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f636c = this.f637d.b(this.f635b);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                b bVar = this.f636c;
                if (bVar != null) {
                    bVar.cancel();
                }
            }
        }
    }

    @RequiresApi(33)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f638a = new a();

        @DoNotInline
        @NotNull
        public final OnBackInvokedCallback a(@NotNull final kv1.a<l> aVar) {
            i.f(aVar, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.o
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    a aVar2 = aVar;
                    i.f(aVar2, "$onBackInvoked");
                    aVar2.invoke();
                }
            };
        }

        @DoNotInline
        public final void b(@NotNull Object obj, int i10, @NotNull Object obj2) {
            i.f(obj, "dispatcher");
            i.f(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        public final void c(@NotNull Object obj, @NotNull Object obj2) {
            i.f(obj, "dispatcher");
            i.f(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    public final class b implements androidx.p001activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final n f639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f640b;

        public b(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, n nVar) {
            i.f(nVar, "onBackPressedCallback");
            this.f640b = onBackPressedDispatcher;
            this.f639a = nVar;
        }

        @Override // androidx.p001activity.a
        public final void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f640b;
            j<n> jVar = onBackPressedDispatcher.f629b;
            n nVar = this.f639a;
            jVar.remove(nVar);
            nVar.f671b.remove(this);
            if (Build.VERSION.SDK_INT >= 33) {
                nVar.f672c = null;
                onBackPressedDispatcher.e();
            }
        }
    }

    @JvmOverloads
    public OnBackPressedDispatcher(@Nullable Runnable runnable) {
        this.f628a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f630c = new kv1.a<l>() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m6invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m6invoke() {
                    OnBackPressedDispatcher.this.e();
                }
            };
            this.f631d = a.f638a.a(new kv1.a<l>() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m7invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m7invoke() {
                    OnBackPressedDispatcher.this.d();
                }
            });
        }
    }

    @MainThread
    public final void a(@NotNull x xVar, @NotNull n nVar) {
        i.f(xVar, "owner");
        i.f(nVar, "onBackPressedCallback");
        Lifecycle lifecycle = xVar.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        nVar.f671b.add(new LifecycleOnBackPressedCancellable(this, lifecycle, nVar));
        if (Build.VERSION.SDK_INT >= 33) {
            e();
            nVar.f672c = this.f630c;
        }
    }

    @MainThread
    @NotNull
    public final b b(@NotNull n nVar) {
        i.f(nVar, "onBackPressedCallback");
        this.f629b.addLast(nVar);
        b bVar = new b(this, nVar);
        nVar.f671b.add(bVar);
        if (Build.VERSION.SDK_INT >= 33) {
            e();
            nVar.f672c = this.f630c;
        }
        return bVar;
    }

    @MainThread
    public final boolean c() {
        j<n> jVar = this.f629b;
        if (!(jVar != null) || !jVar.isEmpty()) {
            Iterator it = jVar.iterator();
            while (it.hasNext()) {
                if (((n) it.next()).f670a) {
                    return true;
                }
            }
        }
        return false;
    }

    @MainThread
    public final void d() {
        Object objPrevious;
        j<n> jVar = this.f629b;
        ListIterator listIterator = jVar.listIterator(jVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((n) objPrevious).f670a);
        n nVar = (n) objPrevious;
        if (nVar != null) {
            nVar.a();
        } else {
            this.f628a.run();
        }
    }

    @RequiresApi(33)
    public final void e() {
        boolean zC = c();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f632e;
        OnBackInvokedCallback onBackInvokedCallback = this.f631d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        a aVar = a.f638a;
        if (zC && !this.f633f) {
            aVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f633f = true;
        } else {
            if (zC || !this.f633f) {
                return;
            }
            aVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f633f = false;
        }
    }
}
