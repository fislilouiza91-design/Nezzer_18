package androidx.databinding;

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
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.OnLifecycleEvent;
import androidx.p004lifecycle.f0;
import androidx.p004lifecycle.w;
import androidx.p004lifecycle.x;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f2744n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f2745o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f2746p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ReferenceQueue<ViewDataBinding> f2747q = new ReferenceQueue<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c f2748r = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f2749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q[] f2751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f2752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Choreographer f2754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f2755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f2756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.databinding.f f2757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewDataBinding f2758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public x f2759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OnStartListener f2760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2761m;

    public static class OnStartListener implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ViewDataBinding> f2762a;

        public OnStartListener(ViewDataBinding viewDataBinding) {
            this.f2762a = new WeakReference<>(viewDataBinding);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f2762a.get();
            if (viewDataBinding != null) {
                viewDataBinding.c();
            }
        }
    }

    public class a implements androidx.databinding.d {
        @Override // androidx.databinding.d
        public final q a(ViewDataBinding viewDataBinding, int i12, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new g(viewDataBinding, i12, referenceQueue).f2769a;
        }
    }

    public class b implements androidx.databinding.d {
        @Override // androidx.databinding.d
        public final q a(ViewDataBinding viewDataBinding, int i12, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new f(viewDataBinding, i12, referenceQueue).f2767a;
        }
    }

    public class c implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(19)
        public final void onViewAttachedToWindow(View view) {
            (view != null ? (ViewDataBinding) view.getTag(2131363043) : null).f2749a.run();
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
                ViewDataBinding.this.f2750b = false;
            }
            while (true) {
                Reference<? extends ViewDataBinding> referencePoll = ViewDataBinding.f2747q.poll();
                if (referencePoll == null) {
                    break;
                } else if (referencePoll instanceof q) {
                    ((q) referencePoll).a();
                }
            }
            if (ViewDataBinding.this.f2752d.isAttachedToWindow()) {
                ViewDataBinding.this.c();
                return;
            }
            View view = ViewDataBinding.this.f2752d;
            c cVar = ViewDataBinding.f2748r;
            view.removeOnAttachStateChangeListener(cVar);
            ViewDataBinding.this.f2752d.addOnAttachStateChangeListener(cVar);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[][] f2764a = new String[5][];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[][] f2765b = new int[5][];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[][] f2766c = new int[5][];
    }

    public static class f implements f0, l<LiveData<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<LiveData<?>> f2767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public WeakReference<x> f2768b = null;

        public f(ViewDataBinding viewDataBinding, int i12, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f2767a = new q<>(viewDataBinding, i12, this, referenceQueue);
        }

        @Override // androidx.databinding.l
        public final void a(@Nullable x xVar) {
            WeakReference<x> weakReference = this.f2768b;
            x xVar2 = weakReference == null ? null : weakReference.get();
            LiveData<?> liveData = this.f2767a.f2787c;
            if (liveData != null) {
                if (xVar2 != null) {
                    liveData.k(this);
                }
                if (xVar != null) {
                    liveData.f(xVar, this);
                }
            }
            if (xVar != null) {
                this.f2768b = new WeakReference<>(xVar);
            }
        }

        @Override // androidx.databinding.l
        public final void addListener(LiveData<?> liveData) {
            LiveData<?> liveData2 = liveData;
            WeakReference<x> weakReference = this.f2768b;
            x xVar = weakReference == null ? null : weakReference.get();
            if (xVar != null) {
                liveData2.f(xVar, this);
            }
        }

        @Override // androidx.p004lifecycle.f0
        public final void onChanged(@Nullable Object obj) {
            q<LiveData<?>> qVar = this.f2767a;
            ViewDataBinding viewDataBinding = (ViewDataBinding) qVar.get();
            if (viewDataBinding == null) {
                qVar.a();
            }
            if (viewDataBinding != null) {
                LiveData<?> liveData = qVar.f2787c;
                if (viewDataBinding.f2761m || !viewDataBinding.i(qVar.f2786b, 0, liveData)) {
                    return;
                }
                viewDataBinding.k();
            }
        }

        @Override // androidx.databinding.l
        public final void removeListener(LiveData<?> liveData) {
            liveData.k(this);
        }
    }

    public static class g extends j.a implements l<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<j> f2769a;

        public g(ViewDataBinding viewDataBinding, int i12, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f2769a = new q<>(viewDataBinding, i12, this, referenceQueue);
        }

        @Override // androidx.databinding.l
        public final void a(x xVar) {
        }

        @Override // androidx.databinding.l
        public final void addListener(j jVar) {
            jVar.addOnPropertyChangedCallback(this);
        }

        @Override // androidx.databinding.j.a
        public final void b(int i12, j jVar) {
            q<j> qVar = this.f2769a;
            ViewDataBinding viewDataBinding = (ViewDataBinding) qVar.get();
            if (viewDataBinding == null) {
                qVar.a();
            }
            if (viewDataBinding != null && qVar.f2787c == jVar && !viewDataBinding.f2761m && viewDataBinding.i(qVar.f2786b, i12, jVar)) {
                viewDataBinding.k();
            }
        }

        @Override // androidx.databinding.l
        public final void removeListener(j jVar) {
            jVar.removeOnPropertyChangedCallback(this);
        }
    }

    public ViewDataBinding(View view, int i12, Object obj) {
        androidx.databinding.f fVar;
        if (obj == null) {
            fVar = null;
        } else {
            if (!(obj instanceof androidx.databinding.f)) {
                throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            }
            fVar = (androidx.databinding.f) obj;
        }
        this.f2749a = new d();
        this.f2750b = false;
        this.f2757i = fVar;
        this.f2751c = new q[i12];
        this.f2752d = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        }
        if (f2744n) {
            this.f2754f = Choreographer.getInstance();
            this.f2755g = new o(this);
        } else {
            this.f2755g = null;
            this.f2756h = new Handler(Looper.myLooper());
        }
    }

    public static int d(int i12, View view) {
        return Build.VERSION.SDK_INT >= 23 ? view.getContext().getColor(i12) : view.getResources().getColor(i12);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    public static void g(androidx.databinding.f fVar, View view, Object[] objArr, e eVar, SparseIntArray sparseIntArray, boolean z12) {
        int iCharAt;
        boolean z13;
        int i12;
        int i13;
        boolean z14;
        int i14;
        int id;
        int i15;
        int i16;
        int length;
        e eVar2 = eVar;
        if ((view != null ? (ViewDataBinding) view.getTag(2131363043) : null) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        int i17 = 1;
        if (z12 && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str.length()) != (i16 = iLastIndexOf + 1)) {
                int i18 = i16;
                while (true) {
                    if (i18 >= length) {
                        int length2 = str.length();
                        iCharAt = 0;
                        while (i16 < length2) {
                            iCharAt = (iCharAt * 10) + (str.charAt(i16) - '0');
                            i16++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (eVar2 == null) {
                            iCharAt = -1;
                        }
                        z13 = true;
                    } else if (Character.isDigit(str.charAt(i18))) {
                        i18++;
                    }
                }
            }
            z13 = false;
            iCharAt = -1;
        } else if (str == null || !str.startsWith("binding_")) {
            z13 = false;
            iCharAt = -1;
        } else {
            int length3 = str.length();
            iCharAt = 0;
            for (int i19 = 8; i19 < length3; i19++) {
                iCharAt = (iCharAt * 10) + (str.charAt(i19) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (eVar2 == null) {
                iCharAt = -1;
            }
            z13 = true;
        }
        if (!z13 && (id = view.getId()) > 0 && sparseIntArray != null && (i15 = sparseIntArray.get(id, -1)) >= 0 && objArr[i15] == null) {
            objArr[i15] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i22 = 0;
            int i23 = 0;
            while (i22 < childCount) {
                View childAt = viewGroup.getChildAt(i22);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    i12 = i22;
                    i13 = i23;
                    z14 = false;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (str2.endsWith("_0") && str2.startsWith("layout") && str2.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str2.subSequence(str2.indexOf(47) + i17, str2.length() - 2);
                        String[] strArr = eVar2.f2764a[iCharAt];
                        int length4 = strArr.length;
                        int i24 = i23;
                        while (true) {
                            if (i24 >= length4) {
                                i24 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i24])) {
                                break;
                            } else {
                                i24++;
                            }
                        }
                        if (i24 >= 0) {
                            int i25 = i24 + 1;
                            int i26 = eVar2.f2765b[iCharAt][i24];
                            int i27 = eVar2.f2766c[iCharAt][i24];
                            String str3 = (String) viewGroup.getChildAt(i22).getTag();
                            String strB = anet.channel.session.h.b(i17, 0, str3);
                            int length5 = strB.length();
                            int childCount2 = viewGroup.getChildCount();
                            int i28 = i22;
                            int i29 = i22 + 1;
                            while (true) {
                                if (i29 >= childCount2) {
                                    i14 = i26;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i29);
                                int i32 = i29;
                                String str4 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str4 != null && str4.startsWith(strB)) {
                                    i14 = i26;
                                    if (str4.length() == str3.length() && str4.charAt(str4.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str4.length();
                                    if (length6 != length5) {
                                        int i33 = length5;
                                        while (true) {
                                            if (i33 >= length6) {
                                                i28 = i32;
                                                break;
                                            } else if (!Character.isDigit(str4.charAt(i33))) {
                                                break;
                                            } else {
                                                i33++;
                                            }
                                        }
                                    }
                                } else {
                                    i14 = i26;
                                }
                                i29 = i32 + 1;
                                i26 = i14;
                            }
                            if (i28 == i22) {
                                objArr[i14] = androidx.databinding.g.f2776a.getDataBinder(fVar, childAt, i27);
                            } else {
                                int i34 = i28 - i22;
                                int i35 = i34 + 1;
                                View[] viewArr = new View[i35];
                                for (int i36 = 0; i36 < i35; i36++) {
                                    viewArr[i36] = viewGroup.getChildAt(i22 + i36);
                                }
                                objArr[i14] = androidx.databinding.g.f2776a.getDataBinder(fVar, viewArr, i27);
                                i22 += i34;
                            }
                            i13 = i25;
                            i12 = i22;
                            z14 = true;
                        } else {
                            i12 = i22;
                            i13 = i23;
                            z14 = false;
                        }
                    } else {
                        i12 = i22;
                        i13 = i23;
                        z14 = false;
                    }
                }
                if (!z14) {
                    g(fVar, childAt, objArr, eVar, sparseIntArray, false);
                }
                i22 = i12 + 1;
                eVar2 = eVar;
                i23 = i13;
                i17 = 1;
            }
        }
    }

    public static Object[] h(androidx.databinding.f fVar, View view, int i12, e eVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i12];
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
        if (this.f2753e) {
            k();
        } else if (e()) {
            this.f2753e = true;
            a();
            this.f2753e = false;
        }
    }

    public final void c() {
        ViewDataBinding viewDataBinding = this.f2758j;
        if (viewDataBinding == null) {
            b();
        } else {
            viewDataBinding.c();
        }
    }

    public abstract boolean e();

    public abstract void f();

    public abstract boolean i(int i12, int i13, Object obj);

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
    public final void j(int i12, Object obj, androidx.databinding.d dVar) {
        if (obj == 0) {
            return;
        }
        q[] qVarArr = this.f2751c;
        q qVarA = qVarArr[i12];
        if (qVarA == null) {
            qVarA = dVar.a(this, i12, f2747q);
            qVarArr[i12] = qVarA;
            x xVar = this.f2759k;
            if (xVar != null) {
                qVarA.f2785a.a(xVar);
            }
        }
        qVarA.a();
        qVarA.f2787c = obj;
        qVarA.f2785a.addListener(obj);
    }

    public final void k() {
        ViewDataBinding viewDataBinding = this.f2758j;
        if (viewDataBinding != null) {
            viewDataBinding.k();
            return;
        }
        x xVar = this.f2759k;
        if (xVar == null || xVar.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f2750b) {
                        return;
                    }
                    this.f2750b = true;
                    if (f2744n) {
                        this.f2754f.postFrameCallback(this.f2755g);
                    } else {
                        this.f2756h.post(this.f2749a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @MainThread
    public void m(@Nullable x xVar) {
        boolean z12 = xVar instanceof Fragment;
        x xVar2 = this.f2759k;
        if (xVar2 == xVar) {
            return;
        }
        if (xVar2 != null) {
            xVar2.getLifecycle().c(this.f2760l);
        }
        this.f2759k = xVar;
        if (xVar != null) {
            if (this.f2760l == null) {
                this.f2760l = new OnStartListener(this);
            }
            xVar.getLifecycle().a(this.f2760l);
        }
        for (q qVar : this.f2751c) {
            if (qVar != null) {
                qVar.f2785a.a(xVar);
            }
        }
    }

    public final void n(int i12, LiveData liveData) {
        this.f2761m = true;
        try {
            b bVar = f2746p;
            if (liveData == null) {
                q qVar = this.f2751c[i12];
                if (qVar != null) {
                    qVar.a();
                }
            } else {
                q qVar2 = this.f2751c[i12];
                if (qVar2 == null) {
                    j(i12, liveData, bVar);
                } else if (qVar2.f2787c != liveData) {
                    qVar2.a();
                    j(i12, liveData, bVar);
                }
            }
        } finally {
            this.f2761m = false;
        }
    }

    public final void o(int i12, j jVar) {
        if (jVar == null) {
            q qVar = this.f2751c[i12];
            if (qVar != null) {
                qVar.a();
                return;
            }
            return;
        }
        q qVar2 = this.f2751c[i12];
        a aVar = f2745o;
        if (qVar2 == null) {
            j(i12, jVar, aVar);
        } else {
            if (qVar2.f2787c == jVar) {
                return;
            }
            qVar2.a();
            j(i12, jVar, aVar);
        }
    }
}
