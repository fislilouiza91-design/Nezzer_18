package js0;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpresshd.home.manager.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.util.OssImageUrlStrategy;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f57177a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Handler f57178b = new Handler(Looper.getMainLooper());

    @NotNull
    public final String a(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227946525")) {
            return (String) iSurgeon.surgeon$dispatch("-227946525", new Object[]{this, activity});
        }
        return activity.getClass().getName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + activity.hashCode();
    }

    public final void b(@NotNull q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020291144")) {
            iSurgeon.surgeon$dispatch("1020291144", new Object[]{this, qVar});
        } else if (i.a(Looper.myLooper(), Looper.getMainLooper())) {
            qVar.run();
        } else {
            f57178b.post(qVar);
        }
    }
}
