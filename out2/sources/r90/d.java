package r90;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitRemoteLaunchConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public final void a(@NotNull Application application, @NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557146434")) {
            iSurgeon.surgeon$dispatch("557146434", new Object[]{this, application, str});
            return;
        }
        i.f(application, "context");
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            if (!"com.alibaba.aliexpresshd".equals(str) && !t.t(str, "com.alibaba.aliexpresshd:wml", false)) {
                try {
                    x.b.a(str);
                } catch (Throwable unused) {
                }
            }
            d dVar = a;
            if (dVar.b(application)) {
                if ("com.alibaba.aliexpresshd".equals(str)) {
                    dVar.c(application, InitSecurityBridge.BLANK_STRING);
                } else {
                    dVar.c(application, "_".concat(str));
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            String.valueOf(th2);
        }
    }

    public final boolean b(Application application) {
        Object obj;
        boolean zEquals = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048489837")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1048489837", new Object[]{this, application})).booleanValue();
        }
        try {
            SharedPreferences sharedPreferences = application.getSharedPreferences(InitRemoteLaunchConfig.SP_NS_REMOTE_LAUNCH_CONFIG, 0);
            zEquals = "true".equals(sharedPreferences != null ? sharedPreferences.getString("fixWebview", "true") : null);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            String.valueOf(th2);
        }
        return zEquals;
    }

    @TargetApi(28)
    public final void c(Application application, String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557663752")) {
            iSurgeon.surgeon$dispatch("1557663752", new Object[]{this, application, str});
            return;
        }
        File file = new File(application.getDataDir().getAbsolutePath() + "/app_webview" + str + "/webview_data.lock");
        if (file.exists()) {
            try {
                FileLock fileLockTryLock = new RandomAccessFile(file, "rw").getChannel().tryLock();
                i.e(fileLockTryLock, "tryLock(...)");
                fileLockTryLock.close();
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.printStackTrace();
                boolean zDelete = file.exists() ? file.delete() : false;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "343876681")) {
                    iSurgeon2.surgeon$dispatch("343876681", new Object[]{a, file, Boolean.valueOf(zDelete)});
                    return;
                }
                if (zDelete) {
                    try {
                        if (file.exists()) {
                            return;
                        }
                        file.createNewFile();
                    } catch (Throwable th3) {
                        String.valueOf(th3);
                    }
                }
            }
        }
    }
}
