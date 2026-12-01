package pp;

import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.config.EnvConfig;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.webview.service.IWebviewService;
import com.aliexpress.module.windvane.service.IWindvaneService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public final boolean a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647052661")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1647052661", new Object[]{this, uri})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, AHEWrapperView.DATA);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "947237596")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("947237596", new Object[]{this, uri})).booleanValue();
        }
        String queryParameter = uri.getQueryParameter("_forceUseSystemWebView");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        return TextUtils.equals(queryParameter, "true");
    }

    public final void b() {
        Object obj;
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731201616")) {
            iSurgeon.surgeon$dispatch("731201616", new Object[]{this});
            return;
        }
        if (b.compareAndSet(false, true)) {
            try {
                EnvConfig envConfigH = ((za0.g) za0.k.d(za0.g.class)).h();
                com.aliexpress.adc.utils.l.b bVarF = new com.aliexpress.adc.utils.l.b().f("ucLoadUtil");
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                if (envConfigH != null && g0.b(baseInitApplication) && !x.e.a) {
                    com.alibaba.droid.ripper.c.getServiceInstance(IWindvaneService.class).initWindVane(baseInitApplication, envConfigH);
                    if (bVarF != null) {
                        bVarF.g("initWindVane");
                    }
                }
                IWebviewService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IWebviewService.class);
                if (serviceInstance != null) {
                    serviceInstance.initUCLib();
                }
                if (bVarF != null) {
                    bVarF.g("initUcLib");
                }
                if (bVarF != null) {
                    bVarF.d();
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c("UCLoadUtils", String.valueOf(th2), new Object[0]);
            }
        }
    }
}
