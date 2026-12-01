package n8;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import com.ahe.jscore.sdk.util.ScreenUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/config/ConfigManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,83:1\n23#2,5:84\n*S KotlinDebug\n*F\n+ 1 ConfigManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/config/ConfigManager\n*L\n46#1:84,5\n*E\n"})
public final class a implements ComponentCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f14870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static final AEApp f14871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f14872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f14873d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f14874e = -1;

    static {
        a aVar = new a();
        f14870a = aVar;
        try {
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            f14871b = aEApp;
            if (aEApp != null) {
                aEApp.registerComponentCallbacks(aVar);
            }
            f14872c = true;
        } catch (Exception unused) {
            tb.a.f16105a.a();
        }
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892926127")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1892926127", new Object[]{this})).intValue();
        }
        if (!ya.a.f17282a.a() || !f14872c || f14874e == -1) {
            f.a aVar = f.a;
            AEApp aEApp = f14871b;
            if (aEApp == null) {
                aEApp = com.aidc.immortal.a.f6247a;
            }
            i.e(aEApp, "appContext ?: ApplicationContext.getContext()");
            f14874e = aVar.a(aEApp, 6.0f);
        }
        return f14874e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246250271")) {
            return ((Integer) iSurgeon.surgeon$dispatch("246250271", new Object[]{this})).intValue();
        }
        if (!ya.a.f17282a.a() || !f14872c || f14873d == -1) {
            AEApp aEApp = f14871b;
            if (aEApp == null) {
                aEApp = com.aidc.immortal.a.f6247a;
            }
            f14873d = ScreenUtil.getScreenWidth(aEApp);
        }
        return f14873d;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1638689117")) {
            iSurgeon.surgeon$dispatch("1638689117", new Object[]{this, configuration});
            return;
        }
        i.f(configuration, "newConfig");
        f14873d = -1;
        f14874e = -1;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193944188")) {
            iSurgeon.surgeon$dispatch("-193944188", new Object[]{this});
        }
    }
}
