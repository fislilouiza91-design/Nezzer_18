package zs;

import android.app.Activity;
import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.IShareService;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@Nullable Context context, @Nullable JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047936475")) {
            iSurgeon.surgeon$dispatch("-1047936475", new Object[]{context, jSONObject, null});
            return;
        }
        if (context != null) {
            try {
                IShareService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShareService.class);
                if (serviceInstance != null) {
                    if (!(context instanceof Activity)) {
                        context = null;
                    }
                    serviceInstance.share((Activity) context, b.a(jSONObject));
                }
                obj = Result.constructor-impl((Object) null);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.exceptionOrNull-impl(obj);
        }
    }
}
