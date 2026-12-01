package androidx.p003activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.DoNotInline;
import androidx.annotation.MainThread;
import androidx.annotation.RequiresApi;
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.v;
import androidx.p004lifecycle.x;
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
    public final Runnable f1156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final j<n> f1157b = new j<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final kv1.a<l> f1158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final OnBackInvokedCallback f1159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public OnBackInvokedDispatcher f1160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1161f;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/v;", "Landroidx/activity/a;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class LifecycleOnBackPressedCancellable implements v, androidx.p003activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Lifecycle f1162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final n f1163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public b f1164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f1165d;

        public LifecycleOnBackPressedCancellable(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, @NotNull Lifecycle lifecycle, n onBackPressedCallback) {
            i.f(onBackPressedCallback, "onBackPressedCallback");
            this.f1165d = onBackPressedDispatcher;
            this.f1162a = lifecycle;
            this.f1163b = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.p003activity.a
        public final void cancel() {
            this.f1162a.c(this);
            this.f1163b.f1199b.remove(this);
            b bVar = this.f1164c;
            if (bVar != null) {
                bVar.cancel();
            }
            this.f1164c = null;
        }

        @Override // androidx.p004lifecycle.v
        public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f1164c = this.f1165d.b(this.f1163b);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                b bVar = this.f1164c;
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
        public static final a f1166a = new a();

        @DoNotInline
        @NotNull
        public final OnBackInvokedCallback a(@NotNull final kv1.a<l> onBackInvoked) {
            i.f(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.o
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    a onBackInvoked2 = onBackInvoked;
                    i.f(onBackInvoked2, "$onBackInvoked");
                    onBackInvoked2.invoke();
                }
            };
        }

        @DoNotInline
        public final void b(@NotNull Object dispatcher, int i12, @NotNull Object callback) {
            i.f(dispatcher, "dispatcher");
            i.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i12, (OnBackInvokedCallback) callback);
        }

        @DoNotInline
        public final void c(@NotNull Object dispatcher, @NotNull Object callback) {
            i.f(dispatcher, "dispatcher");
            i.f(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    public final class b implements androidx.p003activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final n f1167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ OnBackPressedDispatcher f1168b;

        public b(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, n onBackPressedCallback) {
            i.f(onBackPressedCallback, "onBackPressedCallback");
            this.f1168b = onBackPressedDispatcher;
            this.f1167a = onBackPressedCallback;
        }

        @Override // androidx.p003activity.a
        public final void cancel() {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f1168b;
            j<n> jVar = onBackPressedDispatcher.f1157b;
            n nVar = this.f1167a;
            jVar.remove(nVar);
            nVar.f1199b.remove(this);
            if (Build.VERSION.SDK_INT >= 33) {
                nVar.f1200c = null;
                onBackPressedDispatcher.e();
            }
        }
    }

    @JvmOverloads
    public OnBackPressedDispatcher(@Nullable Runnable runnable) {
        this.f1156a = runnable;
        if (Build.VERSION.SDK_INT >= 33) {
            this.f1158c = new kv1.a<l>() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ l invoke() {
                    invoke2();
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OnBackPressedDispatcher.this.e();
                }
            };
            this.f1159d = a.f1166a.a(new kv1.a<l>() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ l invoke() {
                    invoke2();
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OnBackPressedDispatcher.this.d();
                }
            });
        }
    }

    @MainThread
    public final void a(@NotNull x owner, @NotNull n onBackPressedCallback) {
        i.f(owner, "owner");
        i.f(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycle = owner.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        onBackPressedCallback.f1199b.add(new LifecycleOnBackPressedCancellable(this, lifecycle, onBackPressedCallback));
        if (Build.VERSION.SDK_INT >= 33) {
            e();
            onBackPressedCallback.f1200c = this.f1158c;
        }
    }

    @MainThread
    @NotNull
    public final b b(@NotNull n onBackPressedCallback) {
        i.f(onBackPressedCallback, "onBackPressedCallback");
        this.f1157b.addLast(onBackPressedCallback);
        b bVar = new b(this, onBackPressedCallback);
        onBackPressedCallback.f1199b.add(bVar);
        if (Build.VERSION.SDK_INT >= 33) {
            e();
            onBackPressedCallback.f1200c = this.f1158c;
        }
        return bVar;
    }

    @MainThread
    public final boolean c() {
        j<n> jVar = this.f1157b;
        if (!(jVar != null) || !jVar.isEmpty()) {
            Iterator<n> it = jVar.iterator();
            while (it.hasNext()) {
                if (it.next().f1198a) {
                    return true;
                }
            }
        }
        return false;
    }

    @MainThread
    public final void d() {
        n nVarPrevious;
        j<n> jVar = this.f1157b;
        ListIterator<n> listIterator = jVar.listIterator(jVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                nVarPrevious = null;
                break;
            }
            nVarPrevious = listIterator.previous();
        } while (!nVarPrevious.f1198a);
        n nVar = nVarPrevious;
        if (nVar != null) {
            nVar.a();
        } else {
            this.f1156a.run();
        }
    }

    @RequiresApi(33)
    public final void e() {
        boolean zC = c();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1160e;
        OnBackInvokedCallback onBackInvokedCallback = this.f1159d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        a aVar = a.f1166a;
        if (zC && !this.f1161f) {
            aVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f1161f = true;
        } else {
            if (zC || !this.f1161f) {
                return;
            }
            aVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1161f = false;
        }
    }
}
