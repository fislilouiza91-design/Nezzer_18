package pg1;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.aliexpress.android.globalhouyiadapter.j;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.internal.d0;
import com.facebook.p;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    @NotNull
    public static final String e;

    @NotNull
    public final WeakReference<Activity> b;

    @Nullable
    public Timer c;

    @Nullable
    public String d = null;

    @NotNull
    public final Handler a = new Handler(Looper.getMainLooper());

    public static final class a {
        @JvmStatic
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Nullable
        public static GraphRequest a(@Nullable String str, @Nullable AccessToken accessToken, @Nullable String str2) {
            String str3;
            String str4 = GraphRequest.j;
            GraphRequest graphRequestH = GraphRequest.c.h(accessToken, String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{str2}, 1)), null, null);
            Bundle bundle = graphRequestH.d;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("tree", str);
            int i = com.facebook.appevents.internal.f.a;
            Context contextA = p.a();
            try {
                str3 = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0).versionName;
                kotlin.jvm.internal.i.e(str3, "{\n      val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)\n      packageInfo.versionName\n    }");
            } catch (PackageManager.NameNotFoundException unused) {
                str3 = "";
            }
            bundle.putString("app_version", str3);
            bundle.putString("platform", "android");
            bundle.putString("request_type", "app_indexing");
            bundle.putString("device_session_id", d.a());
            graphRequestH.d = bundle;
            graphRequestH.j(new g());
            return graphRequestH;
        }
    }

    public static final class b implements Callable<String> {

        @NotNull
        public final WeakReference<View> a;

        public b(@NotNull View view) {
            this.a = new WeakReference<>(view);
        }

        @Override // java.util.concurrent.Callable
        public final String call() {
            View view = this.a.get();
            if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                return "";
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            kotlin.jvm.internal.i.e(strEncodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
            return strEncodeToString;
        }
    }

    public static final class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            WeakReference<Activity> weakReference;
            try {
                boolean zB = dh1.a.b(h.class);
                Handler handler = null;
                h hVar = h.this;
                if (zB) {
                    weakReference = null;
                } else {
                    try {
                        weakReference = hVar.b;
                    } catch (Throwable th) {
                        dh1.a.a(h.class, th);
                        weakReference = null;
                    }
                }
                Activity activity = weakReference.get();
                View viewB = com.facebook.appevents.internal.f.b(activity);
                if (activity != null && viewB != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    d dVar = d.a;
                    boolean z = false;
                    if (!dh1.a.b(d.class)) {
                        try {
                            z = d.g.get();
                        } catch (Throwable th2) {
                            dh1.a.a(d.class, th2);
                        }
                    }
                    if (z) {
                        String str = "";
                        if (kotlin.jvm.internal.i.a((Object) null, Boolean.TRUE)) {
                            qg1.c.a("CaptureViewHierarchy", "");
                            return;
                        }
                        FutureTask futureTask = new FutureTask(new b(viewB));
                        if (!dh1.a.b(h.class)) {
                            try {
                                handler = hVar.a;
                            } catch (Throwable th3) {
                                dh1.a.a(h.class, th3);
                            }
                        }
                        handler.post(futureTask);
                        try {
                            str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                        } catch (Exception unused) {
                            h.a();
                        }
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("screenname", simpleName);
                            jSONObject.put("screenshot", str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(qg1.d.c(viewB));
                            jSONObject.put(AKPopConfig.ATTACH_MODE_VIEW, jSONArray);
                        } catch (JSONException unused2) {
                            h.a();
                        }
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.i.e(string, "viewTree.toString()");
                        if (dh1.a.b(h.class)) {
                            return;
                        }
                        try {
                            hVar.getClass();
                            if (dh1.a.b(hVar)) {
                                return;
                            }
                            try {
                                p.d().execute(new j(string, hVar));
                            } catch (Throwable th4) {
                                dh1.a.a(hVar, th4);
                            }
                        } catch (Throwable th5) {
                            dh1.a.a(h.class, th5);
                        }
                    }
                }
            } catch (Exception unused3) {
                h.a();
            }
        }
    }

    static {
        String canonicalName = h.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        e = canonicalName;
    }

    public h(@NotNull Activity activity) {
        this.b = new WeakReference<>(activity);
    }

    public static final /* synthetic */ String a() {
        if (dh1.a.b(h.class)) {
            return null;
        }
        try {
            return e;
        } catch (Throwable th) {
            dh1.a.a(h.class, th);
            return null;
        }
    }

    public final void b(@Nullable GraphRequest graphRequest, @Nullable String str) {
        if (dh1.a.b(this) || graphRequest == null) {
            return;
        }
        try {
            GraphResponse graphResponseC = graphRequest.c();
            try {
                JSONObject jSONObject = graphResponseC.b;
                if (jSONObject == null) {
                    kotlin.jvm.internal.i.l(graphResponseC.c, "Error sending UI component tree to Facebook: ");
                    return;
                }
                if ("true".equals(jSONObject.optString("success"))) {
                    d0.a aVar = d0.d;
                    d0.a.a(LoggingBehavior.APP_EVENTS, e, "Successfully send UI component tree to server");
                    this.d = str;
                }
                if (jSONObject.has("is_app_indexing_enabled")) {
                    boolean z = jSONObject.getBoolean("is_app_indexing_enabled");
                    d dVar = d.a;
                    if (dh1.a.b(d.class)) {
                        return;
                    }
                    try {
                        d.g.set(z);
                    } catch (Throwable th) {
                        dh1.a.a(d.class, th);
                    }
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            dh1.a.a(this, th2);
        }
    }

    public final void c() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            try {
                p.d().execute(new com.aliexpress.component.ahe.view.c(this, new c(), 3));
            } catch (RejectedExecutionException unused) {
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
