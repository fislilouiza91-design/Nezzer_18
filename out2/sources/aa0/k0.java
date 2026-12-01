package aa0;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.annotation.MainThread;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.polymer.suggestion.ScreenshotSuggestionViewContainer;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nScreenshotSuggestionPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenshotSuggestionPanel.kt\ncom/aliexpress/app/optimize/startup/polymer/ScreenshotSuggestionPanel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
public final class k0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k0 a = new k0();

    @NotNull
    public static final Handler b = new Handler(Looper.getMainLooper());

    public static void a(WeakReference weakReference) {
        Object obj;
        k0 k0Var = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757379488")) {
            iSurgeon.surgeon$dispatch("-757379488", new Object[]{weakReference});
            return;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            obj = Result.constructor-impl(k0Var.c(activity));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        ScreenshotSuggestionViewContainer screenshotSuggestionViewContainer = (ScreenshotSuggestionViewContainer) obj;
        com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotSuggestionPanel", "remove container after 2s: " + screenshotSuggestionViewContainer, new Object[0]);
        if (screenshotSuggestionViewContainer != null) {
            k0Var.e(screenshotSuggestionViewContainer);
        }
    }

    public static final void b(View view) {
        k0 k0Var = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408430994")) {
            iSurgeon.surgeon$dispatch("408430994", new Object[]{k0Var, view});
        } else {
            b.removeCallbacksAndMessages(null);
            k0Var.e(view);
        }
    }

    public final ScreenshotSuggestionViewContainer c(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75416070")) {
            return (ScreenshotSuggestionViewContainer) iSurgeon.surgeon$dispatch("75416070", new Object[]{this, activity});
        }
        View viewFindViewById = activity.getWindow().findViewById(2131365791);
        if (viewFindViewById instanceof ScreenshotSuggestionViewContainer) {
            return (ScreenshotSuggestionViewContainer) viewFindViewById;
        }
        return null;
    }

    @MainThread
    public final boolean d(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115511881")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2115511881", new Object[]{this, activity})).booleanValue();
        }
        return c(activity) != null;
    }

    public final void e(View view) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744350351")) {
            iSurgeon.surgeon$dispatch("-744350351", new Object[]{this, view});
            return;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void f(Uri uri, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273240597")) {
            iSurgeon.surgeon$dispatch("-1273240597", new Object[]{this, uri, str});
            return;
        }
        Intent intent = new Intent("ACTION_AE_DETECT_USER_SCREENSHOT_CLICK_SHARE");
        if (uri != null) {
            intent.putExtra("screenshot_uri", uri);
        }
        if (str != null) {
            intent.putExtra("screenshot_path", str);
        }
        l2.a.b(com.aidc.immortal.a.a).d(intent);
        ke.i.D("AEScreenshotPage", "ae_detect_user_screenshot_click_share");
        com.aliexpress.module.launcher.monitor.util.a.b("ScreenshotSuggestionPanel", "share broadcast sent, uri=" + uri + ", path=" + str, new Object[0]);
    }

    @MainThread
    public final void g(@NotNull Activity activity, @Nullable Uri uri, @Nullable String str, boolean z) {
        Object obj;
        String str2;
        ScreenshotSuggestionViewContainer screenshotSuggestionViewContainer;
        UTTracker defaultTracker;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347445112")) {
            iSurgeon.surgeon$dispatch("-347445112", new Object[]{this, activity, uri, str, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2065444497")) {
            screenshotSuggestionViewContainer = (ScreenshotSuggestionViewContainer) iSurgeon2.surgeon$dispatch("-2065444497", new Object[]{this, activity, uri, str, Boolean.valueOf(z)});
        } else {
            ScreenshotSuggestionViewContainer screenshotSuggestionViewContainerC = c(activity);
            if (screenshotSuggestionViewContainerC != null) {
                com.aliexpress.module.launcher.monitor.util.a.c("ScreenshotSuggestionPanel", "findContainer, remove exist container: " + screenshotSuggestionViewContainerC, new Object[0]);
                e(screenshotSuggestionViewContainerC);
            }
            ScreenshotSuggestionViewContainer screenshotSuggestionViewContainer2 = new ScreenshotSuggestionViewContainer(activity);
            try {
                UTAnalytics uTAnalytics = UTAnalytics.getInstance();
                obj = Result.constructor-impl((uTAnalytics == null || (defaultTracker = uTAnalytics.getDefaultTracker()) == null) ? null : defaultTracker.getPageAllProperties(activity));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Map map = (Map) obj;
            if (map == null || (str2 = (String) map.get("spm-cnt")) == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            String str3 = str2;
            boolean zContains = r0.a().contains(activity.getClass().getName());
            screenshotSuggestionViewContainer2.initUi(zContains && !z, new j0(screenshotSuggestionViewContainer2, uri, str, str3, activity));
            screenshotSuggestionViewContainer2.setId(2131365791);
            screenshotSuggestionViewContainer2.setVisibility(0);
            activity.getWindow().addContentView(screenshotSuggestionViewContainer2, new LinearLayout.LayoutParams(-1, -1));
            screenshotSuggestionViewContainer2.bringToFront();
            if (z && zContains) {
                f(uri, str);
            }
            screenshotSuggestionViewContainer = screenshotSuggestionViewContainer2;
        }
        com.aliexpress.module.launcher.monitor.util.a.d("ScreenshotSuggestionPanel", "show, container: " + screenshotSuggestionViewContainer, new Object[0]);
        ke.i.g("ae_detect_user_screenshot_exposure", new LinkedHashMap());
        Handler handler = b;
        handler.removeCallbacksAndMessages(null);
        final WeakReference weakReference = new WeakReference(activity);
        handler.postDelayed(new Runnable() { // from class: aa0.i0
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        k0.a((WeakReference) weakReference);
                        break;
                    default:
                        MainActivity.registerHomeTabCmd.1.b((MainActivity) weakReference);
                        break;
                }
            }
        }, 2000L);
    }
}
