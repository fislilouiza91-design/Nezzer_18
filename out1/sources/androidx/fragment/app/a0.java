package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CopyOnWriteArrayList<a> f2563a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FragmentManager f2564b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final FragmentManager.FragmentLifecycleCallbacks f2565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2566b;

        public a(@NonNull FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z10) {
            this.f2565a = fragmentLifecycleCallbacks;
            this.f2566b = z10;
        }
    }

    public a0(@NonNull FragmentManager fragmentManager) {
        this.f2564b = fragmentManager;
    }

    public final void a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.a(fragment, bundle, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentActivityCreated(fragmentManager, fragment, bundle);
            }
        }
    }

    public final void b(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        FragmentActivity fragmentActivity = fragmentManager.f2493v.f2721b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.b(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentAttached(fragmentManager, fragment, fragmentActivity);
            }
        }
    }

    public final void c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.c(fragment, bundle, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentCreated(fragmentManager, fragment, bundle);
            }
        }
    }

    public final void d(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.d(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentDestroyed(fragmentManager, fragment);
            }
        }
    }

    public final void e(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.e(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentDetached(fragmentManager, fragment);
            }
        }
    }

    public final void f(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.f(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentPaused(fragmentManager, fragment);
            }
        }
    }

    public final void g(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        FragmentActivity fragmentActivity = fragmentManager.f2493v.f2721b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.g(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentPreAttached(fragmentManager, fragment, fragmentActivity);
            }
        }
    }

    public final void h(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.h(fragment, bundle, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentPreCreated(fragmentManager, fragment, bundle);
            }
        }
    }

    public final void i(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.i(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentResumed(fragmentManager, fragment);
            }
        }
    }

    public final void j(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.j(fragment, bundle, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
            }
        }
    }

    public final void k(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.k(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentStarted(fragmentManager, fragment);
            }
        }
    }

    public final void l(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.l(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentStopped(fragmentManager, fragment);
            }
        }
    }

    public final void m(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.m(fragment, view, bundle, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentViewCreated(fragmentManager, fragment, view, bundle);
            }
        }
    }

    public final void n(@NonNull Fragment fragment, boolean z10) {
        FragmentManager fragmentManager = this.f2564b;
        Fragment fragment2 = fragmentManager.f2495x;
        if (fragment2 != null) {
            fragment2.getParentFragmentManager().f2485n.n(fragment, true);
        }
        for (a aVar : this.f2563a) {
            if (!z10 || aVar.f2566b) {
                aVar.f2565a.onFragmentViewDestroyed(fragmentManager, fragment);
            }
        }
    }
}
