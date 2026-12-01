package og1;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.annotation.UiThread;
import com.alibaba.global.payment.ui.widgets.v1;
import com.facebook.appevents.internal.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.t;
import kotlin.text.w;
import ng1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements ViewTreeObserver.OnGlobalFocusChangeListener {

    @NotNull
    public static final HashMap e = new HashMap();

    @NotNull
    public final WeakReference<Activity> c;

    @NotNull
    public final LinkedHashSet a = new LinkedHashSet();

    @NotNull
    public final Handler b = new Handler(Looper.getMainLooper());

    @NotNull
    public final AtomicBoolean d = new AtomicBoolean(false);

    public static final class a {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:21:0x0050  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void a(String str, String str2, HashMap map) {
            HashMap map2 = e.e;
            switch (str.hashCode()) {
                case 3585:
                    if (str.equals("r3")) {
                        str2 = (t.t(str2, "m", false) || t.t(str2, "b", false) || t.t(str2, "ge", false)) ? "m" : "f";
                    }
                    map.put(str, str2);
                    return;
                case 3586:
                    if (str.equals("r4")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    map.put(str, str2);
                    return;
                case 3587:
                    if (str.equals("r5")) {
                        str2 = new Regex("[^a-z]+").replace(str2, "");
                    }
                    map.put(str, str2);
                    return;
                case 3588:
                    if (str.equals("r6") && w.u(str2, "-", false)) {
                        Object[] array = new Regex("-").split(str2, 0).toArray(new String[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        str2 = ((String[]) array)[0];
                    }
                    map.put(str, str2);
                    return;
                default:
                    map.put(str, str2);
                    return;
            }
        }

        @JvmStatic
        @UiThread
        public static void b(@NotNull Activity activity) {
            int iHashCode = activity.hashCode();
            HashMap map = null;
            if (!dh1.a.b(e.class)) {
                try {
                    map = e.e;
                } catch (Throwable th) {
                    dh1.a.a(e.class, th);
                }
            }
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object eVar = map.get(numValueOf);
            if (eVar == null) {
                eVar = new e(activity);
                map.put(numValueOf, eVar);
            }
            e eVar2 = (e) eVar;
            if (dh1.a.b(e.class)) {
                return;
            }
            try {
                if (dh1.a.b(eVar2)) {
                    return;
                }
                try {
                    if (eVar2.d.getAndSet(true)) {
                        return;
                    }
                    int i = f.a;
                    View viewB = f.b(eVar2.c.get());
                    if (viewB == null) {
                        return;
                    }
                    ViewTreeObserver viewTreeObserver = viewB.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalFocusChangeListener(eVar2);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    dh1.a.a(eVar2, th2);
                    return;
                }
                dh1.a.a(e.class, th);
            } catch (Throwable th3) {
                dh1.a.a(e.class, th3);
            }
        }
    }

    public e(Activity activity) {
        this.c = new WeakReference<>(activity);
    }

    /* JADX INFO: Removed unreachable split cross block B:23:0x0031 */
    public final void a(View view) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            Runnable v1Var = new v1(view, this, 1);
            if (!dh1.a.b(this)) {
                try {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        v1Var.run();
                    } else {
                        this.b.post(v1Var);
                    }
                } catch (Throwable th) {
                    dh1.a.a(this, th);
                }
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void b(View view) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            String string = ((EditText) view).getText().toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            String string2 = w.X(string).toString();
            if (string2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string2.toLowerCase();
            i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (lowerCase.length() == 0) {
                return;
            }
            LinkedHashSet linkedHashSet = this.a;
            if (!linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                linkedHashSet.add(lowerCase);
                HashMap map = new HashMap();
                ArrayList arrayListA = c.a(view);
                CopyOnWriteArraySet copyOnWriteArraySet = d.d;
                ArrayList arrayList = null;
                for (d dVar : new HashSet(d.a())) {
                    String strReplace = "r2".equals(dVar.c()) ? new Regex("[^\\d.]").replace(lowerCase, "") : lowerCase;
                    boolean zB = dh1.a.b(dVar);
                    String str = dVar.b;
                    if ((zB ? null : str).length() > 0) {
                        c cVar = c.a;
                        if (dh1.a.b(dVar)) {
                            str = null;
                        }
                        boolean zMatches = false;
                        if (!dh1.a.b(c.class)) {
                            try {
                                i.f(strReplace, "text");
                                i.f(str, "rule");
                                zMatches = new Regex(str).matches(strReplace);
                            } catch (Throwable th) {
                                dh1.a.a(c.class, th);
                            }
                        }
                        if (!zMatches) {
                        }
                    }
                    c cVar2 = c.a;
                    if (c.c(arrayListA, dVar.b())) {
                        a.a(dVar.c(), strReplace, map);
                    } else {
                        if (arrayList == null) {
                            if (dh1.a.b(c.class)) {
                                arrayList = null;
                            } else {
                                try {
                                    arrayList = new ArrayList();
                                    ViewGroup viewGroupH = qg1.d.h(view);
                                    if (viewGroupH != null) {
                                        for (View view2 : qg1.d.a(viewGroupH)) {
                                            if (view != view2) {
                                                arrayList.addAll(c.a.b(view2));
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    dh1.a.a(c.class, th2);
                                    arrayList = null;
                                }
                            }
                        }
                        if (c.c(arrayList, dVar.b())) {
                            a.a(dVar.c(), strReplace, map);
                        }
                    }
                }
                r.a.a(map);
            }
        } catch (Throwable th3) {
            dh1.a.a(this, th3);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(@Nullable View view, @Nullable View view2) {
        if (dh1.a.b(this)) {
            return;
        }
        if (view != null) {
            try {
                a(view);
            } catch (Throwable th) {
                dh1.a.a(this, th);
                return;
            }
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
