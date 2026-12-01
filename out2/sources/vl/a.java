package vl;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;
import ql.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends GdmOceanNetScene<SnsLoginInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        String apdidToken;
        super("mtop.aliexpress.member.mobile.snslogin", "mtop.aliexpress.member.mobile.snslogin", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null && (apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken()) != null) {
            putRequest("alipayToken", apdidToken);
        }
        em.a aVarA = e.b().a();
        if (aVarA != null) {
            putRequest("openEuWallet", String.valueOf(aVarA.a()));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056675539")) {
            iSurgeon.surgeon$dispatch("1056675539", new Object[]{this, Boolean.FALSE});
        } else {
            putRequest("allowDefaultEmailRegister", String.valueOf(false));
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450114894")) {
            iSurgeon.surgeon$dispatch("450114894", new Object[]{this, str});
        } else {
            putRequest("appkey", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427069807")) {
            iSurgeon.surgeon$dispatch("427069807", new Object[]{this, "android.Phone.App"});
        } else {
            putRequest("channel", "android.Phone.App");
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-889916837")) {
            iSurgeon.surgeon$dispatch("-889916837", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046356170")) {
            iSurgeon.surgeon$dispatch("-2046356170", new Object[]{this, str});
        } else {
            putRequest("email", str);
        }
    }

    public final void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1024979799")) {
            iSurgeon.surgeon$dispatch("1024979799", new Object[]{this, str});
        } else {
            putRequest("firstName", str);
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786866974")) {
            iSurgeon.surgeon$dispatch("-786866974", new Object[]{this, str});
        } else {
            putRequest("from", str);
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149388523")) {
            iSurgeon.surgeon$dispatch("1149388523", new Object[]{this, str});
        } else {
            putRequest("gender", str);
        }
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401206229")) {
            iSurgeon.surgeon$dispatch("-401206229", new Object[]{this, str});
        } else {
            putRequest("lastName", str);
        }
    }

    public final void k(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091284873")) {
            iSurgeon.surgeon$dispatch("2091284873", new Object[]{this, map});
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1411946251")) {
            iSurgeon.surgeon$dispatch("1411946251", new Object[]{this, str});
        } else {
            putRequest("snsToken", str);
        }
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1417889083")) {
            iSurgeon.surgeon$dispatch("1417889083", new Object[]{this, str});
        } else {
            putRequest("snsTokenSecret", str);
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559839287")) {
            iSurgeon.surgeon$dispatch("-1559839287", new Object[]{this, LogoEntryView.CONTENT_DESCRIPTION});
        } else {
            putRequest("subChannel", LogoEntryView.CONTENT_DESCRIPTION);
        }
    }

    public final void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712630406")) {
            iSurgeon.surgeon$dispatch("712630406", new Object[]{this, str});
        } else {
            putRequest(InitSecurityBridge.ARGS_USER_ID, str);
        }
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698497420")) {
            iSurgeon.surgeon$dispatch("698497420", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
