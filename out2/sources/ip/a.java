package ip;

import com.alibaba.global.payment.ui.viewholder2.w0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.riverlogger.RVLLogAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements lq.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void b(lq.a.b.C0161a c0161a, boolean z, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046499334")) {
            iSurgeon.surgeon$dispatch("1046499334", new Object[]{c0161a, Boolean.valueOf(z), str});
            return;
        }
        if (z) {
            c0161a.onSuccess(null);
            return;
        }
        ADCErrorType aDCErrorType = ADCErrorType.NETWORK_ERROR;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        c0161a.a(aDCErrorType, str);
    }

    @Override // lq.b
    public final void a(@NotNull String str, @NotNull String str2, @Nullable lq.a.b.C0161a c0161a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061708835")) {
            iSurgeon.surgeon$dispatch("-2061708835", new Object[]{this, str, str2, c0161a});
            return;
        }
        i.f(str, "appWsUrl");
        i.f(str2, "debugId");
        RVLLogAPI.openRemote(str, str2, new w0(c0161a));
    }

    @Override // lq.b
    public final void closeConnection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686574586")) {
            iSurgeon.surgeon$dispatch("-686574586", new Object[]{this});
        } else {
            RVLLogAPI.closeRemote();
        }
    }
}
