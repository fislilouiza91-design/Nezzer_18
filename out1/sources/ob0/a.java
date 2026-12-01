package ob0;

import android.content.Context;
import android.content.pm.PackageManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f15057b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f15056a = new AtomicBoolean(false);

    public static void b(a aVar, Context context) throws PackageManager.NameNotFoundException {
        AtomicBoolean atomicBoolean = f15056a;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692367781")) {
            iSurgeon.surgeon$dispatch("-692367781", new Object[]{aVar, context, false});
            return;
        }
        i.f(context, "context");
        if (atomicBoolean.get()) {
            return;
        }
        if (!UgcAdapterServiceFinder.INSTANCE.isUgcModuleInstalled()) {
            System.err.println("InitAliyunVideoSDKSo, isUgcModuleInstalled false, just return");
            return;
        }
        Context contextCreatePackageContext = context.createPackageContext(context.getPackageName(), 0);
        System.out.println((Object) ("InitAliyunVideoSDKSo, init, newContext: " + contextCreatePackageContext + ", async: false"));
        if (contextCreatePackageContext != null) {
            aVar.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1526903826")) {
                iSurgeon2.surgeon$dispatch("1526903826", new Object[]{aVar, contextCreatePackageContext});
                return;
            }
            if (atomicBoolean.get()) {
                return;
            }
            try {
                aVar.c(contextCreatePackageContext);
                atomicBoolean.compareAndSet(false, true);
            } catch (Throwable th2) {
                System.err.println("InitAliyunVideoSDKSo, loadLibraryImpl error, " + th2);
            }
            System.out.println((Object) ("InitAliyunVideoSDKSo, loadLibraryImpl result: " + atomicBoolean.get()));
        }
    }

    @JvmOverloads
    public final void a(@NotNull AEApp aEApp) throws PackageManager.NameNotFoundException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823451239")) {
            iSurgeon.surgeon$dispatch("-1823451239", new Object[]{this, aEApp});
        } else {
            b(this, aEApp);
        }
    }

    public final void c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370718930")) {
            iSurgeon.surgeon$dispatch("1370718930", new Object[]{this, context});
            return;
        }
        com.google.android.play.core.splitinstall.a.b(context);
        com.google.android.play.core.splitinstall.a.a(context, "alivcffmpeg");
        com.google.android.play.core.splitinstall.a.a(context, "saasCorePlayer");
        com.google.android.play.core.splitinstall.a.a(context, "saasDownloader");
        com.google.android.play.core.splitinstall.a.a(context, "RtsSDK");
        com.google.android.play.core.splitinstall.a.a(context, "cicada_plugin_artcSource");
    }
}
