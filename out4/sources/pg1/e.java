package pg1;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.UiThread;
import com.aliexpress.sky.user.manager.k;
import com.facebook.FacebookException;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.o;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    @NotNull
    public static final a f = new a();

    @Nullable
    public static e g;

    @NotNull
    public final Handler a = new Handler(Looper.getMainLooper());

    @NotNull
    public final Set<Activity> b;

    @NotNull
    public final LinkedHashSet c;

    @NotNull
    public HashSet<String> d;

    @NotNull
    public final HashMap<Integer, HashSet<String>> e;

    public static final class a {
        @JvmStatic
        @UiThread
        @NotNull
        public static Bundle b(@Nullable EventBinding eventBinding, @NotNull View view, @NotNull View view2) {
            Bundle bundle = new Bundle();
            List<qg1.a> listUnmodifiableList = Collections.unmodifiableList(eventBinding.c);
            kotlin.jvm.internal.i.e(listUnmodifiableList, "unmodifiableList(parameters)");
            for (qg1.a aVar : listUnmodifiableList) {
                String str = aVar.b;
                String str2 = aVar.a;
                if (str == null || str.length() <= 0) {
                    ArrayList arrayList = aVar.c;
                    if (arrayList.size() > 0) {
                        for (b bVar : kotlin.jvm.internal.i.a(aVar.d, "relative") ? c.a.a(view2, arrayList, 0, -1, view2.getClass().getSimpleName()) : c.a.a(view, arrayList, 0, -1, view.getClass().getSimpleName())) {
                            if (bVar.a() != null) {
                                qg1.d dVar = qg1.d.a;
                                String strI = qg1.d.i(bVar.a());
                                if (strI.length() > 0) {
                                    bundle.putString(str2, strI);
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    bundle.putString(str2, aVar.b);
                }
            }
            return bundle;
        }

        @JvmStatic
        @NotNull
        public final synchronized e a() {
            e eVar;
            e eVar2;
            try {
                eVar = null;
                if (dh1.a.b(e.class)) {
                    eVar2 = null;
                } else {
                    try {
                        eVar2 = e.g;
                    } catch (Throwable th) {
                        dh1.a.a(e.class, th);
                        eVar2 = null;
                    }
                }
                if (eVar2 == null) {
                    e eVar3 = new e();
                    if (!dh1.a.b(e.class)) {
                        try {
                            e.g = eVar3;
                        } catch (Throwable th2) {
                            dh1.a.a(e.class, th2);
                        }
                    }
                }
                if (!dh1.a.b(e.class)) {
                    try {
                        eVar = e.g;
                    } catch (Throwable th3) {
                        dh1.a.a(e.class, th3);
                    }
                }
                if (eVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
                }
            } catch (Throwable th4) {
                throw th4;
            }
            return eVar;
        }
    }

    public static final class b {

        @Nullable
        public final WeakReference<View> a;

        @NotNull
        public final String b;

        public b(@NotNull View view, @NotNull String str) {
            kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            kotlin.jvm.internal.i.f(str, "viewMapKey");
            this.a = new WeakReference<>(view);
            this.b = str;
        }

        @Nullable
        public final View a() {
            WeakReference<View> weakReference = this.a;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }
    }

    @UiThread
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {

        @NotNull
        public final WeakReference<View> a;

        @Nullable
        public ArrayList b;

        @NotNull
        public final HashSet<String> c;

        @NotNull
        public final String d;

        public static final class a {
            /* JADX WARN: Code duplicated, block: B:35:0x00d3  */
            /* JADX WARN: Code duplicated, block: B:37:0x00de  */
            /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:42:0x00f1  */
            /* JADX WARN: Code duplicated, block: B:44:0x0105  */
            /* JADX WARN: Code duplicated, block: B:47:0x010d  */
            /* JADX WARN: Code duplicated, block: B:49:0x0118  */
            /* JADX WARN: Code duplicated, block: B:51:0x011e  */
            /* JADX WARN: Code duplicated, block: B:52:0x0120  */
            /* JADX WARN: Code duplicated, block: B:55:0x0138  */
            /* JADX WARN: Code duplicated, block: B:58:0x0140  */
            /* JADX WARN: Code duplicated, block: B:60:0x0149  */
            /* JADX WARN: Code duplicated, block: B:62:0x015d  */
            /* JADX WARN: Code duplicated, block: B:65:0x0164  */
            /* JADX WARN: Code duplicated, block: B:67:0x016d  */
            /* JADX WARN: Code duplicated, block: B:70:0x0174  */
            /* JADX WARN: Code duplicated, block: B:73:0x018c  */
            /* JADX WARN: Code duplicated, block: B:78:0x019a  */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x0190, code lost:
            
                if (kotlin.jvm.internal.i.a(r1, r11) == false) goto L87;
             */
            /* JADX WARN: Instruction removed from duplicated block: B:47:0x010d, please report this as an issue */
            @kotlin.jvm.JvmStatic
            @org.jetbrains.annotations.NotNull
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.util.ArrayList a(@org.jetbrains.annotations.Nullable android.view.View r8, @org.jetbrains.annotations.NotNull java.util.List r9, int r10, int r11, @org.jetbrains.annotations.NotNull java.lang.String r12) {
                /*
                    Method dump skipped, instruction units count: 457
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: pg1.e.c.a.a(android.view.View, java.util.List, int, int, java.lang.String):java.util.ArrayList");
            }

            public static ArrayList b(ViewGroup viewGroup) {
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                if (childCount > 0) {
                    int i = 0;
                    while (true) {
                        int i2 = i + 1;
                        View childAt = viewGroup.getChildAt(i);
                        if (childAt.getVisibility() == 0) {
                            arrayList.add(childAt);
                        }
                        if (i2 >= childCount) {
                            break;
                        }
                        i = i2;
                    }
                }
                return arrayList;
            }
        }

        public c(@Nullable View view, @NotNull Handler handler, @NotNull HashSet<String> hashSet, @NotNull String str) {
            kotlin.jvm.internal.i.f(handler, "handler");
            kotlin.jvm.internal.i.f(hashSet, "listenerSet");
            this.a = new WeakReference<>(view);
            this.c = hashSet;
            this.d = str;
            handler.postDelayed(this, 200L);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0022  */
        public final void a(b bVar, View view, EventBinding eventBinding) {
            boolean z;
            View viewA = bVar.a();
            if (viewA == null) {
                return;
            }
            View.OnClickListener onClickListenerE = qg1.d.e(viewA);
            if (!(onClickListenerE instanceof pg1.b.a)) {
                z = false;
            } else {
                if (onClickListenerE == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnClickListener");
                }
                if (((pg1.b.a) onClickListenerE).e) {
                    z = true;
                } else {
                    z = false;
                }
            }
            HashSet<String> hashSet = this.c;
            String str = bVar.b;
            if (hashSet.contains(str) || z) {
                return;
            }
            pg1.b bVar2 = pg1.b.a;
            pg1.b.a aVar = null;
            if (!dh1.a.b(pg1.b.class)) {
                try {
                    pg1.b.a aVar2 = new pg1.b.a();
                    aVar2.a = eventBinding;
                    aVar2.b = new WeakReference<>(viewA);
                    aVar2.c = new WeakReference<>(view);
                    aVar2.d = qg1.d.e(viewA);
                    aVar2.e = true;
                    aVar = aVar2;
                } catch (Throwable th) {
                    dh1.a.a(pg1.b.class, th);
                }
            }
            viewA.setOnClickListener(aVar);
            hashSet.add(str);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0024  */
        public final void b(b bVar, View view, EventBinding eventBinding) {
            boolean z;
            AdapterView adapterView = (AdapterView) bVar.a();
            if (adapterView == null) {
                return;
            }
            AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
            if (!(onItemClickListener instanceof pg1.b.C0109b)) {
                z = false;
            } else {
                if (onItemClickListener == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessLoggingEventListener.AutoLoggingOnItemClickListener");
                }
                if (((pg1.b.C0109b) onItemClickListener).e) {
                    z = true;
                } else {
                    z = false;
                }
            }
            HashSet<String> hashSet = this.c;
            String str = bVar.b;
            if (hashSet.contains(str) || z) {
                return;
            }
            pg1.b bVar2 = pg1.b.a;
            pg1.b.C0109b c0109b = null;
            if (!dh1.a.b(pg1.b.class)) {
                try {
                    pg1.b.C0109b c0109b2 = new pg1.b.C0109b();
                    c0109b2.a = eventBinding;
                    c0109b2.b = new WeakReference<>(adapterView);
                    c0109b2.c = new WeakReference<>(view);
                    c0109b2.d = adapterView.getOnItemClickListener();
                    c0109b2.e = true;
                    c0109b = c0109b2;
                } catch (Throwable th) {
                    dh1.a.a(pg1.b.class, th);
                }
            }
            adapterView.setOnItemClickListener(c0109b);
            hashSet.add(str);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0021  */
        public final void c(b bVar, View view, EventBinding eventBinding) {
            boolean z;
            View viewA = bVar.a();
            if (viewA == null) {
                return;
            }
            View.OnTouchListener onTouchListenerF = qg1.d.f(viewA);
            if (!(onTouchListenerF instanceof f.a)) {
                z = false;
            } else {
                if (onTouchListenerF == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.RCTCodelessLoggingEventListener.AutoLoggingOnTouchListener");
                }
                if (((f.a) onTouchListenerF).e) {
                    z = true;
                } else {
                    z = false;
                }
            }
            HashSet<String> hashSet = this.c;
            String str = bVar.b;
            if (hashSet.contains(str) || z) {
                return;
            }
            int i = f.a;
            f.a aVar = null;
            if (!dh1.a.b(f.class)) {
                try {
                    aVar = new f.a(eventBinding, view, viewA);
                } catch (Throwable th) {
                    dh1.a.a(f.class, th);
                }
            }
            viewA.setOnTouchListener(aVar);
            hashSet.add(str);
        }

        public final void d() {
            boolean zEquals;
            View view;
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                return;
            }
            WeakReference<View> weakReference = this.a;
            if (weakReference.get() == null) {
                return;
            }
            int i = -1;
            int size = arrayList.size() - 1;
            if (size < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                EventBinding eventBinding = (EventBinding) arrayList.get(i2);
                View view2 = weakReference.get();
                if (eventBinding != null && view2 != null) {
                    String str = eventBinding.d;
                    int length = str.length();
                    String str2 = this.d;
                    if (length == 0 || str.equals(str2)) {
                        List listUnmodifiableList = Collections.unmodifiableList(eventBinding.b);
                        kotlin.jvm.internal.i.e(listUnmodifiableList, "unmodifiableList(path)");
                        if (listUnmodifiableList.size() <= 25) {
                            for (b bVar : a.a(view2, listUnmodifiableList, 0, i, str2)) {
                                try {
                                    View viewA = bVar.a();
                                    if (viewA != null) {
                                        qg1.d dVar = qg1.d.a;
                                        if (dh1.a.b(qg1.d.class)) {
                                            view = null;
                                            break;
                                        }
                                        View view3 = viewA;
                                        while (true) {
                                            if (view3 != null) {
                                                try {
                                                    qg1.d dVar2 = qg1.d.a;
                                                    dVar2.getClass();
                                                    if (dh1.a.b(dVar2)) {
                                                        zEquals = false;
                                                    } else {
                                                        try {
                                                            zEquals = view3.getClass().getName().equals("com.facebook.react.ReactRootView");
                                                        } catch (Throwable th) {
                                                            dh1.a.a(dVar2, th);
                                                            zEquals = false;
                                                        }
                                                    }
                                                    if (zEquals) {
                                                        view = view3;
                                                        break;
                                                    } else {
                                                        Object parent = view3.getParent();
                                                        if (parent instanceof View) {
                                                            view3 = (View) parent;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    dh1.a.a(qg1.d.class, th2);
                                                }
                                            }
                                            view = null;
                                            break;
                                        }
                                        if (view != null && qg1.d.a.l(viewA, view)) {
                                            c(bVar, view2, eventBinding);
                                        } else if (!t.t(viewA.getClass().getName(), "com.facebook.react", false)) {
                                            if (!(viewA instanceof AdapterView)) {
                                                a(bVar, view2, eventBinding);
                                            } else if (viewA instanceof ListView) {
                                                b(bVar, view2, eventBinding);
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                    p0 p0Var = p0.a;
                                    dh1.a.b(e.class);
                                    p pVar = p.a;
                                }
                            }
                        }
                    }
                }
                if (i3 > size) {
                    return;
                }
                i2 = i3;
                i = -1;
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            d();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            d();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (dh1.a.b(this)) {
                return;
            }
            try {
                o oVarB = FetchedAppSettingsManager.b(p.b());
                if (oVarB != null && oVarB.j) {
                    JSONArray jSONArray = oVarB.k;
                    ArrayList arrayList = new ArrayList();
                    if (jSONArray != null) {
                        try {
                            int length = jSONArray.length();
                            if (length > 0) {
                                int i = 0;
                                while (true) {
                                    int i2 = i + 1;
                                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                                    kotlin.jvm.internal.i.e(jSONObject, "array.getJSONObject(i)");
                                    arrayList.add(EventBinding.a.a(jSONObject));
                                    if (i2 >= length) {
                                        break;
                                    } else {
                                        i = i2;
                                    }
                                }
                            }
                        } catch (IllegalArgumentException | JSONException unused) {
                        }
                    }
                    this.b = arrayList;
                    View view = this.a.get();
                    if (view == null) {
                        return;
                    }
                    ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalLayoutListener(this);
                        viewTreeObserver.addOnScrollChangedListener(this);
                    }
                    d();
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        }
    }

    public e() {
        Set<Activity> setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        kotlin.jvm.internal.i.e(setNewSetFromMap, "newSetFromMap(WeakHashMap())");
        this.b = setNewSetFromMap;
        this.c = new LinkedHashSet();
        this.d = new HashSet<>();
        this.e = new HashMap<>();
    }

    @UiThread
    public final void a(@NotNull Activity activity) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (kotlin.jvm.internal.i.a((Object) null, Boolean.TRUE)) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
            }
            this.b.add(activity);
            this.d.clear();
            HashSet<String> hashSet = this.e.get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.d = hashSet;
            }
            if (dh1.a.b(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    b();
                } else {
                    this.a.post(new k(this, 2));
                }
            } catch (Throwable th) {
                dh1.a.a(this, th);
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void b() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            for (Activity activity : this.b) {
                if (activity != null) {
                    this.c.add(new c(com.facebook.appevents.internal.f.b(activity), this.a, this.d, activity.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    @UiThread
    public final void c(@NotNull Activity activity) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            if (kotlin.jvm.internal.i.a((Object) null, Boolean.TRUE)) {
                return;
            }
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            this.b.remove(activity);
            this.c.clear();
            this.e.put(Integer.valueOf(activity.hashCode()), (HashSet) this.d.clone());
            this.d.clear();
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
