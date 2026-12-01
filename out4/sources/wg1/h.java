package wg1;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.p0;
import com.facebook.p;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import ng1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class h implements View.OnClickListener {

    @NotNull
    public static final HashSet e = new HashSet();

    @Nullable
    public final View.OnClickListener a;

    @NotNull
    public final WeakReference<View> b;

    @NotNull
    public final WeakReference<View> c;

    @NotNull
    public final String d;

    public static final class a {
        public static final boolean a(String str, String str2) {
            HashSet hashSet = h.e;
            b bVar = b.a;
            String str3 = null;
            if (!dh1.a.b(b.class)) {
                try {
                    LinkedHashMap linkedHashMap = b.b;
                    if (linkedHashMap.containsKey(str)) {
                        str3 = (String) linkedHashMap.get(str);
                    }
                } catch (Throwable th) {
                    dh1.a.a(b.class, th);
                }
            }
            if (str3 == null) {
                return false;
            }
            if (!str3.equals("other")) {
                p0.K(new a9.b(str3, str2, 7));
            }
            return true;
        }

        @JvmStatic
        public static void b(@NotNull View view, @NotNull View view2, @NotNull String str) {
            HashSet hashSet;
            Field declaredField;
            Field declaredField2;
            Object obj;
            i.f(view, "hostView");
            int iHashCode = view.hashCode();
            HashSet hashSet2 = h.e;
            HashSet hashSet3 = null;
            if (dh1.a.b(h.class)) {
                hashSet = null;
            } else {
                try {
                    hashSet = h.e;
                } catch (Throwable th) {
                    dh1.a.a(h.class, th);
                    hashSet = null;
                }
            }
            if (hashSet.contains(Integer.valueOf(iHashCode))) {
                return;
            }
            qg1.d dVar = qg1.d.a;
            h hVar = new h(view, view2, str);
            if (!dh1.a.b(qg1.d.class)) {
                try {
                    try {
                        declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                        try {
                            declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                        } catch (ClassNotFoundException | NoSuchFieldException unused) {
                            declaredField2 = null;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                        declaredField = null;
                    }
                    if (declaredField == null || declaredField2 == null) {
                        view.setOnClickListener(hVar);
                    } else {
                        declaredField.setAccessible(true);
                        declaredField2.setAccessible(true);
                        try {
                            declaredField.setAccessible(true);
                            obj = declaredField.get(view);
                        } catch (IllegalAccessException unused3) {
                            obj = null;
                        }
                        if (obj == null) {
                            view.setOnClickListener(hVar);
                        } else {
                            declaredField2.set(obj, hVar);
                        }
                    }
                } catch (Exception unused4) {
                } catch (Throwable th2) {
                    dh1.a.a(qg1.d.class, th2);
                }
            }
            if (!dh1.a.b(h.class)) {
                try {
                    hashSet3 = h.e;
                } catch (Throwable th3) {
                    dh1.a.a(h.class, th3);
                }
            }
            hashSet3.add(Integer.valueOf(iHashCode));
        }

        public static void c(String str, String str2, float[] fArr) throws Throwable {
            boolean zContains;
            boolean zContains2;
            e eVar = e.a;
            if (dh1.a.b(e.class)) {
                zContains = false;
            } else {
                try {
                    i.f(str, "event");
                    zContains = e.c.contains(str);
                } catch (Throwable th) {
                    dh1.a.a(e.class, th);
                    zContains = false;
                }
            }
            if (zContains) {
                l lVar = new l(p.a(), (String) null);
                if (dh1.a.b(lVar)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("_is_suggested_event", "1");
                    bundle.putString("_button_text", str2);
                    lVar.d(str, bundle);
                    return;
                } catch (Throwable th2) {
                    dh1.a.a(lVar, th2);
                    return;
                }
            }
            e eVar2 = e.a;
            if (dh1.a.b(e.class)) {
                zContains2 = false;
            } else {
                try {
                    i.f(str, "event");
                    zContains2 = e.d.contains(str);
                } catch (Throwable th3) {
                    dh1.a.a(e.class, th3);
                    zContains2 = false;
                }
            }
            if (zContains2) {
                Bundle bundle2 = new Bundle();
                try {
                    bundle2.putString("event_name", str);
                    JSONObject jSONObject = new JSONObject();
                    StringBuilder sb = new StringBuilder();
                    int length = fArr.length;
                    int i = 0;
                    while (i < length) {
                        float f = fArr[i];
                        i++;
                        sb.append(f);
                        sb.append(Constants.Symbol.COMMA);
                    }
                    jSONObject.put("dense", sb.toString());
                    jSONObject.put("button_text", str2);
                    bundle2.putString("metadata", jSONObject.toString());
                    String str3 = GraphRequest.j;
                    GraphRequest graphRequestH = GraphRequest.c.h(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{p.b()}, 1)), null, null);
                    graphRequestH.d = bundle2;
                    graphRequestH.c();
                } catch (JSONException unused) {
                }
            }
        }
    }

    public h(View view, View view2, String str) {
        this.a = qg1.d.e(view);
        this.b = new WeakReference<>(view2);
        this.c = new WeakReference<>(view);
        String lowerCase = str.toLowerCase();
        i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
        this.d = t.p(lowerCase, "activity", "");
    }

    public final void a() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            View view = this.b.get();
            View view2 = this.c.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                final String strD = c.d(view2);
                final String strB = b.b(view2, strD);
                if (strB != null && !a.a(strB, strD)) {
                    final JSONObject jSONObject = new JSONObject();
                    jSONObject.put(AKPopConfig.ATTACH_MODE_VIEW, c.b(view, view2));
                    jSONObject.put("screenname", this.d);
                    if (dh1.a.b(this)) {
                        return;
                    }
                    try {
                        p0.K(new Runnable() { // from class: wg1.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                JSONObject jSONObject2 = jSONObject;
                                String str = strD;
                                h hVar = this;
                                String str2 = strB;
                                if (dh1.a.b(h.class)) {
                                    return;
                                }
                                try {
                                    i.f(str, "$buttonText");
                                    i.f(hVar, "this$0");
                                    try {
                                        p0 p0Var = p0.a;
                                        String strM = p0.m(p.a());
                                        if (strM == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                        }
                                        String lowerCase = strM.toLowerCase();
                                        i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
                                        float[] fArrA = a.a(lowerCase, jSONObject2);
                                        String strC = a.c(str, hVar.d, lowerCase);
                                        if (fArrA == null) {
                                            return;
                                        }
                                        ModelManager modelManager = ModelManager.a;
                                        String[] strArrF = ModelManager.f(ModelManager.Task.MTML_APP_EVENT_PREDICTION, new float[][]{fArrA}, new String[]{strC});
                                        if (strArrF == null) {
                                            return;
                                        }
                                        String str3 = strArrF[0];
                                        b.a(str2, str3);
                                        if (i.a(str3, "other")) {
                                            return;
                                        }
                                        HashSet hashSet = h.e;
                                        h.a.c(str3, str, fArrA);
                                    } catch (Exception unused) {
                                    }
                                } catch (Throwable th) {
                                    dh1.a.a(h.class, th);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        dh1.a.a(this, th);
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
            View.OnClickListener onClickListener = this.a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            a();
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
