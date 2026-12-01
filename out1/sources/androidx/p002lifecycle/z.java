package androidx.p002lifecycle;

import ah1.c;
import android.annotation.SuppressLint;
import g1.b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z extends Lifecycle {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public g1.a<w, a> f2973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public Lifecycle.State f2974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final WeakReference<x> f2975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList<Lifecycle.State> f2979i;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public Lifecycle.State f2980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public v f2981b;

        public final void a(@Nullable x xVar, @NotNull Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            Lifecycle.State state = this.f2980a;
            i.f(state, "state1");
            if (targetState != null && targetState.compareTo(state) < 0) {
                state = targetState;
            }
            this.f2980a = state;
            this.f2981b.r(xVar, event);
            this.f2980a = targetState;
        }
    }

    public z(@NotNull x xVar) {
        i.f(xVar, "provider");
        this.f2972b = true;
        this.f2973c = new g1.a<>();
        this.f2974d = Lifecycle.State.INITIALIZED;
        this.f2979i = new ArrayList<>();
        this.f2975e = new WeakReference<>(xVar);
    }

    @Override // androidx.p002lifecycle.Lifecycle
    public final void a(@NotNull w wVar) {
        v reflectiveGenericLifecycleObserver;
        x xVar;
        ArrayList<Lifecycle.State> arrayList = this.f2979i;
        i.f(wVar, "observer");
        e("addObserver");
        Lifecycle.State state = this.f2974d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        i.f(state2, "initialState");
        a aVar = new a();
        HashMap map = b0.f2887a;
        boolean z10 = wVar instanceof v;
        boolean z11 = wVar instanceof i;
        if (z10 && z11) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((i) wVar, (v) wVar);
        } else if (z11) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((i) wVar, null);
        } else if (z10) {
            reflectiveGenericLifecycleObserver = (v) wVar;
        } else {
            Class<?> cls = wVar.getClass();
            if (b0.b(cls) == 2) {
                Object obj = b0.f2888b.get(cls);
                i.c(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    reflectiveGenericLifecycleObserver = new SingleGeneratedAdapterObserver(b0.a((Constructor) list.get(0), wVar));
                } else {
                    int size = list.size();
                    n[] nVarArr = new n[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        nVarArr[i10] = b0.a((Constructor) list.get(i10), wVar);
                    }
                    reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(nVarArr);
                }
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(wVar);
            }
        }
        aVar.f2981b = reflectiveGenericLifecycleObserver;
        aVar.f2980a = state2;
        if (this.f2973c.c(wVar, aVar) == null && (xVar = this.f2975e.get()) != null) {
            boolean z12 = this.f2976f != 0 || this.f2977g;
            Lifecycle.State stateD = d(wVar);
            this.f2976f++;
            while (aVar.f2980a.compareTo(stateD) < 0 && this.f2973c.f13419e.containsKey(wVar)) {
                arrayList.add(aVar.f2980a);
                Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                Lifecycle.State state3 = aVar.f2980a;
                companion.getClass();
                Lifecycle.Event eventB = Lifecycle.Event.Companion.b(state3);
                if (eventB == null) {
                    throw new IllegalStateException("no event up from " + aVar.f2980a);
                }
                aVar.a(xVar, eventB);
                arrayList.remove(arrayList.size() - 1);
                stateD = d(wVar);
            }
            if (!z12) {
                i();
            }
            this.f2976f--;
        }
    }

    @Override // androidx.p002lifecycle.Lifecycle
    @NotNull
    public final Lifecycle.State b() {
        return this.f2974d;
    }

    @Override // androidx.p002lifecycle.Lifecycle
    public final void c(@NotNull w wVar) {
        i.f(wVar, "observer");
        e("removeObserver");
        this.f2973c.d(wVar);
    }

    public final Lifecycle.State d(w wVar) {
        a aVar;
        HashMap<w, b.c<w, a>> map = this.f2973c.f13419e;
        b.c<w, a> cVar = map.containsKey(wVar) ? map.get(wVar).f13427d : null;
        Lifecycle.State state = (cVar == null || (aVar = cVar.f13425b) == null) ? null : aVar.f2980a;
        ArrayList<Lifecycle.State> arrayList = this.f2979i;
        Lifecycle.State state2 = arrayList.isEmpty() ? null : (Lifecycle.State) c.a(1, arrayList);
        Lifecycle.State state3 = this.f2974d;
        i.f(state3, "state1");
        if (state == null || state.compareTo(state3) >= 0) {
            state = state3;
        }
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    @SuppressLint({"RestrictedApi"})
    public final void e(String str) {
        if (this.f2972b && !f1.c.a().f13253a.b()) {
            throw new IllegalStateException(android.taobao.windvane.extra.uc.i.b("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void f(@NotNull Lifecycle.Event event) {
        i.f(event, "event");
        e("handleLifecycleEvent");
        g(event.getTargetState());
    }

    public final void g(Lifecycle.State state) {
        Lifecycle.State state2 = this.f2974d;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f2974d + " in component " + this.f2975e.get()).toString());
        }
        this.f2974d = state;
        if (this.f2977g || this.f2976f != 0) {
            this.f2978h = true;
            return;
        }
        this.f2977g = true;
        i();
        this.f2977g = false;
        if (this.f2974d == Lifecycle.State.DESTROYED) {
            this.f2973c = new g1.a<>();
        }
    }

    public final void h(@NotNull Lifecycle.State state) {
        i.f(state, "state");
        e("setCurrentState");
        g(state);
    }

    public final void i() {
        x xVar = this.f2975e.get();
        if (xVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            g1.a<w, a> aVar = this.f2973c;
            if (aVar.f13423d != 0) {
                b.c<w, a> cVar = aVar.f13420a;
                i.c(cVar);
                Lifecycle.State state = cVar.f13425b.f2980a;
                b.c<w, a> cVar2 = this.f2973c.f13421b;
                i.c(cVar2);
                Lifecycle.State state2 = cVar2.f13425b.f2980a;
                if (state == state2 && this.f2974d == state2) {
                    break;
                }
                this.f2978h = false;
                Lifecycle.State state3 = this.f2974d;
                b.c<w, a> cVar3 = this.f2973c.f13420a;
                i.c(cVar3);
                if (state3.compareTo(cVar3.f13425b.f2980a) < 0) {
                    g1.a<w, a> aVar2 = this.f2973c;
                    b.C0120b c0120b = new b.C0120b(aVar2.f13421b, aVar2.f13420a);
                    aVar2.f13422c.put(c0120b, Boolean.FALSE);
                    while (c0120b.hasNext() && !this.f2978h) {
                        Map.Entry entry = (Map.Entry) c0120b.next();
                        i.e(entry, "next()");
                        w wVar = (w) entry.getKey();
                        a aVar3 = (a) entry.getValue();
                        while (aVar3.f2980a.compareTo(this.f2974d) > 0 && !this.f2978h && this.f2973c.f13419e.containsKey(wVar)) {
                            Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                            Lifecycle.State state4 = aVar3.f2980a;
                            companion.getClass();
                            Lifecycle.Event eventA = Lifecycle.Event.Companion.a(state4);
                            if (eventA == null) {
                                throw new IllegalStateException("no event down from " + aVar3.f2980a);
                            }
                            this.f2979i.add(eventA.getTargetState());
                            aVar3.a(xVar, eventA);
                            ArrayList<Lifecycle.State> arrayList = this.f2979i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                b.c<w, a> cVar4 = this.f2973c.f13421b;
                if (!this.f2978h && cVar4 != null && this.f2974d.compareTo(cVar4.f13425b.f2980a) > 0) {
                    b<w, a>.d dVarB = this.f2973c.b();
                    while (dVarB.hasNext() && !this.f2978h) {
                        Map.Entry entry2 = (Map.Entry) dVarB.next();
                        w wVar2 = (w) entry2.getKey();
                        a aVar4 = (a) entry2.getValue();
                        while (aVar4.f2980a.compareTo(this.f2974d) < 0 && !this.f2978h && this.f2973c.f13419e.containsKey(wVar2)) {
                            this.f2979i.add(aVar4.f2980a);
                            Lifecycle.Event.Companion companion2 = Lifecycle.Event.INSTANCE;
                            Lifecycle.State state5 = aVar4.f2980a;
                            companion2.getClass();
                            Lifecycle.Event eventB = Lifecycle.Event.Companion.b(state5);
                            if (eventB == null) {
                                throw new IllegalStateException("no event up from " + aVar4.f2980a);
                            }
                            aVar4.a(xVar, eventB);
                            ArrayList<Lifecycle.State> arrayList2 = this.f2979i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f2978h = false;
    }
}
