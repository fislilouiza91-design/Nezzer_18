package v90;

import android.os.Build;
import android.os.Handler;
import com.aidc.immortal.i;
import com.aidc.immortal.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    public static void a(BaseInitApplication baseInitApplication) {
        boolean zCanRead = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711255522")) {
            iSurgeon.surgeon$dispatch("711255522", new Object[]{baseInitApplication});
            return;
        }
        if (baseInitApplication != null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(baseInitApplication.getFilesDir().getAbsolutePath());
                String str = File.separator;
                sb.append(str);
                sb.append("..");
                sb.append(str);
                sb.append("..");
                zCanRead = new File(sb.toString()).canRead();
            } catch (Throwable unused) {
            }
            if (!zCanRead && Build.VERSION.SDK_INT >= 26) {
                i.c(new l(baseInitApplication));
            }
        }
    }

    public final void b(@NotNull BaseInitApplication baseInitApplication, @NotNull Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061380331")) {
            iSurgeon.surgeon$dispatch("1061380331", new Object[]{this, baseInitApplication, handler});
            return;
        }
        kotlin.jvm.internal.i.f(baseInitApplication, "context");
        kotlin.jvm.internal.i.f(handler, "mainHandler");
        handler.postDelayed(new com.aliexpress.module.placeorder.biz.ui.a(baseInitApplication, 2), 8000L);
    }
}
