package f50;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final boolean a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873774730")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-873774730", new Object[]{this})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(i.a(AEGlobalExperimentSDK.a.A("enable_new_searchbar"), "true") || Log.isLoggable("detailToolbar", 2)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
