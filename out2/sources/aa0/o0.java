package aa0;

import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.service.app.BaseApplication;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nScreenshotUriResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenshotUriResolver.kt\ncom/aliexpress/app/optimize/startup/polymer/ScreenshotUriResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,335:1\n1#2:336\n19652#3,2:337\n*S KotlinDebug\n*F\n+ 1 ScreenshotUriResolver.kt\ncom/aliexpress/app/optimize/startup/polymer/ScreenshotUriResolver\n*L\n299#1:337,2\n*E\n"})
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Application b;
    public static int d;

    @Nullable
    public static volatile q0 g;

    @Nullable
    public static volatile a h;

    @Nullable
    public static volatile a i;

    @NotNull
    public static final o0 a = new o0();

    @NotNull
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static boolean e = true;

    @NotNull
    public static final m0 f = new m0();

    @NotNull
    public static final String[] j = {"_data", "date_added", "_id"};

    @NotNull
    public static final String[] k = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "snap"};

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Uri a;

        @Nullable
        public final String b;
        public final long c;

        public a(@NotNull Uri uri, @Nullable String str, long j) {
            this.a = uri;
            this.b = str;
            this.c = j;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1967546868") ? (String) iSurgeon.surgeon$dispatch("1967546868", new Object[]{this}) : this.b;
        }

        @NotNull
        public final Uri b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1290328252") ? (Uri) iSurgeon.surgeon$dispatch("-1290328252", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-837126972")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-837126972", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c == aVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-653234053")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-653234053", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = str != null ? str.hashCode() : 0;
            long j = this.c;
            return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "930543849")) {
                return (String) iSurgeon.surgeon$dispatch("930543849", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ScreenshotResult(uri=");
            sb.append(this.a);
            sb.append(", path=");
            sb.append(this.b);
            sb.append(", dateAdded=");
            return androidx.appcompat.view.menu.a.b(sb, this.c, ')');
        }
    }

    public static void a(WeakReference weakReference, boolean z, a aVar) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1226800838")) {
            iSurgeon.surgeon$dispatch("-1226800838", new Object[]{weakReference, Boolean.valueOf(z), aVar});
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null) {
            com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", "show skipped: activity reference cleared", new Object[0]);
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed() || (StartupAB.G().q0() && BaseApplication.getTopActivity() != activity)) {
            StringBuilder sb = new StringBuilder("show skipped: finishing=");
            sb.append(activity.isFinishing());
            sb.append(", destroyed=");
            sb.append(activity.isDestroyed());
            sb.append(", stillTop=");
            sb.append(BaseApplication.getTopActivity() == activity);
            com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", sb.toString(), new Object[0]);
            return;
        }
        o0 o0Var = a;
        if (z) {
            if (!o0Var.f()) {
                com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", "show floating panel skipped: experiment disabled after query", new Object[0]);
                return;
            }
            StringBuilder sb2 = new StringBuilder("show floating panel: activity=");
            sb2.append(activity.getClass().getName());
            sb2.append(", hasPath=");
            String strA = aVar.a();
            sb2.append(true ^ (strA == null || strA.length() == 0));
            com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", sb2.toString(), new Object[0]);
            try {
                h0.a.o(activity, aVar.b(), aVar.a());
                obj2 = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", d8.b.a("show floating panel failed: ", th2), new Object[0]);
                return;
            }
            return;
        }
        if (!r0.a().contains(activity.getClass().getName()) || o0Var.f()) {
            return;
        }
        k0 k0Var = k0.a;
        if (k0Var.d(activity)) {
            com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", "suggestion panel already shown for " + activity + ", skip", new Object[0]);
            return;
        }
        try {
            k0Var.g(activity, aVar.b(), aVar.a(), true);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th3) {
            obj = Result.constructor-impl(kotlin.g.a(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            th4.printStackTrace();
        }
    }

    public static void b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20194586")) {
            iSurgeon.surgeon$dispatch("-20194586", new Object[0]);
            return;
        }
        if (d == 0) {
            e = true;
            o0 o0Var = a;
            o0Var.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-149547898")) {
                iSurgeon2.surgeon$dispatch("-149547898", new Object[]{o0Var});
                return;
            }
            Application application = b;
            if (application == null) {
                return;
            }
            q0 q0Var = g;
            if (q0Var != null) {
                try {
                    application.getContentResolver().unregisterContentObserver(q0Var);
                    obj = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                Result.box-impl(obj);
            }
            g = null;
            com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", "ContentObserver unregistered", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x014b A[PHI: r6
      0x014b: PHI (r6v4 android.database.Cursor) = 
      (r6v3 android.database.Cursor)
      (r6v5 android.database.Cursor)
      (r6v5 android.database.Cursor)
      (r6v5 android.database.Cursor)
      (r6v5 android.database.Cursor)
     binds: [B:72:0x018a, B:63:0x0160, B:60:0x0159, B:55:0x0149, B:67:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public static final void c(o0 o0Var, final WeakReference weakReference, final boolean z) {
        Cursor cursor;
        final a aVar;
        Cursor cursorQuery;
        boolean z2 = false;
        o0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801680953")) {
            iSurgeon.surgeon$dispatch("-1801680953", new Object[]{o0Var, weakReference, Boolean.valueOf(z)});
            return;
        }
        Application application = b;
        if (application == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "233601446")) {
            aVar = (a) iSurgeon2.surgeon$dispatch("233601446", new Object[]{o0Var, application, Long.valueOf(jCurrentTimeMillis)});
        } else {
            ?? r9 = 0;
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("android:query-arg-limit", 1);
                        bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
                        bundle.putInt("android:query-arg-sort-direction", 1);
                        ContentResolver contentResolver = application.getContentResolver();
                        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        cursorQuery = contentResolver.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j, bundle, null);
                    } else {
                        cursorQuery = application.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j, null, null, "date_added desc limit 1");
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        try {
                            if (cursor.moveToFirst()) {
                                int columnIndex = cursor.getColumnIndex("_data");
                                String string = columnIndex >= 0 ? cursor.getString(columnIndex) : null;
                                if (string == null || string.length() == 0) {
                                    if (!cursor.isClosed()) {
                                        cursor.close();
                                    }
                                    aVar = null;
                                } else {
                                    String lowerCase = string.toLowerCase(Locale.ROOT);
                                    kotlin.jvm.internal.i.e(lowerCase, "toLowerCase(...)");
                                    String[] strArr = k;
                                    int length = strArr.length;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= length) {
                                            if (!cursor.isClosed()) {
                                                cursor.close();
                                            }
                                            aVar = null;
                                        } else if (kotlin.text.w.u(lowerCase, strArr[i2], z2)) {
                                            long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("date_added"));
                                            long j3 = jCurrentTimeMillis / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
                                            long j4 = j3 - ((long) 2);
                                            if (j2 > ((long) 5) + j3 || j4 > j2) {
                                                com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotUriResolver", "timestamp mismatch: dateAdded=" + j2 + ", capture=" + j3, new Object[0]);
                                                if (!cursor.isClosed()) {
                                                    cursor.close();
                                                }
                                                aVar = null;
                                            } else {
                                                Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cursor.getLong(cursor.getColumnIndexOrThrow("_id")));
                                                kotlin.jvm.internal.i.e(uriWithAppendedId, "withAppendedId(...)");
                                                a aVar2 = new a(uriWithAppendedId, string, j2);
                                                if (!cursor.isClosed()) {
                                                    cursor.close();
                                                }
                                                aVar = aVar2;
                                            }
                                        } else {
                                            i2++;
                                            z2 = false;
                                        }
                                    }
                                }
                            } else {
                                if (cursor != null && !cursor.isClosed()) {
                                    cursor.close();
                                }
                                aVar = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotUriResolver", "query error: " + e, new Object[0]);
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                        }
                    } else {
                        if (cursor != null) {
                            cursor.close();
                        }
                        aVar = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    r9 = application;
                    if (r9 != 0 && !r9.isClosed()) {
                        r9.close();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                if (r9 != 0) {
                    r9.close();
                }
                throw th;
            }
        }
        if (aVar == null) {
            return;
        }
        if (aVar.equals(z ? i : h)) {
            com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", "duplicate onChange, " + aVar + ", skip", new Object[0]);
            return;
        }
        if (z) {
            i = aVar;
        } else {
            h = aVar;
        }
        c.postDelayed(new Runnable() { // from class: aa0.n0
            @Override // java.lang.Runnable
            public final void run() {
                o0.a(weakReference, z, aVar);
            }
        }, 200L);
    }

    public static final boolean d(o0 o0Var) {
        Object obj;
        boolean z = true;
        o0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445259815")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-445259815", new Object[]{o0Var})).booleanValue();
        }
        try {
            za0.i iVar = (za0.i) za0.k.d(za0.i.class);
            if (iVar != null && !iVar.b()) {
                z = false;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotUriResolver", d8.b.a("get login status error: ", th2), new Object[0]);
            th2.printStackTrace();
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotUriResolver", "isLogined false, do nothing", new Object[0]);
        }
        return zBooleanValue;
    }

    public final void e(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186021327")) {
            iSurgeon.surgeon$dispatch("-1186021327", new Object[]{this, application});
        } else {
            b = application;
            com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotUriResolver", "init: enabled=", new Object[0]);
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1432007147") ? ((Boolean) iSurgeon.surgeon$dispatch("-1432007147", new Object[]{this})).booleanValue() : StartupAB.G().q0();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274835362")) {
            iSurgeon.surgeon$dispatch("1274835362", new Object[]{this});
            return;
        }
        int i2 = d;
        if (i2 == 0) {
            return;
        }
        d = i2 - 1;
        com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", "onActivityPaused: resumedCounter=" + d, new Object[0]);
        if (d == 0) {
            c.postDelayed(f, 700L);
        }
    }

    public final void h() {
        boolean zBooleanValue;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353408899")) {
            iSurgeon.surgeon$dispatch("353408899", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-359629665")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-359629665", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = StartupAB.G().q0() || StartupAB.G().T();
        }
        if (zBooleanValue) {
            d++;
            com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotUriResolver", "onActivityResumed: resumedCounter=" + d + ", pauseSent=" + e, new Object[0]);
            if (d == 1) {
                if (!e) {
                    c.removeCallbacks(f);
                    return;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1669810996")) {
                    iSurgeon3.surgeon$dispatch("1669810996", new Object[]{this});
                } else {
                    Application application = b;
                    StringBuilder sb = new StringBuilder("startObserver: appAvailable=");
                    sb.append(application != null);
                    sb.append(", observerRegistered=");
                    sb.append(g != null);
                    sb.append(", floatingPanel=");
                    sb.append(f());
                    com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", sb.toString(), new Object[0]);
                    if (application == null) {
                        com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", "startObserver skipped: application is null", new Object[0]);
                    } else {
                        String str = Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE";
                        boolean z = ContextCompat.a(application, str) == 0;
                        com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", "startObserver: permission=" + str + ", granted=" + z, new Object[0]);
                        if (!z) {
                            com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", "startObserver skipped: media permission denied", new Object[0]);
                        } else if (g != null) {
                            com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", "startObserver skipped: observer already registered", new Object[0]);
                        } else {
                            q0 q0Var = new q0(c);
                            try {
                                application.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, q0Var);
                                g = q0Var;
                                com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotUriResolver", "ContentObserver registered", new Object[0]);
                                obj = Result.constructor-impl(kotlin.l.a);
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(kotlin.g.a(th));
                            }
                            Throwable th2 = Result.exceptionOrNull-impl(obj);
                            if (th2 != null) {
                                com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotUriResolver", d8.b.a("registerContentObserver failed: ", th2), new Object[0]);
                            }
                        }
                    }
                }
                e = false;
            }
        }
    }
}
