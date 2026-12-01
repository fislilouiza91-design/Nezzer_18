package at;

import android.app.Activity;
import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.jscore.uniapi.user.AHEUniAPIUser;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408969400")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1408969400", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        try {
            j61.a aVarB = j61.a.b();
            i.e(aVarB, "Sky.getInstance()");
            LoginInfo loginInfoC = aVarB.c();
            jSONObject.put("firstName", loginInfoC.firstName);
            jSONObject.put("lastName", loginInfoC.lastName);
            e eVarQ = e.q();
            i.e(eVarQ, "CountryManager.getInstance()");
            jSONObject.put("country", eVarQ.g());
            jSONObject.put("memberSeq", loginInfoC.adminSeq);
            jSONObject.put("isLoggedIn", "true");
            return jSONObject;
        } catch (SkyNeedLoginException e) {
            l.c("UniUser", e.toString(), new Object[0]);
            return jSONObject;
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806341914")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-806341914", new Object[]{this})).booleanValue();
        }
        j61.a aVarB = j61.a.b();
        i.e(aVarB, "Sky.getInstance()");
        return aVarB.k();
    }

    public final void c(@NotNull Context context, @NotNull AHEUniAPIUser.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574031215")) {
            iSurgeon.surgeon$dispatch("-1574031215", new Object[]{this, context, aVar});
        } else {
            if (b()) {
                aVar.b(a());
                return;
            }
            if (!(context instanceof Activity)) {
                context = null;
            }
            bg0.a.e((Activity) context, (HashMap) null, new a(aVar));
        }
    }
}
