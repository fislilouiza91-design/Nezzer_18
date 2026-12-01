package vl;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView;
import com.aliexpress.common.io.net.akita.net.NetType;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;
import ql.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends GdmOceanNetScene<SnsLoginInfo> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super("mtop.aliexpress.member.mobile.oidc.snslogin", "mtop.aliexpress.member.mobile.oidc.snslogin", "1.0", NetType.POST);
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            String apdidToken = APSecuritySdk.getInstance(baseInitApplication).getApdidToken();
            if (apdidToken != null) {
                putRequest("alipayToken", apdidToken);
            }
            putRequest("wua", h.g(baseInitApplication));
        }
        em.a aVarA = e.b().a();
        if (aVarA != null) {
            putRequest("openEuWallet", String.valueOf(aVarA.a()));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765813850")) {
            iSurgeon.surgeon$dispatch("1765813850", new Object[]{this, Boolean.FALSE});
        } else {
            putRequest("allowDefaultEmailRegister", String.valueOf(false));
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714539669")) {
            iSurgeon.surgeon$dispatch("714539669", new Object[]{this, str});
        } else {
            putRequest("appkey", str);
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "34303240")) {
            iSurgeon.surgeon$dispatch("34303240", new Object[]{this, "android.Phone.App"});
        } else {
            putRequest("channel", "android.Phone.App");
        }
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-180778526")) {
            iSurgeon.surgeon$dispatch("-180778526", new Object[]{this, str});
        } else {
            putRequest("deviceId", str);
        }
    }

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206702057")) {
            iSurgeon.surgeon$dispatch("1206702057", new Object[]{this, str});
        } else {
            putRequest("from", str);
        }
    }

    public final void g(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "631572898")) {
            iSurgeon.surgeon$dispatch("631572898", new Object[]{this, map});
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            putRequest((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1847843714")) {
            iSurgeon.surgeon$dispatch("1847843714", new Object[]{this, str});
        } else {
            putRequest("snsTokenSecret", str);
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1911352473")) {
            iSurgeon.surgeon$dispatch("1911352473", new Object[]{this, str});
        } else {
            putRequest("snsType", str);
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317244816")) {
            iSurgeon.surgeon$dispatch("1317244816", new Object[]{this, LogoEntryView.CONTENT_DESCRIPTION});
        } else {
            putRequest("subChannel", LogoEntryView.CONTENT_DESCRIPTION);
        }
    }

    public final void setUmidToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206948581")) {
            iSurgeon.surgeon$dispatch("1206948581", new Object[]{this, str});
        } else {
            putRequest("umidToken", str);
        }
    }
}
