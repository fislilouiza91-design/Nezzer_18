package kb0;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import dh0.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f57631e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<WeakReference<Activity>> f57632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<WeakReference<Activity>> f57633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f57634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC0677a f57635d;

    /* JADX INFO: renamed from: kb0.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0677a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: kb0.a$a$a, reason: collision with other inner class name */
        @TargetApi(14)
        public static class C0678a extends AbstractC0677a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final BaseInitApplication f57636a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a f57637b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final C0679a f57638c = new C0679a();

            /* JADX INFO: renamed from: kb0.a$a$a$a, reason: collision with other inner class name */
            public class C0679a implements Application.ActivityLifecycleCallbacks {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public C0679a() {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1848063882")) {
                        iSurgeon.surgeon$dispatch("1848063882", new Object[]{this, activity, bundle});
                    } else {
                        C0678a.this.f57637b.a(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1095610311")) {
                        iSurgeon.surgeon$dispatch("-1095610311", new Object[]{this, activity});
                    } else {
                        C0678a.this.f57637b.e(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "944173134")) {
                        iSurgeon.surgeon$dispatch("944173134", new Object[]{this, activity});
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1183905541")) {
                        iSurgeon.surgeon$dispatch("-1183905541", new Object[]{this, activity});
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-374846879")) {
                        iSurgeon.surgeon$dispatch("-374846879", new Object[]{this, activity, bundle});
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1998161519")) {
                        iSurgeon.surgeon$dispatch("-1998161519", new Object[]{this, activity});
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "2087974341")) {
                        iSurgeon.surgeon$dispatch("2087974341", new Object[]{this, activity});
                    }
                }
            }

            public C0678a(BaseInitApplication baseInitApplication, a aVar) {
                this.f57636a = baseInitApplication;
                this.f57637b = aVar;
            }

            @Override // kb0.a.AbstractC0677a
            public final void b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-95429246")) {
                    iSurgeon.surgeon$dispatch("-95429246", new Object[]{this});
                } else {
                    this.f57636a.registerActivityLifecycleCallbacks(this.f57638c);
                }
            }
        }

        public static AbstractC0677a a(BaseInitApplication baseInitApplication, a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1860225456") ? (AbstractC0677a) iSurgeon.surgeon$dispatch("-1860225456", new Object[]{baseInitApplication, aVar}) : new C0678a(baseInitApplication, aVar);
        }

        public abstract void b();
    }

    public interface b {
        void a();

        void b();
    }

    public a() {
        ArrayList<WeakReference<Activity>> arrayList = new ArrayList<>();
        this.f57632a = arrayList;
        this.f57633b = Collections.unmodifiableList(arrayList);
        this.f57634c = new CopyOnWriteArrayList();
    }

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1986800547") ? (a) iSurgeon.surgeon$dispatch("1986800547", new Object[0]) : f57631e;
    }

    public final void a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429653449")) {
            iSurgeon.surgeon$dispatch("429653449", new Object[]{this, activity});
            return;
        }
        d0.b(activity);
        d0.a(Looper.myLooper() == Looper.getMainLooper());
        this.f57632a.add(new WeakReference<>(activity));
        Iterator it = this.f57634c.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
    }

    public final void b(BaseInitApplication baseInitApplication) {
        AbstractC0677a abstractC0677aA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57358009")) {
            ((Boolean) iSurgeon.surgeon$dispatch("57358009", new Object[]{this, baseInitApplication})).getClass();
        } else {
            if (this.f57635d != null || (abstractC0677aA = AbstractC0677a.a(baseInitApplication, this)) == null) {
                return;
            }
            abstractC0677aA.b();
            this.f57635d = abstractC0677aA;
        }
    }

    public final List<WeakReference<Activity>> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "598108599") ? (List) iSurgeon.surgeon$dispatch("598108599", new Object[]{this}) : this.f57633b;
    }

    public final void e(Activity activity) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "969057248")) {
            iSurgeon.surgeon$dispatch("969057248", new Object[]{this, activity});
            return;
        }
        d0.b(activity);
        d0.a(Looper.myLooper() == Looper.getMainLooper());
        ArrayList<WeakReference<Activity>> arrayList = this.f57632a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1235097636")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1235097636", new Object[]{arrayList, activity})).booleanValue();
        } else {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (arrayList.get(i12).get() == activity) {
                    arrayList.remove(i12);
                    zBooleanValue = true;
                    break;
                }
            }
        }
        if (zBooleanValue) {
            Iterator it = this.f57634c.iterator();
            while (it.hasNext()) {
                ((b) it.next()).b();
            }
        }
    }

    public final Activity f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057054503")) {
            return (Activity) iSurgeon.surgeon$dispatch("-2057054503", new Object[]{this});
        }
        List<WeakReference<Activity>> list = this.f57633b;
        if (list.isEmpty()) {
            return null;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            Activity activity = list.get(size).get();
            if (activity != null) {
                return activity;
            }
        }
        return null;
    }
}
