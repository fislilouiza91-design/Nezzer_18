package yt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import ke.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final void a(@Nullable HashMap map, @Nullable BusinessResult businessResult) {
        String strValueOf;
        String resultMsg;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811186875")) {
            iSurgeon.surgeon$dispatch("1811186875", new Object[]{this, "SOGDriveEventFail", businessResult, map});
            return;
        }
        HashMap map2 = new HashMap(2);
        String str = "unkonwn";
        if (businessResult == null || (strValueOf = String.valueOf(businessResult.mResultCode)) == null) {
            strValueOf = "unkonwn";
        }
        map2.put(INoCaptchaComponent.errorCode, strValueOf);
        if (businessResult != null && (resultMsg = businessResult.getResultMsg()) != null) {
            str = resultMsg;
        }
        map2.put("errorMsg", str);
        map2.putAll(map);
        i.u("SOGDriveEventFail", map2);
    }
}
