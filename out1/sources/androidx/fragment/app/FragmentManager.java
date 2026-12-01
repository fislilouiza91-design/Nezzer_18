package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Consumer;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p001activity.OnBackPressedDispatcher;
import androidx.p001activity.result.ActivityResult;
import androidx.p001activity.result.IntentSenderRequest;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.f1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class FragmentManager {
    public static boolean P = false;
    public androidx.p001activity.result.f B;
    public androidx.p001activity.result.f C;
    public androidx.p001activity.result.f D;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public ArrayList<androidx.fragment.app.b> K;
    public ArrayList<Boolean> L;
    public ArrayList<Fragment> M;
    public j0 N;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2473b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.b> f2475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<Fragment> f2476e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OnBackPressedDispatcher f2478g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<k> f2484m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public y<?> f2493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public v f2494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Fragment f2495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public Fragment f2496y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<l> f2472a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f2474c = new o0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f2477f = new z(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f2479h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f2480i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map<String, BackStackState> f2481j = h0.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map<String, Bundle> f2482k = h0.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map<String, Object> f2483l = h0.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a0 f2485n = new a0(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList<k0> f2486o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b0 f2487p = new Consumer() { // from class: androidx.fragment.app.b0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            Configuration configuration = (Configuration) obj;
            FragmentManager fragmentManager = this.f2571a;
            if (fragmentManager.K()) {
                fragmentManager.h(false, configuration);
            }
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c0 f2488q = new Consumer() { // from class: androidx.fragment.app.c0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            Integer num = (Integer) obj;
            FragmentManager fragmentManager = this.f2575a;
            if (fragmentManager.K() && num.intValue() == 80) {
                fragmentManager.l(false);
            }
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d0 f2489r = new Consumer() { // from class: androidx.fragment.app.d0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            androidx.core.app.r rVar = (androidx.core.app.r) obj;
            FragmentManager fragmentManager = this.f2578a;
            if (fragmentManager.K()) {
                fragmentManager.m(rVar.f1727a, false);
            }
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final e0 f2490s = new Consumer() { // from class: androidx.fragment.app.e0
        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            androidx.core.app.e0 e0Var = (androidx.core.app.e0) obj;
            FragmentManager fragmentManager = this.f2583a;
            if (fragmentManager.K()) {
                fragmentManager.r(e0Var.f1708a, false);
            }
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c f2491t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2492u = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final d f2497z = new d();
    public final e A = new e();
    public ArrayDeque<LaunchedFragmentInfo> E = new ArrayDeque<>();
    public final f O = new f();

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentManager$6, reason: invalid class name */
    class AnonymousClass6 implements androidx.p002lifecycle.v {
        @Override // androidx.p002lifecycle.v
        public final void r(@NonNull androidx.p002lifecycle.x xVar, @NonNull Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START || event == Lifecycle.Event.ON_DESTROY) {
                throw null;
            }
        }
    }

    public static abstract class FragmentLifecycleCallbacks {
        @Deprecated
        public void onFragmentActivityCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentDetached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPaused(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentPreAttached(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void onFragmentPreCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void onFragmentResumed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentSaveInstanceState(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void onFragmentStarted(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentStopped(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        public void onFragmentViewDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2499b;

        public class a implements Parcelable.Creator<LaunchedFragmentInfo> {
            @Override // android.os.Parcelable.Creator
            public final LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                LaunchedFragmentInfo launchedFragmentInfo = new LaunchedFragmentInfo();
                launchedFragmentInfo.f2498a = parcel.readString();
                launchedFragmentInfo.f2499b = parcel.readInt();
                return launchedFragmentInfo;
            }

            @Override // android.os.Parcelable.Creator
            public final LaunchedFragmentInfo[] newArray(int i10) {
                return new LaunchedFragmentInfo[i10];
            }
        }

        public LaunchedFragmentInfo(@NonNull String str, int i10) {
            this.f2498a = str;
            this.f2499b = i10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f2498a);
            parcel.writeInt(this.f2499b);
        }
    }

    public class a implements androidx.p001activity.result.a<Map<String, Boolean>> {
        public a() {
        }

        @Override // androidx.p001activity.result.a
        @SuppressLint({"SyntheticAccessor"})
        public final void c(Map<String, Boolean> map) {
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            FragmentManager fragmentManager = FragmentManager.this;
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = fragmentManager.E.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                return;
            }
            Fragment fragmentC = fragmentManager.f2474c.c(launchedFragmentInfoPollFirst.f2498a);
            if (fragmentC == null) {
                return;
            }
            fragmentC.onRequestPermissionsResult(launchedFragmentInfoPollFirst.f2499b, strArr, iArr);
        }
    }

    public class b extends androidx.p001activity.n {
        public b() {
            super(false);
        }

        @Override // androidx.p001activity.n
        public final void a() {
            FragmentManager fragmentManager = FragmentManager.this;
            fragmentManager.x(true);
            if (fragmentManager.f2479h.f670a) {
                fragmentManager.Q();
            } else {
                fragmentManager.f2478g.d();
            }
        }
    }

    public class c implements androidx.core.view.y {
        public c() {
        }

        @Override // androidx.core.view.y
        public final void C0(@NonNull Menu menu) {
            FragmentManager.this.p(menu);
        }

        @Override // androidx.core.view.y
        public final void O0(@NonNull Menu menu) {
            FragmentManager.this.s(menu);
        }

        @Override // androidx.core.view.y
        public final void m2(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            FragmentManager.this.j(menu, menuInflater);
        }

        @Override // androidx.core.view.y
        public final boolean v1(@NonNull MenuItem menuItem) {
            return FragmentManager.this.o(menuItem);
        }
    }

    public class d extends x {
        public d() {
        }

        @Override // androidx.fragment.app.x
        @NonNull
        public final Fragment a(@NonNull String str) {
            return Fragment.instantiate(FragmentManager.this.f2493v.f2721b, str, null);
        }
    }

    public class e implements b1 {
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            FragmentManager.this.x(true);
        }
    }

    public class g implements k0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Fragment f2505a;

        public g(Fragment fragment) {
            this.f2505a = fragment;
        }

        @Override // androidx.fragment.app.k0
        public final void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            this.f2505a.onAttachFragment(fragment);
        }
    }

    public class h implements androidx.p001activity.result.a<ActivityResult> {
        public h() {
        }

        @Override // androidx.p001activity.result.a
        public final void c(ActivityResult activityResult) {
            ActivityResult activityResult2 = activityResult;
            FragmentManager fragmentManager = FragmentManager.this;
            LaunchedFragmentInfo launchedFragmentInfoPollLast = fragmentManager.E.pollLast();
            if (launchedFragmentInfoPollLast == null) {
                return;
            }
            Fragment fragmentC = fragmentManager.f2474c.c(launchedFragmentInfoPollLast.f2498a);
            if (fragmentC == null) {
                return;
            }
            fragmentC.onActivityResult(launchedFragmentInfoPollLast.f2499b, activityResult2.getResultCode(), activityResult2.getData());
        }
    }

    public class i implements androidx.p001activity.result.a<ActivityResult> {
        public i() {
        }

        @Override // androidx.p001activity.result.a
        public final void c(ActivityResult activityResult) {
            ActivityResult activityResult2 = activityResult;
            FragmentManager fragmentManager = FragmentManager.this;
            LaunchedFragmentInfo launchedFragmentInfoPollFirst = fragmentManager.E.pollFirst();
            if (launchedFragmentInfoPollFirst == null) {
                return;
            }
            Fragment fragmentC = fragmentManager.f2474c.c(launchedFragmentInfoPollFirst.f2498a);
            if (fragmentC == null) {
                return;
            }
            fragmentC.onActivityResult(launchedFragmentInfoPollFirst.f2499b, activityResult2.getResultCode(), activityResult2.getData());
        }
    }

    public static class j extends e1.a<IntentSenderRequest, ActivityResult> {
        @Override // e1.a
        @NonNull
        public final Intent a(@NonNull Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            IntentSenderRequest intentSenderRequest2 = intentSenderRequest;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequest2.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    IntentSender intentSender = intentSenderRequest2.getIntentSender();
                    kotlin.jvm.internal.i.f(intentSender, "intentSender");
                    intentSenderRequest2 = new IntentSenderRequest(intentSender, null, intentSenderRequest2.getFlagsMask(), intentSenderRequest2.getFlagsValues());
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest2);
            if (FragmentManager.I(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // e1.a
        @NonNull
        public final ActivityResult c(int i10, @Nullable Intent intent) {
            return new ActivityResult(i10, intent);
        }
    }

    public interface k {
        @MainThread
        void a();
    }

    public interface l {
        boolean a(@NonNull ArrayList<androidx.fragment.app.b> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    public class m implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2509b;

        public m(int i10, int i11) {
            this.f2508a = i10;
            this.f2509b = i11;
        }

        @Override // androidx.fragment.app.FragmentManager.l
        public final boolean a(@NonNull ArrayList<androidx.fragment.app.b> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            FragmentManager fragmentManager = FragmentManager.this;
            Fragment fragment = fragmentManager.f2496y;
            int i10 = this.f2508a;
            if (fragment == null || i10 >= 0 || !fragment.getChildFragmentManager().R(-1, 0)) {
                return fragmentManager.S(i10, this.f2509b, arrayList, arrayList2);
            }
            return false;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean I(int i10) {
        return P || Log.isLoggable("FragmentManager", i10);
    }

    public static boolean J(@NonNull Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        boolean zJ = false;
        for (Fragment fragment2 : fragment.mChildFragmentManager.f2474c.e()) {
            if (fragment2 != null) {
                zJ = J(fragment2);
            }
            if (zJ) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.f2496y) && L(fragmentManager.f2495x);
    }

    @Nullable
    public final Fragment A(@IdRes int i10) {
        o0 o0Var = this.f2474c;
        ArrayList<Fragment> arrayList = o0Var.f2650a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = arrayList.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (m0 m0Var : o0Var.f2651b.values()) {
            if (m0Var != null) {
                Fragment fragment2 = m0Var.f2631c;
                if (fragment2.mFragmentId == i10) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    @Nullable
    public final Fragment B(@Nullable String str) {
        o0 o0Var = this.f2474c;
        if (str != null) {
            ArrayList<Fragment> arrayList = o0Var.f2650a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = arrayList.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            o0Var.getClass();
            return null;
        }
        for (m0 m0Var : o0Var.f2651b.values()) {
            if (m0Var != null) {
                Fragment fragment2 = m0Var.f2631c;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void C() {
        for (SpecialEffectsController specialEffectsController : e()) {
            if (specialEffectsController.f2551e) {
                specialEffectsController.f2551e = false;
                specialEffectsController.c();
            }
        }
    }

    public final int D() {
        ArrayList<androidx.fragment.app.b> arrayList = this.f2475d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Nullable
    public final Fragment E(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentB = this.f2474c.b(string);
        if (fragmentB != null) {
            return fragmentB;
        }
        f0(new IllegalStateException(com.facebook.m.c("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup F(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.f2494w.c()) {
            return null;
        }
        View viewB = this.f2494w.b(fragment.mContainerId);
        if (viewB instanceof ViewGroup) {
            return (ViewGroup) viewB;
        }
        return null;
    }

    @NonNull
    public final x G() {
        Fragment fragment = this.f2495x;
        return fragment != null ? fragment.mFragmentManager.G() : this.f2497z;
    }

    @NonNull
    public final b1 H() {
        Fragment fragment = this.f2495x;
        return fragment != null ? fragment.mFragmentManager.H() : this.A;
    }

    public final boolean K() {
        Fragment fragment = this.f2495x;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f2495x.getParentFragmentManager().K();
    }

    public final boolean M() {
        return this.G || this.H;
    }

    public final void N(int i10, boolean z10) {
        HashMap<String, m0> map;
        y<?> yVar;
        if (this.f2493v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f2492u) {
            this.f2492u = i10;
            o0 o0Var = this.f2474c;
            Iterator<Fragment> it = o0Var.f2650a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = o0Var.f2651b;
                if (!zHasNext) {
                    break;
                }
                m0 m0Var = map.get(it.next().mWho);
                if (m0Var != null) {
                    m0Var.i();
                }
            }
            for (m0 m0Var2 : map.values()) {
                if (m0Var2 != null) {
                    m0Var2.i();
                    Fragment fragment = m0Var2.f2631c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !o0Var.f2652c.containsKey(fragment.mWho)) {
                            o0Var.i(m0Var2.l(), fragment.mWho);
                        }
                        o0Var.h(m0Var2);
                    }
                }
            }
            for (m0 m0Var3 : o0Var.d()) {
                Fragment fragment2 = m0Var3.f2631c;
                if (fragment2.mDeferStart) {
                    if (this.f2473b) {
                        this.J = true;
                    } else {
                        fragment2.mDeferStart = false;
                        m0Var3.i();
                    }
                }
            }
            if (this.F && (yVar = this.f2493v) != null && this.f2492u == 7) {
                yVar.h();
                this.F = false;
            }
        }
    }

    public final void O() {
        if (this.f2493v == null) {
            return;
        }
        this.G = false;
        this.H = false;
        this.N.f2611f = false;
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final void P() {
        v(new m(-1, 0), false);
    }

    @MainThread
    public final boolean Q() {
        return R(-1, 0);
    }

    public final boolean R(int i10, int i11) {
        x(false);
        w(true);
        Fragment fragment = this.f2496y;
        if (fragment != null && i10 < 0 && fragment.getChildFragmentManager().Q()) {
            return true;
        }
        boolean zS = S(i10, i11, this.K, this.L);
        if (zS) {
            this.f2473b = true;
            try {
                W(this.K, this.L);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        g0();
        boolean z10 = this.J;
        o0 o0Var = this.f2474c;
        if (z10) {
            this.J = false;
            for (m0 m0Var : o0Var.d()) {
                Fragment fragment2 = m0Var.f2631c;
                if (fragment2.mDeferStart) {
                    if (this.f2473b) {
                        this.J = true;
                    } else {
                        fragment2.mDeferStart = false;
                        m0Var.i();
                    }
                }
            }
        }
        o0Var.f2651b.values().removeAll(Collections.singleton(null));
        return zS;
    }

    public final boolean S(int i10, int i11, @NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        boolean z10 = (i11 & 1) != 0;
        ArrayList<androidx.fragment.app.b> arrayList3 = this.f2475d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i10 < 0) {
                size = z10 ? 0 : this.f2475d.size() - 1;
            } else {
                int size2 = this.f2475d.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.b bVar = this.f2475d.get(size2);
                    if (i10 >= 0 && i10 == bVar.f2570s) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z10) {
                    size = size2;
                    while (size > 0) {
                        androidx.fragment.app.b bVar2 = this.f2475d.get(size - 1);
                        if (i10 < 0 || i10 != bVar2.f2570s) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.f2475d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f2475d.size() - 1; size3 >= size; size3--) {
            arrayList.add(this.f2475d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void T(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            f0(new IllegalStateException(p.b(fragment, "Fragment ", " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void U(@NonNull FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z10) {
        this.f2485n.f2563a.add(new a0.a(fragmentLifecycleCallbacks, z10));
    }

    public final void V(@NonNull Fragment fragment) {
        if (I(2)) {
            Objects.toString(fragment);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        o0 o0Var = this.f2474c;
        synchronized (o0Var.f2650a) {
            o0Var.f2650a.remove(fragment);
        }
        fragment.mAdded = false;
        if (J(fragment)) {
            this.F = true;
        }
        fragment.mRemoving = true;
        e0(fragment);
    }

    public final void W(@NonNull ArrayList<androidx.fragment.app.b> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f2669p) {
                if (i11 != i10) {
                    z(i11, i10, arrayList, arrayList2);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f2669p) {
                        i11++;
                    }
                }
                z(i10, i11, arrayList, arrayList2);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            z(i11, size, arrayList, arrayList2);
        }
    }

    public final void X(@Nullable Bundle bundle) {
        a0 a0Var;
        m0 m0Var;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f2493v.f2721b.getClassLoader());
                this.f2482k.put(str.substring(7), bundle3);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f2493v.f2721b.getClassLoader());
                map.put(str2.substring(9), bundle2);
            }
        }
        o0 o0Var = this.f2474c;
        HashMap<String, Bundle> map2 = o0Var.f2652c;
        map2.clear();
        map2.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        HashMap<String, m0> map3 = o0Var.f2651b;
        map3.clear();
        Iterator<String> it = fragmentManagerState.f2511a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            a0Var = this.f2485n;
            if (!zHasNext) {
                break;
            }
            Bundle bundleI = o0Var.i(null, it.next());
            if (bundleI != null) {
                Fragment fragment = this.N.f2606a.get(((FragmentState) bundleI.getParcelable("state")).f2520b);
                if (fragment != null) {
                    if (I(2)) {
                        fragment.toString();
                    }
                    m0Var = new m0(a0Var, o0Var, fragment, bundleI);
                } else {
                    m0Var = new m0(this.f2485n, this.f2474c, this.f2493v.f2721b.getClassLoader(), G(), bundleI);
                }
                Fragment fragment2 = m0Var.f2631c;
                fragment2.mSavedFragmentState = bundleI;
                fragment2.mFragmentManager = this;
                if (I(2)) {
                    fragment2.toString();
                }
                m0Var.j(this.f2493v.f2721b.getClassLoader());
                o0Var.g(m0Var);
                m0Var.f2633e = this.f2492u;
            }
        }
        j0 j0Var = this.N;
        j0Var.getClass();
        for (Fragment fragment3 : new ArrayList(j0Var.f2606a.values())) {
            if (map3.get(fragment3.mWho) == null) {
                if (I(2)) {
                    fragment3.toString();
                    Objects.toString(fragmentManagerState.f2511a);
                }
                this.N.P0(fragment3);
                fragment3.mFragmentManager = this;
                m0 m0Var2 = new m0(a0Var, o0Var, fragment3);
                m0Var2.f2633e = 1;
                m0Var2.i();
                fragment3.mRemoving = true;
                m0Var2.i();
            }
        }
        ArrayList<String> arrayList = fragmentManagerState.f2512b;
        o0Var.f2650a.clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                Fragment fragmentB = o0Var.b(str3);
                if (fragmentB == null) {
                    throw new IllegalStateException(android.taobao.windvane.extra.uc.i.b("No instantiated fragment for (", str3, ")"));
                }
                if (I(2)) {
                    fragmentB.toString();
                }
                o0Var.a(fragmentB);
            }
        }
        if (fragmentManagerState.f2513c != null) {
            this.f2475d = new ArrayList<>(fragmentManagerState.f2513c.length);
            int i10 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f2513c;
                if (i10 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i10];
                backStackRecordState.getClass();
                androidx.fragment.app.b bVar = new androidx.fragment.app.b(this);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int[] iArr = backStackRecordState.f2415a;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    p0.a aVar = new p0.a();
                    int i13 = i11 + 1;
                    aVar.f2670a = iArr[i11];
                    if (I(2)) {
                        Objects.toString(bVar);
                        int i14 = iArr[i13];
                    }
                    aVar.f2677h = Lifecycle.State.values()[backStackRecordState.f2417c[i12]];
                    aVar.f2678i = Lifecycle.State.values()[backStackRecordState.f2418d[i12]];
                    int i15 = i11 + 2;
                    aVar.f2672c = iArr[i13] != 0;
                    int i16 = iArr[i15];
                    aVar.f2673d = i16;
                    int i17 = iArr[i11 + 3];
                    aVar.f2674e = i17;
                    int i18 = i11 + 5;
                    int i19 = iArr[i11 + 4];
                    aVar.f2675f = i19;
                    i11 += 6;
                    int i20 = iArr[i18];
                    aVar.f2676g = i20;
                    bVar.f2655b = i16;
                    bVar.f2656c = i17;
                    bVar.f2657d = i19;
                    bVar.f2658e = i20;
                    bVar.c(aVar);
                    i12++;
                }
                bVar.f2659f = backStackRecordState.f2419e;
                bVar.f2662i = backStackRecordState.f2420f;
                bVar.f2660g = true;
                bVar.f2663j = backStackRecordState.f2422h;
                bVar.f2664k = backStackRecordState.f2423i;
                bVar.f2665l = backStackRecordState.f2424j;
                bVar.f2666m = backStackRecordState.f2425k;
                bVar.f2667n = backStackRecordState.f2426l;
                bVar.f2668o = backStackRecordState.f2427m;
                bVar.f2669p = backStackRecordState.f2428n;
                bVar.f2570s = backStackRecordState.f2421g;
                int i21 = 0;
                while (true) {
                    ArrayList<String> arrayList2 = backStackRecordState.f2416b;
                    if (i21 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = arrayList2.get(i21);
                    if (str4 != null) {
                        bVar.f2654a.get(i21).f2671b = o0Var.b(str4);
                    }
                    i21++;
                }
                bVar.n(1);
                if (I(2)) {
                    bVar.toString();
                    PrintWriter printWriter = new PrintWriter(new x0());
                    bVar.r("  ", printWriter, false);
                    printWriter.close();
                }
                this.f2475d.add(bVar);
                i10++;
            }
        } else {
            this.f2475d = null;
        }
        this.f2480i.set(fragmentManagerState.f2514d);
        String str5 = fragmentManagerState.f2515e;
        if (str5 != null) {
            Fragment fragmentB2 = o0Var.b(str5);
            this.f2496y = fragmentB2;
            q(fragmentB2);
        }
        ArrayList<String> arrayList3 = fragmentManagerState.f2516f;
        if (arrayList3 != null) {
            for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                this.f2481j.put(arrayList3.get(i22), fragmentManagerState.f2517g.get(i22));
            }
        }
        this.E = new ArrayDeque<>(fragmentManagerState.f2518h);
    }

    @NonNull
    public final Bundle Y() {
        BackStackRecordState[] backStackRecordStateArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle = new Bundle();
        C();
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).e();
        }
        x(true);
        this.G = true;
        this.N.f2611f = true;
        o0 o0Var = this.f2474c;
        o0Var.getClass();
        HashMap<String, m0> map = o0Var.f2651b;
        ArrayList<String> arrayList2 = new ArrayList<>(map.size());
        for (m0 m0Var : map.values()) {
            if (m0Var != null) {
                Fragment fragment = m0Var.f2631c;
                o0Var.i(m0Var.l(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (I(2)) {
                    fragment.toString();
                    Objects.toString(fragment.mSavedFragmentState);
                }
            }
        }
        HashMap<String, Bundle> map2 = this.f2474c.f2652c;
        if (!map2.isEmpty()) {
            o0 o0Var2 = this.f2474c;
            synchronized (o0Var2.f2650a) {
                try {
                    backStackRecordStateArr = null;
                    if (o0Var2.f2650a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList<>(o0Var2.f2650a.size());
                        for (Fragment fragment2 : o0Var2.f2650a) {
                            arrayList.add(fragment2.mWho);
                            if (I(2)) {
                                fragment2.toString();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ArrayList<androidx.fragment.app.b> arrayList3 = this.f2475d;
            if (arrayList3 != null && (size = arrayList3.size()) > 0) {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i10 = 0; i10 < size; i10++) {
                    backStackRecordStateArr[i10] = new BackStackRecordState(this.f2475d.get(i10));
                    if (I(2)) {
                        Objects.toString(this.f2475d.get(i10));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f2511a = arrayList2;
            fragmentManagerState.f2512b = arrayList;
            fragmentManagerState.f2513c = backStackRecordStateArr;
            fragmentManagerState.f2514d = this.f2480i.get();
            Fragment fragment3 = this.f2496y;
            if (fragment3 != null) {
                fragmentManagerState.f2515e = fragment3.mWho;
            }
            fragmentManagerState.f2516f.addAll(this.f2481j.keySet());
            fragmentManagerState.f2517g.addAll(this.f2481j.values());
            fragmentManagerState.f2518h = new ArrayList<>(this.E);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.f2482k.keySet()) {
                bundle.putBundle(android.taobao.windvane.embed.a.c("result_", str), this.f2482k.get(str));
            }
            for (String str2 : map2.keySet()) {
                bundle.putBundle(android.taobao.windvane.embed.a.c("fragment_", str2), map2.get(str2));
            }
        }
        return bundle;
    }

    @Nullable
    public final Fragment.SavedState Z(@NonNull Fragment fragment) {
        m0 m0Var = this.f2474c.f2651b.get(fragment.mWho);
        if (m0Var != null) {
            Fragment fragment2 = m0Var.f2631c;
            if (fragment2.equals(fragment)) {
                if (fragment2.mState > -1) {
                    return new Fragment.SavedState(m0Var.l());
                }
                return null;
            }
        }
        f0(new IllegalStateException(p.b(fragment, "Fragment ", " is not currently in the FragmentManager")));
        throw null;
    }

    public final m0 a(@NonNull Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.d(fragment, str);
        }
        if (I(2)) {
            fragment.toString();
        }
        m0 m0VarF = f(fragment);
        fragment.mFragmentManager = this;
        o0 o0Var = this.f2474c;
        o0Var.g(m0VarF);
        if (!fragment.mDetached) {
            o0Var.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (J(fragment)) {
                this.F = true;
            }
        }
        return m0VarF;
    }

    public final void a0() {
        synchronized (this.f2472a) {
            try {
                if (this.f2472a.size() == 1) {
                    this.f2493v.f2722c.removeCallbacks(this.O);
                    this.f2493v.f2722c.post(this.O);
                    g0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    public final void b(@NonNull y<?> yVar, @NonNull v vVar, @Nullable Fragment fragment) {
        androidx.p002lifecycle.x xVar;
        if (this.f2493v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f2493v = yVar;
        this.f2494w = vVar;
        this.f2495x = fragment;
        CopyOnWriteArrayList<k0> copyOnWriteArrayList = this.f2486o;
        if (fragment != null) {
            copyOnWriteArrayList.add(new g(fragment));
        } else if (yVar instanceof k0) {
            copyOnWriteArrayList.add((k0) yVar);
        }
        if (this.f2495x != null) {
            g0();
        }
        if (yVar instanceof androidx.p001activity.p) {
            androidx.p001activity.p pVar = (androidx.p001activity.p) yVar;
            OnBackPressedDispatcher onBackPressedDispatcher = pVar.getOnBackPressedDispatcher();
            this.f2478g = onBackPressedDispatcher;
            if (fragment != null) {
                xVar = pVar;
                xVar = fragment;
            }
            xVar = pVar;
            onBackPressedDispatcher.a(xVar, this.f2479h);
        }
        if (fragment != null) {
            j0 j0Var = fragment.mFragmentManager.N;
            HashMap<String, j0> map = j0Var.f2607b;
            j0 j0Var2 = map.get(fragment.mWho);
            if (j0Var2 == null) {
                j0Var2 = new j0(j0Var.f2609d);
                map.put(fragment.mWho, j0Var2);
            }
            this.N = j0Var2;
        } else if (yVar instanceof f1) {
            this.N = (j0) new androidx.p002lifecycle.z0(((f1) yVar).getViewModelStore(), j0.f2605g).a(j0.class);
        } else {
            this.N = new j0(false);
        }
        this.N.f2611f = M();
        this.f2474c.f2653d = this.N;
        Object obj = this.f2493v;
        if ((obj instanceof androidx.p003savedstate.d) && fragment == null) {
            androidx.p003savedstate.b savedStateRegistry = ((androidx.p003savedstate.d) obj).getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new androidx.p003savedstate.b.InterfaceC0029b() { // from class: androidx.fragment.app.f0
                @Override // androidx.p003savedstate.b.InterfaceC0029b
                public final Bundle saveState() {
                    return this.f2588a.Y();
                }
            });
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                X(bundleA);
            }
        }
        Object obj2 = this.f2493v;
        if (obj2 instanceof androidx.p001activity.result.h) {
            androidx.p001activity.result.g activityResultRegistry = ((androidx.p001activity.result.h) obj2).getActivityResultRegistry();
            String strC = android.taobao.windvane.embed.a.c("FragmentManager:", fragment != null ? aq0.a0.b(new StringBuilder(), fragment.mWho, ":") : CodeInputView.EMPTY_TEXT);
            this.B = activityResultRegistry.d(android.taobao.windvane.jsbridge.api.d.b(strC, "StartActivityForResult"), new e1.d(), new h());
            this.C = activityResultRegistry.d(android.taobao.windvane.jsbridge.api.d.b(strC, "StartIntentSenderForResult"), new j(), new i());
            this.D = activityResultRegistry.d(android.taobao.windvane.jsbridge.api.d.b(strC, "RequestPermissions"), new e1.b(), new a());
        }
        Object obj3 = this.f2493v;
        if (obj3 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj3).addOnConfigurationChangedListener(this.f2487p);
        }
        Object obj4 = this.f2493v;
        if (obj4 instanceof androidx.core.content.f) {
            ((androidx.core.content.f) obj4).addOnTrimMemoryListener(this.f2488q);
        }
        Object obj5 = this.f2493v;
        if (obj5 instanceof androidx.core.app.b0) {
            ((androidx.core.app.b0) obj5).addOnMultiWindowModeChangedListener(this.f2489r);
        }
        Object obj6 = this.f2493v;
        if (obj6 instanceof androidx.core.app.c0) {
            ((androidx.core.app.c0) obj6).addOnPictureInPictureModeChangedListener(this.f2490s);
        }
        Object obj7 = this.f2493v;
        if ((obj7 instanceof androidx.core.view.r) && fragment == null) {
            ((androidx.core.view.r) obj7).addMenuProvider(this.f2491t);
        }
    }

    public final void b0(@NonNull Fragment fragment, boolean z10) {
        ViewGroup viewGroupF = F(fragment);
        if (viewGroupF == null || !(viewGroupF instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupF).setDrawDisappearingViewsLast(!z10);
    }

    public final void c(@NonNull Fragment fragment) {
        if (I(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f2474c.a(fragment);
            if (I(2)) {
                fragment.toString();
            }
            if (J(fragment)) {
                this.F = true;
            }
        }
    }

    public final void c0(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (fragment.equals(this.f2474c.b(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void d() {
        this.f2473b = false;
        this.L.clear();
        this.K.clear();
    }

    public final void d0(@Nullable Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.f2474c.b(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.f2496y;
        this.f2496y = fragment;
        q(fragment2);
        q(this.f2496y);
    }

    public final HashSet e() {
        Object jVar;
        HashSet hashSet = new HashSet();
        Iterator it = this.f2474c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((m0) it.next()).f2631c.mContainer;
            if (viewGroup != null) {
                kotlin.jvm.internal.i.f(H(), "factory");
                Object tag = viewGroup.getTag(2131366478);
                if (tag instanceof SpecialEffectsController) {
                    jVar = (SpecialEffectsController) tag;
                } else {
                    jVar = new androidx.fragment.app.j(viewGroup);
                    viewGroup.setTag(2131366478, jVar);
                }
                hashSet.add(jVar);
            }
        }
        return hashSet;
    }

    public final void e0(@NonNull Fragment fragment) {
        ViewGroup viewGroupF = F(fragment);
        if (viewGroupF != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupF.getTag(2131368515) == null) {
                    viewGroupF.setTag(2131368515, fragment);
                }
                ((Fragment) viewGroupF.getTag(2131368515)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    @NonNull
    public final m0 f(@NonNull Fragment fragment) {
        String str = fragment.mWho;
        o0 o0Var = this.f2474c;
        m0 m0Var = o0Var.f2651b.get(str);
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0Var2 = new m0(this.f2485n, o0Var, fragment);
        m0Var2.j(this.f2493v.f2721b.getClassLoader());
        m0Var2.f2633e = this.f2492u;
        return m0Var2;
    }

    public final void f0(IllegalStateException illegalStateException) {
        illegalStateException.getMessage();
        PrintWriter printWriter = new PrintWriter(new x0());
        y<?> yVar = this.f2493v;
        try {
            if (yVar != null) {
                yVar.d(printWriter, new String[0]);
            } else {
                u("  ", null, printWriter, new String[0]);
            }
            throw illegalStateException;
        } catch (Exception unused) {
            throw illegalStateException;
        }
    }

    public final void g(@NonNull Fragment fragment) {
        if (I(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (I(2)) {
                fragment.toString();
            }
            o0 o0Var = this.f2474c;
            synchronized (o0Var.f2650a) {
                o0Var.f2650a.remove(fragment);
            }
            fragment.mAdded = false;
            if (J(fragment)) {
                this.F = true;
            }
            e0(fragment);
        }
    }

    public final void g0() {
        synchronized (this.f2472a) {
            try {
                if (this.f2472a.isEmpty()) {
                    this.f2479h.c(D() > 0 && L(this.f2495x));
                } else {
                    this.f2479h.c(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(boolean z10, @NonNull Configuration configuration) {
        if (z10 && (this.f2493v instanceof androidx.core.content.e)) {
            f0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.h(true, configuration);
                }
            }
        }
    }

    public final boolean i(@NonNull MenuItem menuItem) {
        if (this.f2492u < 1) {
            return false;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f2492u < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.f2476e != null) {
            for (int i10 = 0; i10 < this.f2476e.size(); i10++) {
                Fragment fragment2 = this.f2476e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f2476e = arrayList;
        return z10;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.I = true;
        x(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).e();
        }
        y<?> yVar = this.f2493v;
        boolean z10 = yVar instanceof f1;
        o0 o0Var = this.f2474c;
        if (z10) {
            zIsChangingConfigurations = o0Var.f2653d.f2610e;
        } else {
            FragmentActivity fragmentActivity = yVar.f2721b;
            if (g0.b(fragmentActivity)) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator<BackStackState> it2 = this.f2481j.values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = it2.next().f2429a.iterator();
                while (it3.hasNext()) {
                    o0Var.f2653d.O0((String) it3.next());
                }
            }
        }
        t(-1);
        Object obj = this.f2493v;
        if (obj instanceof androidx.core.content.f) {
            ((androidx.core.content.f) obj).removeOnTrimMemoryListener(this.f2488q);
        }
        Object obj2 = this.f2493v;
        if (obj2 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj2).removeOnConfigurationChangedListener(this.f2487p);
        }
        Object obj3 = this.f2493v;
        if (obj3 instanceof androidx.core.app.b0) {
            ((androidx.core.app.b0) obj3).removeOnMultiWindowModeChangedListener(this.f2489r);
        }
        Object obj4 = this.f2493v;
        if (obj4 instanceof androidx.core.app.c0) {
            ((androidx.core.app.c0) obj4).removeOnPictureInPictureModeChangedListener(this.f2490s);
        }
        Object obj5 = this.f2493v;
        if ((obj5 instanceof androidx.core.view.r) && this.f2495x == null) {
            ((androidx.core.view.r) obj5).removeMenuProvider(this.f2491t);
        }
        this.f2493v = null;
        this.f2494w = null;
        this.f2495x = null;
        if (this.f2478g != null) {
            this.f2479h.b();
            this.f2478g = null;
        }
        androidx.p001activity.result.f fVar = this.B;
        if (fVar != null) {
            fVar.c();
            this.C.c();
            this.D.c();
        }
    }

    public final void l(boolean z10) {
        if (z10 && (this.f2493v instanceof androidx.core.content.f)) {
            f0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.l(true);
                }
            }
        }
    }

    public final void m(boolean z10, boolean z11) {
        if (z11 && (this.f2493v instanceof androidx.core.app.b0)) {
            f0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.m(z10, true);
                }
            }
        }
    }

    public final void n() {
        for (Fragment fragment : this.f2474c.e()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.n();
            }
        }
    }

    public final boolean o(@NonNull MenuItem menuItem) {
        if (this.f2492u < 1) {
            return false;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void p(@NonNull Menu menu) {
        if (this.f2492u < 1) {
            return;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void q(@Nullable Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.f2474c.b(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void r(boolean z10, boolean z11) {
        if (z11 && (this.f2493v instanceof androidx.core.app.c0)) {
            f0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.r(z10, true);
                }
            }
        }
    }

    public final boolean s(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.f2492u < 1) {
            return false;
        }
        for (Fragment fragment : this.f2474c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public final void t(int i10) {
        try {
            this.f2473b = true;
            for (m0 m0Var : this.f2474c.f2651b.values()) {
                if (m0Var != null) {
                    m0Var.f2633e = i10;
                }
            }
            N(i10, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).e();
            }
            this.f2473b = false;
            x(true);
        } catch (Throwable th2) {
            this.f2473b = false;
            throw th2;
        }
    }

    @NonNull
    public final String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "FragmentManager{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        sbA.append(" in ");
        Fragment fragment = this.f2495x;
        if (fragment != null) {
            sbA.append(fragment.getClass().getSimpleName());
            sbA.append("{");
            sbA.append(Integer.toHexString(System.identityHashCode(this.f2495x)));
            sbA.append("}");
        } else {
            y<?> yVar = this.f2493v;
            if (yVar != null) {
                sbA.append(yVar.getClass().getSimpleName());
                sbA.append("{");
                sbA.append(Integer.toHexString(System.identityHashCode(this.f2493v)));
                sbA.append("}");
            } else {
                sbA.append("null");
            }
        }
        sbA.append("}}");
        return sbA.toString();
    }

    public final void u(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        String strB = android.taobao.windvane.jsbridge.api.d.b(str, "    ");
        o0 o0Var = this.f2474c;
        o0Var.getClass();
        String str2 = str + "    ";
        HashMap<String, m0> map = o0Var.f2651b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (m0 m0Var : map.values()) {
                printWriter.print(str);
                if (m0Var != null) {
                    Fragment fragment = m0Var.f2631c;
                    printWriter.println(fragment);
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList<Fragment> arrayList = o0Var.f2650a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size3; i10++) {
                Fragment fragment2 = arrayList.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList2 = this.f2476e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size2; i11++) {
                Fragment fragment3 = this.f2476e.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<androidx.fragment.app.b> arrayList3 = this.f2475d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size; i12++) {
                androidx.fragment.app.b bVar = this.f2475d.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(bVar.toString());
                bVar.r(strB, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f2480i.get());
        synchronized (this.f2472a) {
            try {
                int size4 = this.f2472a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i13 = 0; i13 < size4; i13++) {
                        Object obj = (l) this.f2472a.get(i13);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i13);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f2493v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f2494w);
        if (this.f2495x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f2495x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2492u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.G);
        printWriter.print(" mStopped=");
        printWriter.print(this.H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.I);
        if (this.F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.F);
        }
    }

    public final void v(@NonNull l lVar, boolean z10) {
        if (!z10) {
            if (this.f2493v == null) {
                if (!this.I) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (M()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f2472a) {
            try {
                if (this.f2493v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f2472a.add(lVar);
                    a0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void w(boolean z10) {
        if (this.f2473b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f2493v == null) {
            if (!this.I) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f2493v.f2722c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10 && M()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.K == null) {
            this.K = new ArrayList<>();
            this.L = new ArrayList<>();
        }
    }

    public final boolean x(boolean z10) {
        boolean zA;
        w(z10);
        boolean z11 = false;
        while (true) {
            ArrayList<androidx.fragment.app.b> arrayList = this.K;
            ArrayList<Boolean> arrayList2 = this.L;
            synchronized (this.f2472a) {
                if (this.f2472a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f2472a.size();
                        zA = false;
                        for (int i10 = 0; i10 < size; i10++) {
                            zA |= this.f2472a.get(i10).a(arrayList, arrayList2);
                        }
                        this.f2472a.clear();
                        this.f2493v.f2722c.removeCallbacks(this.O);
                    } catch (Throwable th2) {
                        this.f2472a.clear();
                        this.f2493v.f2722c.removeCallbacks(this.O);
                        throw th2;
                    }
                }
            }
            if (!zA) {
                break;
            }
            this.f2473b = true;
            try {
                W(this.K, this.L);
                d();
                z11 = true;
            } catch (Throwable th3) {
                d();
                throw th3;
            }
        }
        g0();
        if (this.J) {
            this.J = false;
            for (m0 m0Var : this.f2474c.d()) {
                Fragment fragment = m0Var.f2631c;
                if (fragment.mDeferStart) {
                    if (this.f2473b) {
                        this.J = true;
                    } else {
                        fragment.mDeferStart = false;
                        m0Var.i();
                    }
                }
            }
        }
        this.f2474c.f2651b.values().removeAll(Collections.singleton(null));
        return z11;
    }

    public final void y(@NonNull androidx.fragment.app.b bVar, boolean z10) {
        if (z10 && (this.f2493v == null || this.I)) {
            return;
        }
        w(z10);
        bVar.a(this.K, this.L);
        this.f2473b = true;
        try {
            W(this.K, this.L);
            d();
            g0();
            boolean z11 = this.J;
            o0 o0Var = this.f2474c;
            if (z11) {
                this.J = false;
                for (m0 m0Var : o0Var.d()) {
                    Fragment fragment = m0Var.f2631c;
                    if (fragment.mDeferStart) {
                        if (this.f2473b) {
                            this.J = true;
                        } else {
                            fragment.mDeferStart = false;
                            m0Var.i();
                        }
                    }
                }
            }
            o0Var.f2651b.values().removeAll(Collections.singleton(null));
        } catch (Throwable th2) {
            d();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:62:0x017d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    public final void z(int i10, int i11, @NonNull ArrayList arrayList, @NonNull ArrayList arrayList2) {
        ViewGroup viewGroup;
        ArrayList<k> arrayList3;
        boolean z10;
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        int i15;
        boolean z14 = ((androidx.fragment.app.b) arrayList.get(i10)).f2669p;
        ArrayList<Fragment> arrayList4 = this.M;
        if (arrayList4 == null) {
            this.M = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        ArrayList<Fragment> arrayList5 = this.M;
        o0 o0Var = this.f2474c;
        arrayList5.addAll(o0Var.f());
        Fragment fragment = this.f2496y;
        int i16 = i10;
        boolean z15 = false;
        while (true) {
            int i17 = 1;
            if (i16 >= i11) {
                boolean z16 = z14;
                boolean z17 = z15;
                this.M.clear();
                if (!z16 && this.f2492u >= 1) {
                    for (int i18 = i10; i18 < i11; i18++) {
                        Iterator<p0.a> it = ((androidx.fragment.app.b) arrayList.get(i18)).f2654a.iterator();
                        while (it.hasNext()) {
                            Fragment fragment2 = it.next().f2671b;
                            if (fragment2 != null && fragment2.mFragmentManager != null) {
                                o0Var.g(f(fragment2));
                            }
                        }
                    }
                }
                for (int i19 = i10; i19 < i11; i19++) {
                    androidx.fragment.app.b bVar = (androidx.fragment.app.b) arrayList.get(i19);
                    if (((Boolean) arrayList2.get(i19)).booleanValue()) {
                        bVar.n(-1);
                        ArrayList<p0.a> arrayList6 = bVar.f2654a;
                        boolean z18 = true;
                        for (int size = arrayList6.size() - 1; size >= 0; size--) {
                            p0.a aVar = arrayList6.get(size);
                            Fragment fragment3 = aVar.f2671b;
                            if (fragment3 != null) {
                                fragment3.mBeingSaved = false;
                                fragment3.setPopDirection(z18);
                                int i20 = bVar.f2659f;
                                int i21 = 8194;
                                if (i20 != 4097) {
                                    if (i20 != 8194) {
                                        i21 = 4100;
                                        if (i20 != 8197) {
                                            i21 = i20 != 4099 ? i20 != 4100 ? 0 : 8197 : 4099;
                                        }
                                    } else {
                                        i21 = 4097;
                                    }
                                }
                                fragment3.setNextTransition(i21);
                                fragment3.setSharedElementNames(bVar.f2668o, bVar.f2667n);
                            }
                            int i22 = aVar.f2670a;
                            FragmentManager fragmentManager = bVar.f2568q;
                            switch (i22) {
                                case 1:
                                    fragment3.setAnimations(aVar.f2673d, aVar.f2674e, aVar.f2675f, aVar.f2676g);
                                    z18 = true;
                                    fragmentManager.b0(fragment3, true);
                                    fragmentManager.V(fragment3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f2670a);
                                case 3:
                                    fragment3.setAnimations(aVar.f2673d, aVar.f2674e, aVar.f2675f, aVar.f2676g);
                                    fragmentManager.a(fragment3);
                                    z18 = true;
                                    break;
                                case 4:
                                    fragment3.setAnimations(aVar.f2673d, aVar.f2674e, aVar.f2675f, aVar.f2676g);
                                    fragmentManager.getClass();
                                    if (I(2)) {
                                        Objects.toString(fragment3);
                                    }
                                    if (fragment3.mHidden) {
                                        fragment3.mHidden = false;
                                        fragment3.mHiddenChanged = !fragment3.mHiddenChanged;
                                    }
                                    z18 = true;
                                    break;
                                case 5:
                                    fragment3.setAnimations(aVar.f2673d, aVar.f2674e, aVar.f2675f, aVar.f2676g);
                                    fragmentManager.b0(fragment3, true);
                                    if (I(2)) {
                                        Objects.toString(fragment3);
                                    }
                                    if (!fragment3.mHidden) {
                                        fragment3.mHidden = true;
                                        fragment3.mHiddenChanged = !fragment3.mHiddenChanged;
                                        fragmentManager.e0(fragment3);
                                    }
                                    z18 = true;
                                    break;
                                case 6:
                                    fragment3.setAnimations(aVar.f2673d, aVar.f2674e, aVar.f2675f, aVar.f2676g);
                                    fragmentManager.c(fragment3);
                                    z18 = true;
                                    break;
                                case 7:
                                    fragment3.setAnimations(aVar.f2673d, aVar.f2674e, aVar.f2675f, aVar.f2676g);
                                    fragmentManager.b0(fragment3, true);
                                    fragmentManager.g(fragment3);
                                    z18 = true;
                                    break;
                                case 8:
                                    fragmentManager.d0(null);
                                    z18 = true;
                                    break;
                                case 9:
                                    fragmentManager.d0(fragment3);
                                    z18 = true;
                                    break;
                                case 10:
                                    fragmentManager.c0(fragment3, aVar.f2677h);
                                    z18 = true;
                                    break;
                            }
                        }
                    } else {
                        bVar.n(1);
                        ArrayList<p0.a> arrayList7 = bVar.f2654a;
                        int size2 = arrayList7.size();
                        for (int i23 = 0; i23 < size2; i23++) {
                            p0.a aVar2 = arrayList7.get(i23);
                            Fragment fragment4 = aVar2.f2671b;
                            if (fragment4 != null) {
                                fragment4.mBeingSaved = false;
                                fragment4.setPopDirection(false);
                                fragment4.setNextTransition(bVar.f2659f);
                                fragment4.setSharedElementNames(bVar.f2667n, bVar.f2668o);
                            }
                            int i24 = aVar2.f2670a;
                            FragmentManager fragmentManager2 = bVar.f2568q;
                            switch (i24) {
                                case 1:
                                    fragment4.setAnimations(aVar2.f2673d, aVar2.f2674e, aVar2.f2675f, aVar2.f2676g);
                                    fragmentManager2.b0(fragment4, false);
                                    fragmentManager2.a(fragment4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + aVar2.f2670a);
                                case 3:
                                    fragment4.setAnimations(aVar2.f2673d, aVar2.f2674e, aVar2.f2675f, aVar2.f2676g);
                                    fragmentManager2.V(fragment4);
                                    break;
                                case 4:
                                    fragment4.setAnimations(aVar2.f2673d, aVar2.f2674e, aVar2.f2675f, aVar2.f2676g);
                                    fragmentManager2.getClass();
                                    if (I(2)) {
                                        Objects.toString(fragment4);
                                    }
                                    if (!fragment4.mHidden) {
                                        fragment4.mHidden = true;
                                        fragment4.mHiddenChanged = !fragment4.mHiddenChanged;
                                        fragmentManager2.e0(fragment4);
                                    }
                                    break;
                                case 5:
                                    fragment4.setAnimations(aVar2.f2673d, aVar2.f2674e, aVar2.f2675f, aVar2.f2676g);
                                    fragmentManager2.b0(fragment4, false);
                                    if (I(2)) {
                                        Objects.toString(fragment4);
                                    }
                                    if (fragment4.mHidden) {
                                        fragment4.mHidden = false;
                                        fragment4.mHiddenChanged = !fragment4.mHiddenChanged;
                                    }
                                    break;
                                case 6:
                                    fragment4.setAnimations(aVar2.f2673d, aVar2.f2674e, aVar2.f2675f, aVar2.f2676g);
                                    fragmentManager2.g(fragment4);
                                    break;
                                case 7:
                                    fragment4.setAnimations(aVar2.f2673d, aVar2.f2674e, aVar2.f2675f, aVar2.f2676g);
                                    fragmentManager2.b0(fragment4, false);
                                    fragmentManager2.c(fragment4);
                                    break;
                                case 8:
                                    fragmentManager2.d0(fragment4);
                                    break;
                                case 9:
                                    fragmentManager2.d0(null);
                                    break;
                                case 10:
                                    fragmentManager2.c0(fragment4, aVar2.f2678i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
                if (z17 && (arrayList3 = this.f2484m) != null && !arrayList3.isEmpty()) {
                    LinkedHashSet<Fragment> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        androidx.fragment.app.b bVar2 = (androidx.fragment.app.b) it2.next();
                        HashSet hashSet = new HashSet();
                        for (int i25 = 0; i25 < bVar2.f2654a.size(); i25++) {
                            Fragment fragment5 = bVar2.f2654a.get(i25).f2671b;
                            if (fragment5 != null && bVar2.f2660g) {
                                hashSet.add(fragment5);
                            }
                        }
                        linkedHashSet.addAll(hashSet);
                    }
                    for (k kVar : this.f2484m) {
                        for (Fragment fragment6 : linkedHashSet) {
                            kVar.getClass();
                        }
                    }
                    for (k kVar2 : this.f2484m) {
                        for (Fragment fragment7 : linkedHashSet) {
                            kVar2.getClass();
                        }
                    }
                }
                for (int i26 = i10; i26 < i11; i26++) {
                    androidx.fragment.app.b bVar3 = (androidx.fragment.app.b) arrayList.get(i26);
                    if (zBooleanValue) {
                        for (int size3 = bVar3.f2654a.size() - 1; size3 >= 0; size3--) {
                            Fragment fragment8 = bVar3.f2654a.get(size3).f2671b;
                            if (fragment8 != null) {
                                f(fragment8).i();
                            }
                        }
                    } else {
                        Iterator<p0.a> it3 = bVar3.f2654a.iterator();
                        while (it3.hasNext()) {
                            Fragment fragment9 = it3.next().f2671b;
                            if (fragment9 != null) {
                                f(fragment9).i();
                            }
                        }
                    }
                }
                N(this.f2492u, true);
                HashSet<SpecialEffectsController> hashSet2 = new HashSet();
                for (int i27 = i10; i27 < i11; i27++) {
                    Iterator<p0.a> it4 = ((androidx.fragment.app.b) arrayList.get(i27)).f2654a.iterator();
                    while (it4.hasNext()) {
                        Fragment fragment10 = it4.next().f2671b;
                        if (fragment10 != null && (viewGroup = fragment10.mContainer) != null) {
                            hashSet2.add(SpecialEffectsController.f(viewGroup, this));
                        }
                    }
                }
                for (SpecialEffectsController specialEffectsController : hashSet2) {
                    specialEffectsController.f2550d = zBooleanValue;
                    specialEffectsController.g();
                    specialEffectsController.c();
                }
                for (int i28 = i10; i28 < i11; i28++) {
                    androidx.fragment.app.b bVar4 = (androidx.fragment.app.b) arrayList.get(i28);
                    if (((Boolean) arrayList2.get(i28)).booleanValue() && bVar4.f2570s >= 0) {
                        bVar4.f2570s = -1;
                    }
                    bVar4.getClass();
                }
                if (!z17 || this.f2484m == null) {
                    return;
                }
                for (int i29 = 0; i29 < this.f2484m.size(); i29++) {
                    this.f2484m.get(i29).a();
                }
                return;
            }
            androidx.fragment.app.b bVar5 = (androidx.fragment.app.b) arrayList.get(i16);
            if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                z10 = z14;
                i12 = i16;
                z11 = z15;
                int i30 = 1;
                ArrayList<Fragment> arrayList8 = this.M;
                ArrayList<p0.a> arrayList9 = bVar5.f2654a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    p0.a aVar3 = arrayList9.get(size4);
                    int i31 = aVar3.f2670a;
                    if (i31 == i30) {
                        arrayList8.remove(aVar3.f2671b);
                    } else if (i31 != 3) {
                        switch (i31) {
                            case 6:
                                arrayList8.add(aVar3.f2671b);
                                break;
                            case 7:
                                arrayList8.remove(aVar3.f2671b);
                                break;
                            case 8:
                                fragment = null;
                                break;
                            case 9:
                                fragment = aVar3.f2671b;
                                break;
                            case 10:
                                aVar3.f2678i = aVar3.f2677h;
                                break;
                        }
                    } else {
                        arrayList8.add(aVar3.f2671b);
                    }
                    size4--;
                    i30 = 1;
                }
            } else {
                ArrayList<Fragment> arrayList10 = this.M;
                int i32 = 0;
                while (true) {
                    ArrayList<p0.a> arrayList11 = bVar5.f2654a;
                    if (i32 < arrayList11.size()) {
                        p0.a aVar4 = arrayList11.get(i32);
                        int i33 = aVar4.f2670a;
                        if (i33 == i17) {
                            z12 = z14;
                            i13 = i16;
                            z13 = z15;
                            i14 = 1;
                            arrayList10.add(aVar4.f2671b);
                        } else if (i33 != 2) {
                            if (i33 == 3 || i33 == 6) {
                                z12 = z14;
                                arrayList10.remove(aVar4.f2671b);
                                Fragment fragment11 = aVar4.f2671b;
                                if (fragment11 == fragment) {
                                    arrayList11.add(i32, new p0.a(fragment11, 9));
                                    i32++;
                                    i13 = i16;
                                    z13 = z15;
                                    i14 = 1;
                                    fragment = null;
                                }
                            } else if (i33 == 7) {
                                z12 = z14;
                                i13 = i16;
                                z13 = z15;
                                i14 = 1;
                                arrayList10.add(aVar4.f2671b);
                            } else if (i33 != 8) {
                                z12 = z14;
                            } else {
                                z12 = z14;
                                arrayList11.add(i32, new p0.a(9, fragment, 0));
                                aVar4.f2672c = true;
                                i32++;
                                fragment = aVar4.f2671b;
                            }
                            i13 = i16;
                            z13 = z15;
                            i14 = 1;
                        } else {
                            z12 = z14;
                            Fragment fragment12 = aVar4.f2671b;
                            int i34 = fragment12.mContainerId;
                            int size5 = arrayList10.size() - 1;
                            boolean z19 = false;
                            while (size5 >= 0) {
                                int i35 = i16;
                                Fragment fragment13 = arrayList10.get(size5);
                                boolean z20 = z15;
                                if (fragment13.mContainerId != i34) {
                                    i34 = i34;
                                } else if (fragment13 == fragment12) {
                                    i34 = i34;
                                    z19 = true;
                                } else {
                                    if (fragment13 == fragment) {
                                        i15 = 0;
                                        arrayList11.add(i32, new p0.a(9, fragment13, 0));
                                        i32++;
                                        fragment = null;
                                    } else {
                                        i15 = 0;
                                    }
                                    p0.a aVar5 = new p0.a(3, fragment13, i15);
                                    aVar5.f2673d = aVar4.f2673d;
                                    aVar5.f2675f = aVar4.f2675f;
                                    aVar5.f2674e = aVar4.f2674e;
                                    aVar5.f2676g = aVar4.f2676g;
                                    arrayList11.add(i32, aVar5);
                                    arrayList10.remove(fragment13);
                                    i32++;
                                    fragment = fragment;
                                }
                                size5--;
                                i34 = i34;
                                z15 = z20;
                                i16 = i35;
                            }
                            i13 = i16;
                            z13 = z15;
                            i14 = 1;
                            if (z19) {
                                arrayList11.remove(i32);
                                i32--;
                            } else {
                                aVar4.f2670a = 1;
                                aVar4.f2672c = true;
                                arrayList10.add(fragment12);
                            }
                        }
                        i32 += i14;
                        z14 = z12;
                        z15 = z13;
                        i16 = i13;
                        i17 = 1;
                    } else {
                        z10 = z14;
                        i12 = i16;
                        z11 = z15;
                    }
                }
            }
            z15 = z11 || bVar5.f2660g;
            i16 = i12 + 1;
            z14 = z10;
        }
    }
}
