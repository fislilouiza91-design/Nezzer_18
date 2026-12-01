package s90;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.taobao.orange.OrangeConfig;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements q61.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376609398")) {
            iSurgeon.surgeon$dispatch("-376609398", new Object[]{this, str, map});
        } else {
            ke.i.u(str, map);
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486997666")) {
            iSurgeon.surgeon$dispatch("-1486997666", new Object[]{this, str});
        } else {
            tg0.e.q().H(str);
        }
    }

    public final void c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186973039")) {
            iSurgeon.surgeon$dispatch("-1186973039", new Object[]{this, map});
            return;
        }
        try {
            String str = (String) map.get("memberSeq");
            if (TextUtils.isEmpty(str)) {
                UTAnalytics.getInstance().getDefaultTracker().removeGlobalProperty("memberSeq");
            } else {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("memberSeq", str);
            }
            String str2 = (String) map.get("__loginId");
            if (TextUtils.isEmpty(str2)) {
                UTAnalytics.getInstance().getDefaultTracker().removeGlobalProperty("__loginId");
            } else {
                UTAnalytics.getInstance().getDefaultTracker().setGlobalProperty("__loginId", str2);
            }
        } catch (Exception unused) {
        }
    }

    public final void d(SkyBaseTrackFragment skyBaseTrackFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892166414")) {
            iSurgeon.surgeon$dispatch("1892166414", new Object[]{this, skyBaseTrackFragment, Boolean.FALSE});
        } else {
            ke.i.y(skyBaseTrackFragment);
        }
    }

    public final void e(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919780793")) {
            iSurgeon.surgeon$dispatch("1919780793", new Object[]{this, str, "Sns_Fragment_Is_Showing", map});
        } else {
            ke.i.f(str, "Sns_Fragment_Is_Showing", map);
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089801248")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1089801248", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void g(SkyBaseTrackFragment skyBaseTrackFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220375499")) {
            iSurgeon.surgeon$dispatch("220375499", new Object[]{this, skyBaseTrackFragment, Boolean.FALSE});
        } else {
            ke.i.A(skyBaseTrackFragment, false);
        }
    }

    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943607016")) {
            return (String) iSurgeon.surgeon$dispatch("-943607016", new Object[]{this});
        }
        return StartupAB.G().U() ? tg0.e.q().g() : tg0.e.q().u().getC();
    }

    public final void h(SkyBaseTrackFragment skyBaseTrackFragment, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1117531495")) {
            iSurgeon.surgeon$dispatch("-1117531495", new Object[]{this, skyBaseTrackFragment, Boolean.FALSE, map});
        } else {
            ke.i.z(skyBaseTrackFragment, false, map);
        }
    }

    public final void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578081611")) {
            iSurgeon.surgeon$dispatch("578081611", new Object[]{this, str, str2});
        } else {
            ke.i.D(str, str2);
        }
    }

    public final void j(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514471787")) {
            iSurgeon.surgeon$dispatch("1514471787", new Object[]{this, activity, str});
        } else {
            androidx.credentials.e.c(activity, androidx.recyclerview.widget.c.a(DialogData.ActionBtn.ACTION_URL, str), "https://m.aliexpress.com/app/web_view.htm");
        }
    }

    public final void k(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54728812")) {
            iSurgeon.surgeon$dispatch("-54728812", new Object[]{this, activity, str, null});
        } else {
            androidx.credentials.e.c(activity, (Bundle) null, str);
        }
    }

    public final void l(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359435558")) {
            iSurgeon.surgeon$dispatch("-1359435558", new Object[]{this, str, "Sns_Account_Click", map});
        } else {
            ke.i.F(str, "Sns_Account_Click", map);
        }
    }

    public final Locale m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1258274355") ? (Locale) iSurgeon.surgeon$dispatch("1258274355", new Object[]{this}) : tg0.i.e().c();
    }

    public final void n(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138179384")) {
            iSurgeon.surgeon$dispatch("2138179384", new Object[]{this, loginInfo});
        }
    }

    public final Map<String, Object> o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764340503")) {
            return (Map) iSurgeon.surgeon$dispatch("1764340503", new Object[]{this});
        }
        HashMap map = new HashMap();
        String config = OrangeConfig.getInstance().getConfig("snsauthsdk_instagram", "forceShowEnglish", "true");
        if (!TextUtils.isEmpty(config)) {
            map.put("forceShowEnglish", config);
        }
        return map;
    }
}
