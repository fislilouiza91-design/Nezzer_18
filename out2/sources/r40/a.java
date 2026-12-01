package r40;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import b8.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.debug.f;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.text.SimpleDateFormat;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String a;

    public a() {
        this.a = InitSecurityBridge.BLANK_STRING;
        String strN = ib0.a.c().n("pref_key_shake_config", InitSecurityBridge.BLANK_STRING);
        i.e(strN, "getInstance().getString(…KE_SCHEDULE_PREF_KEY, \"\")");
        this.a = strN;
        zg0.a.e("shakeConfig", new c(this, 6));
    }

    public static void a(a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818618690")) {
            iSurgeon.surgeon$dispatch("1818618690", new Object[]{aVar, str});
            return;
        }
        l.a("ShakeDetector", i.l(str, "shake orange data = "), new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        i.e(str, AHEWrapperView.DATA);
        aVar.a = str;
        IHomeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        if (serviceInstance != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("shakeConfig", aVar.a);
            kotlin.l lVar = kotlin.l.a;
            serviceInstance.setDebugData(jSONObject);
        }
        ib0.a.c().A("pref_key_shake_config", aVar.a);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351949746")) {
            iSurgeon.surgeon$dispatch("351949746", new Object[]{this});
        } else {
            l.a("ShakeDetector", "readShakeConfig", new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    public final void c(@Nullable FragmentActivity fragmentActivity, @NotNull String str) {
        JSONObject jSONObject;
        IAppConfig iAppConfigA;
        String strK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319871477")) {
            iSurgeon.surgeon$dispatch("-319871477", new Object[]{this, fragmentActivity, str});
            return;
        }
        i.f(str, "pageName");
        String str2 = this.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1269903135")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-1269903135", new Object[]{this, str2});
        } else if (TextUtils.isEmpty(this.a)) {
            jSONObject = null;
        } else {
            l.a("ShakeDetector", i.l(this.a, "shakeConfig data = "), new Object[0]);
            try {
                Object obj = ((JSONObject) JSON.parseObject(str2, JSONObject.class)).get(e.q().g());
                if (obj instanceof JSONObject) {
                    jSONObject = (JSONObject) obj;
                } else {
                    jSONObject = null;
                }
            } catch (Exception unused) {
            }
        }
        if (jSONObject == null) {
            return;
        }
        Object obj2 = jSONObject.get("startTimestamp");
        Long l = obj2 instanceof Long ? (Long) obj2 : null;
        long time = 0;
        long jLongValue = l == null ? 0L : l.longValue();
        Object obj3 = jSONObject.get("endTimestamp");
        Long l2 = obj3 instanceof Long ? (Long) obj3 : null;
        long jLongValue2 = l2 == null ? 0L : l2.longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        y51.c cVarB = y51.c.b();
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug() && (strK = f.a.k()) != null && !TextUtils.isEmpty(strK)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1346375016")) {
                time = ((Long) iSurgeon3.surgeon$dispatch("1346375016", new Object[]{this, strK})).longValue();
            } else {
                try {
                    time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(strK).getTime();
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            jCurrentTimeMillis = time;
        }
        Object obj4 = jSONObject.get(DialogData.ActionBtn.ACTION_URL);
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        if (jLongValue + 1 > jCurrentTimeMillis || jCurrentTimeMillis >= jLongValue2 || TextUtils.isEmpty(str3) || fragmentActivity == null) {
            return;
        }
        Nav.d(fragmentActivity).z(str3);
        ke.i.D(str, "shakeNavSuccess");
    }
}
