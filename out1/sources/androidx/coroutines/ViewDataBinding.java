package androidx.coroutines;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.LiveData;
import androidx.p002lifecycle.OnLifecycleEvent;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.w;
import androidx.p002lifecycle.x;
import anet.channel.session.h;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class ViewDataBinding extends androidx.coroutines.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f2216n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f2217o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f2218p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ReferenceQueue<ViewDataBinding> f2219q = new ReferenceQueue<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c f2220r = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q[] f2223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f2224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Choreographer f2226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f2227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f2228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.coroutines.f f2229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewDataBinding f2230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x f2231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OnStartListener f2232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2233m;

    public static class OnStartListener implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ViewDataBinding> f2234a;

        public OnStartListener(ViewDataBinding viewDataBinding) {
            this.f2234a = new WeakReference<>(viewDataBinding);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f2234a.get();
            if (viewDataBinding != null) {
                viewDataBinding.c();
            }
        }
    }

    public class a implements androidx.coroutines.d {
        @Override // androidx.coroutines.d
        public final q a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new g(viewDataBinding, i10, referenceQueue).f2241a;
        }
    }

    public class b implements androidx.coroutines.d {
        @Override // androidx.coroutines.d
        public final q a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new f(viewDataBinding, i10, referenceQueue).f2239a;
        }
    }

    public class c implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public final void onViewAttachedToWindow(View view) {
            (view != null ? (ViewDataBinding) view.getTag(2131363043) : null).f2221a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                ViewDataBinding.this.f2222b = false;
            }
            while (true) {
                Reference<? extends ViewDataBinding> referencePoll = ViewDataBinding.f2219q.poll();
                if (referencePoll == null) {
                    break;
                } else if (referencePoll instanceof q) {
                    ((q) referencePoll).a();
                }
            }
            if (ViewDataBinding.this.f2224d.isAttachedToWindow()) {
                ViewDataBinding.this.c();
                return;
            }
            View view = ViewDataBinding.this.f2224d;
            c cVar = ViewDataBinding.f2220r;
            view.removeOnAttachStateChangeListener(cVar);
            ViewDataBinding.this.f2224d.addOnAttachStateChangeListener(cVar);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[][] f2236a = new String[5][];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f2237b = new int[5][];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f2238c = new int[5][];
    }

    public static class f implements f0, l<LiveData<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<LiveData<?>> f2239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public WeakReference<x> f2240b = null;

        public f(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f2239a = new q<>(viewDataBinding, i10, this, referenceQueue);
        }

        @Override // androidx.coroutines.l
        public final void a(@Nullable x xVar) {
            WeakReference<x> weakReference = this.f2240b;
            x xVar2 = weakReference == null ? null : weakReference.get();
            LiveData<?> liveData = this.f2239a.f2259c;
            if (liveData != null) {
                if (xVar2 != null) {
                    liveData.k(this);
                }
                if (xVar != null) {
                    liveData.f(xVar, this);
                }
            }
            if (xVar != null) {
                this.f2240b = new WeakReference<>(xVar);
            }
        }

        @Override // androidx.coroutines.l
        public final void addListener(LiveData<?> liveData) {
            LiveData<?> liveData2 = liveData;
            WeakReference<x> weakReference = this.f2240b;
            x xVar = weakReference == null ? null : weakReference.get();
            if (xVar != null) {
                liveData2.f(xVar, this);
            }
        }

        @Override // androidx.p002lifecycle.f0
        public final void onChanged(@Nullable Object obj) {
            q<LiveData<?>> qVar = this.f2239a;
            ViewDataBinding viewDataBinding = (ViewDataBinding) qVar.get();
            if (viewDataBinding == null) {
                qVar.a();
            }
            if (viewDataBinding != null) {
                LiveData<?> liveData = qVar.f2259c;
                if (viewDataBinding.f2233m || !viewDataBinding.i(qVar.f2258b, 0, liveData)) {
                    return;
                }
                viewDataBinding.k();
            }
        }

        @Override // androidx.coroutines.l
        public final void removeListener(LiveData<?> liveData) {
            liveData.k(this);
        }
    }

    public static class g extends j.a implements l<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<j> f2241a;

        public g(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f2241a = new q<>(viewDataBinding, i10, this, referenceQueue);
        }

        @Override // androidx.coroutines.l
        public final void a(x xVar) {
        }

        @Override // androidx.coroutines.l
        public final void addListener(j jVar) {
            jVar.addOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.j.a
        public final void b(int i10, j jVar) {
            q<j> qVar = this.f2241a;
            ViewDataBinding viewDataBinding = (ViewDataBinding) qVar.get();
            if (viewDataBinding == null) {
                qVar.a();
            }
            if (viewDataBinding != null && qVar.f2259c == jVar && !viewDataBinding.f2233m && viewDataBinding.i(qVar.f2258b, i10, jVar)) {
                viewDataBinding.k();
            }
        }

        @Override // androidx.coroutines.l
        public final void removeListener(j jVar) {
            jVar.removeOnPropertyChangedCallback(this);
        }
    }

    public ViewDataBinding(View view, int i10, Object obj) {
        androidx.coroutines.f fVar;
        if (obj == null) {
            fVar = null;
        } else {
            if (!(obj instanceof androidx.coroutines.f)) {
                throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            }
            fVar = (androidx.coroutines.f) obj;
        }
        this.f2221a = new d();
        this.f2222b = false;
        this.f2229i = fVar;
        this.f2223c = new q[i10];
        this.f2224d = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f2216n) {
            this.f2226f = Choreographer.getInstance();
            this.f2227g = new o(this);
        } else {
            this.f2227g = null;
            this.f2228h = new Handler(Looper.myLooper());
        }
    }

    public static int d(int i10, View view) {
        return Build.VERSION.SDK_INT >= 23 ? view.getContext().getColor(i10) : view.getResources().getColor(i10);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    public static void g(androidx.coroutines.f fVar, View view, Object[] objArr, e eVar, SparseIntArray sparseIntArray, boolean z10) {
        int iCharAt;
        boolean z11;
        int i10;
        int i11;
        boolean z12;
        int i12;
        int id;
        int i13;
        int i14;
        int length;
        e eVar2 = eVar;
        if ((view != null ? (ViewDataBinding) view.getTag(2131363043) : null) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        int i15 = 1;
        if (z10 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str.length()) != (i14 = iLastIndexOf + 1)) {
                int i16 = i14;
                while (true) {
                    if (i16 >= length) {
                        int length2 = str.length();
                        iCharAt = 0;
                        while (i14 < length2) {
                            iCharAt = (iCharAt * 10) + (str.charAt(i14) - '0');
                            i14++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (eVar2 == null) {
                            iCharAt = -1;
                        }
                        z11 = true;
                    } else if (Character.isDigit(str.charAt(i16))) {
                        i16++;
                    }
                }
            }
            z11 = false;
            iCharAt = -1;
        } else if (str == null || !str.startsWith("binding_")) {
            z11 = false;
            iCharAt = -1;
        } else {
            int length3 = str.length();
            iCharAt = 0;
            for (int i17 = 8; i17 < length3; i17++) {
                iCharAt = (iCharAt * 10) + (str.charAt(i17) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (eVar2 == null) {
                iCharAt = -1;
            }
            z11 = true;
        }
        if (!z11 && (id = view.getId()) > 0 && sparseIntArray != null && (i13 = sparseIntArray.get(id, -1)) >= 0 && objArr[i13] == null) {
            objArr[i13] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i18 = 0;
            int i19 = 0;
            while (i18 < childCount) {
                View childAt = viewGroup.getChildAt(i18);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    i10 = i18;
                    i11 = i19;
                    z12 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (str2.endsWith("_0") && str2.startsWith("layout") && str2.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str2.subSequence(str2.indexOf(47) + i15, str2.length() - 2);
                        String[] strArr = eVar2.f2236a[iCharAt];
                        int length4 = strArr.length;
                        int i20 = i19;
                        while (true) {
                            if (i20 >= length4) {
                                i20 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i20])) {
                                break;
                            } else {
                                i20++;
                            }
                        }
                        if (i20 >= 0) {
                            int i21 = i20 + 1;
                            int i22 = eVar2.f2237b[iCharAt][i20];
                            int i23 = eVar2.f2238c[iCharAt][i20];
                            String str3 = (String) viewGroup.getChildAt(i18).getTag();
                            String strB = h.b(i15, 0, str3);
                            int length5 = strB.length();
                            int childCount2 = viewGroup.getChildCount();
                            int i24 = i18;
                            int i25 = i18 + 1;
                            while (true) {
                                if (i25 >= childCount2) {
                                    i12 = i22;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i25);
                                int i26 = i25;
                                String str4 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str4 != null && str4.startsWith(strB)) {
                                    i12 = i22;
                                    if (str4.length() == str3.length() && str4.charAt(str4.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str4.length();
                                    if (length6 != length5) {
                                        int i27 = length5;
                                        while (true) {
                                            if (i27 >= length6) {
                                                i24 = i26;
                                                break;
                                            } else if (!Character.isDigit(str4.charAt(i27))) {
                                                break;
                                            } else {
                                                i27++;
                                            }
                                        }
                                    }
                                } else {
                                    i12 = i22;
                                }
                                i25 = i26 + 1;
                                i22 = i12;
                            }
                            if (i24 == i18) {
                                objArr[i12] = androidx.coroutines.g.f2248a.getDataBinder(fVar, childAt, i23);
                            } else {
                                int i28 = i24 - i18;
                                int i29 = i28 + 1;
                                View[] viewArr = new View[i29];
                                for (int i30 = 0; i30 < i29; i30++) {
                                    viewArr[i30] = viewGroup.getChildAt(i18 + i30);
                                }
                                objArr[i12] = androidx.coroutines.g.f2248a.getDataBinder(fVar, viewArr, i23);
                                i18 += i28;
                            }
                            i11 = i21;
                            i10 = i18;
                            z12 = true;
                        } else {
                            i10 = i18;
                            i11 = i19;
                            z12 = false;
                        }
                    } else {
                        i10 = i18;
                        i11 = i19;
                        z12 = false;
                    }
                }
                if (!z12) {
                    g(fVar, childAt, objArr, eVar, sparseIntArray, false);
                }
                i18 = i10 + 1;
                eVar2 = eVar;
                i19 = i11;
                i15 = 1;
            }
        }
    }

    public static Object[] h(androidx.coroutines.f fVar, View view, int i10, e eVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        g(fVar, view, objArr, eVar, sparseIntArray, true);
        return objArr;
    }

    public static boolean l(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public abstract void a();

    public final void b() {
        if (this.f2225e) {
            k();
        } else if (e()) {
            this.f2225e = true;
            a();
            this.f2225e = false;
        }
    }

    public final void c() {
        ViewDataBinding viewDataBinding = this.f2230j;
        if (viewDataBinding == null) {
            b();
        } else {
            viewDataBinding.c();
        }
    }

    public abstract boolean e();

    public abstract void f();

    public abstract boolean i(int i10, int i11, Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(int i10, Object obj, androidx.coroutines.d dVar) {
        if (obj == 0) {
            return;
        }
        q[] qVarArr = this.f2223c;
        q qVarA = qVarArr[i10];
        if (qVarA == null) {
            qVarA = dVar.a(this, i10, f2219q);
            qVarArr[i10] = qVarA;
            x xVar = this.f2231k;
            if (xVar != null) {
                qVarA.f2257a.a(xVar);
            }
        }
        qVarA.a();
        qVarA.f2259c = obj;
        qVarA.f2257a.addListener(obj);
    }

    public final void k() {
        ViewDataBinding viewDataBinding = this.f2230j;
        if (viewDataBinding != null) {
            viewDataBinding.k();
            return;
        }
        x xVar = this.f2231k;
        if (xVar == null || xVar.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f2222b) {
                        return;
                    }
                    this.f2222b = true;
                    if (f2216n) {
                        this.f2226f.postFrameCallback(this.f2227g);
                    } else {
                        this.f2228h.post(this.f2221a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @MainThread
    public void m(@Nullable x xVar) {
        boolean z10 = xVar instanceof Fragment;
        x xVar2 = this.f2231k;
        if (xVar2 == xVar) {
            return;
        }
        if (xVar2 != null) {
            xVar2.getLifecycle().c(this.f2232l);
        }
        this.f2231k = xVar;
        if (xVar != null) {
            if (this.f2232l == null) {
                this.f2232l = new OnStartListener(this);
            }
            xVar.getLifecycle().a(this.f2232l);
        }
        for (q qVar : this.f2223c) {
            if (qVar != null) {
                qVar.f2257a.a(xVar);
            }
        }
    }

    public final void n(int i10, LiveData liveData) {
        this.f2233m = true;
        try {
            b bVar = f2218p;
            if (liveData == null) {
                q qVar = this.f2223c[i10];
                if (qVar != null) {
                    qVar.a();
                }
            } else {
                q qVar2 = this.f2223c[i10];
                if (qVar2 == null) {
                    j(i10, liveData, bVar);
                } else if (qVar2.f2259c != liveData) {
                    qVar2.a();
                    j(i10, liveData, bVar);
                }
            }
        } finally {
            this.f2233m = false;
        }
    }

    public final void o(int i10, j jVar) {
        if (jVar == null) {
            q qVar = this.f2223c[i10];
            if (qVar != null) {
                qVar.a();
                return;
            }
            return;
        }
        q qVar2 = this.f2223c[i10];
        a aVar = f2217o;
        if (qVar2 == null) {
            j(i10, jVar, aVar);
        } else {
            if (qVar2.f2259c == jVar) {
                return;
            }
            qVar2.a();
            j(i10, jVar, aVar);
        }
    }
}
