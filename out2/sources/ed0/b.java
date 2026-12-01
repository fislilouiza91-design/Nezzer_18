package ed0;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.taobao.monitor.impl.processor.custom.Page;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final ConcurrentHashMap<Integer, a> b = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<Integer, C0108b> c = new ConcurrentHashMap<>();

    public interface a {
        void s2(long j, long j2, long j3, long j4);
    }

    /* JADX INFO: renamed from: ed0.b$b, reason: collision with other inner class name */
    public static final class C0108b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a;
        public long b;
        public long c;
        public long d;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-966373977") ? ((Long) iSurgeon.surgeon$dispatch("-966373977", new Object[]{this})).longValue() : this.a;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "75191251") ? ((Long) iSurgeon.surgeon$dispatch("75191251", new Object[]{this})).longValue() : this.d;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2055672585") ? ((Long) iSurgeon.surgeon$dispatch("2055672585", new Object[]{this})).longValue() : this.b;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-476445501") ? ((Long) iSurgeon.surgeon$dispatch("-476445501", new Object[]{this})).longValue() : this.c;
        }

        public final void e(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-832944259")) {
                iSurgeon.surgeon$dispatch("-832944259", new Object[]{this, Long.valueOf(j)});
            } else {
                this.a = j;
            }
        }

        public final void f(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-650879431")) {
                iSurgeon.surgeon$dispatch("-650879431", new Object[]{this, Long.valueOf(j)});
            } else {
                this.d = j;
            }
        }

        public final void g(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "614499779")) {
                iSurgeon.surgeon$dispatch("614499779", new Object[]{this, Long.valueOf(j)});
            } else {
                this.b = j;
            }
        }

        public final void h(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-964844215")) {
                iSurgeon.surgeon$dispatch("-964844215", new Object[]{this, Long.valueOf(j)});
            } else {
                this.c = j;
            }
        }
    }

    public final Integer a(Page page) {
        Fragment fragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "399288993")) {
            return (Integer) iSurgeon.surgeon$dispatch("399288993", new Object[]{this, page});
        }
        if (page == null) {
            return null;
        }
        if (page.isActivityPage()) {
            Activity activity = page.getActivity();
            if (activity == null) {
                return null;
            }
            return Integer.valueOf(activity.hashCode());
        }
        if (!page.isFragmentPage() || (fragment = page.getFragment()) == null) {
            return null;
        }
        return Integer.valueOf(fragment.hashCode());
    }

    public final void b(@Nullable Page page, long j) {
        Integer numA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247340161")) {
            iSurgeon.surgeon$dispatch("1247340161", new Object[]{this, page, Long.valueOf(j)});
        } else {
            if (page == null || (numA = a(page)) == null) {
                return;
            }
            C0108b c0108b = new C0108b();
            c0108b.e(j);
            c.put(numA, c0108b);
        }
    }

    public final void c(@Nullable Page page, long j) {
        Integer numA;
        ConcurrentHashMap<Integer, C0108b> concurrentHashMap;
        C0108b c0108b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220593081")) {
            iSurgeon.surgeon$dispatch("-220593081", new Object[]{this, page, Long.valueOf(j)});
            return;
        }
        if (page == null || (numA = a(page)) == null || (c0108b = (concurrentHashMap = c).get(numA)) == null) {
            return;
        }
        c0108b.f(j);
        ConcurrentHashMap<Integer, a> concurrentHashMap2 = b;
        a aVar = concurrentHashMap2.get(numA);
        if (aVar != null) {
            aVar.s2(c0108b.a(), c0108b.c(), c0108b.d(), c0108b.b());
        }
        concurrentHashMap.remove(numA);
        concurrentHashMap2.remove(numA);
    }

    public final void d(@Nullable Page page, long j) {
        Integer numA;
        C0108b c0108b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399605885")) {
            iSurgeon.surgeon$dispatch("1399605885", new Object[]{this, page, Long.valueOf(j)});
        } else {
            if (page == null || (numA = a(page)) == null || (c0108b = c.get(numA)) == null) {
                return;
            }
            c0108b.g(j);
        }
    }

    public final void e(@Nullable Page page, long j) {
        Integer numA;
        C0108b c0108b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35844937")) {
            iSurgeon.surgeon$dispatch("-35844937", new Object[]{this, page, Long.valueOf(j)});
        } else {
            if (page == null || (numA = a(page)) == null || (c0108b = c.get(numA)) == null) {
                return;
            }
            c0108b.h(j);
        }
    }

    public final void f(@NotNull Activity activity, @NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427809805")) {
            iSurgeon.surgeon$dispatch("427809805", new Object[]{this, activity, aVar});
            return;
        }
        i.f(aVar, "listener");
        int iHashCode = activity.hashCode();
        ConcurrentHashMap<Integer, a> concurrentHashMap = b;
        if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            return;
        }
        concurrentHashMap.put(Integer.valueOf(iHashCode), aVar);
    }

    public final void g(@NotNull AEBasicFragment aEBasicFragment, @NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359460172")) {
            iSurgeon.surgeon$dispatch("-359460172", new Object[]{this, aEBasicFragment, aVar});
            return;
        }
        int iHashCode = aEBasicFragment.hashCode();
        ConcurrentHashMap<Integer, a> concurrentHashMap = b;
        if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            return;
        }
        concurrentHashMap.put(Integer.valueOf(iHashCode), aVar);
    }

    public final void h(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1985959270")) {
            iSurgeon.surgeon$dispatch("-1985959270", new Object[]{this, activity});
            return;
        }
        int iHashCode = activity.hashCode();
        ConcurrentHashMap<Integer, a> concurrentHashMap = b;
        if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            concurrentHashMap.remove(Integer.valueOf(iHashCode));
        }
        ConcurrentHashMap<Integer, C0108b> concurrentHashMap2 = c;
        if (concurrentHashMap2.containsKey(Integer.valueOf(iHashCode))) {
            concurrentHashMap2.remove(Integer.valueOf(iHashCode));
        }
    }

    public final void i(@NotNull AEBasicFragment aEBasicFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683741311")) {
            iSurgeon.surgeon$dispatch("-683741311", new Object[]{this, aEBasicFragment});
            return;
        }
        int iHashCode = aEBasicFragment.hashCode();
        ConcurrentHashMap<Integer, a> concurrentHashMap = b;
        if (concurrentHashMap.containsKey(Integer.valueOf(iHashCode))) {
            concurrentHashMap.remove(Integer.valueOf(iHashCode));
        }
        ConcurrentHashMap<Integer, C0108b> concurrentHashMap2 = c;
        if (concurrentHashMap2.containsKey(Integer.valueOf(iHashCode))) {
            concurrentHashMap2.remove(Integer.valueOf(iHashCode));
        }
    }
}
