package r61;

import android.taobao.windvane.jsbridge.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2;
import com.aliexpress.sky.user.util.c0;
import com.facebook.AuthenticationTokenClaims;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import ke.f;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;

    public final void a(String str, String str2, String str3, String str4, f fVar, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "435117492")) {
            iSurgeon.surgeon$dispatch("435117492", new Object[]{this, str, str2, str3, str4, "emailexist", fVar, str5});
            return;
        }
        HashMap mapA = c.a("snsType", str2, "email", str3);
        mapA.put("linkType", str4);
        mapA.put("sourceType", "emailexist");
        c0.n(str, "AEMemberSNSLoginEmailLinkAccountClk", i.j(fVar, str5, "validatebtn", ""), mapA);
    }

    public final void b(String str, String str2, String str3, String str4, String str5, String str6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393871970")) {
            iSurgeon.surgeon$dispatch("1393871970", new Object[]{this, str, str2, str3, str4, str5, "emailexist", str6});
            return;
        }
        HashMap mapA = c.a("snsType", str, "email", str2);
        mapA.put("sourceType", "emailexist");
        mapA.put("linkType", str3);
        mapA.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
        mapA.put("utDeviceId", this.a);
        mapA.put("errCode", str4);
        mapA.put("errMsg", str5);
        c0.h(str6, "AEMemberSNSLoginEmailLinkAccountFailed", mapA);
    }

    public final void c(String str, String str2, String str3, String str4, String str5, String str6) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18393423")) {
            iSurgeon.surgeon$dispatch("-18393423", new Object[]{this, str, str2, str3, str4, str5, "emailexist", str6});
            return;
        }
        HashMap mapA = c.a("snsType", str, "email", str2);
        mapA.put("sourceType", "emailexist");
        mapA.put("linkType", str3);
        mapA.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
        mapA.put("utDeviceId", this.a);
        mapA.put("errCode", str4);
        mapA.put("errMsg", str5);
        c0.h(str6, "AEMemberSNSLoginEmailLinkAccountLoginFailed", mapA);
    }

    public final void d(String str, String str2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756100571")) {
            iSurgeon.surgeon$dispatch("1756100571", new Object[]{this, str, str2, str3, "emailexist", str4, str5});
            return;
        }
        HashMap mapA = c.a("snsType", str, "email", str2);
        mapA.put("linkType", str3);
        mapA.put("sourceType", "emailexist");
        mapA.put("deviceid", ne.a.c(com.aidc.immortal.a.a));
        mapA.put("memberid", str4);
        c0.h(str5, "AEMemberSNSLoginEmailLinkAccountLoginSuccess", mapA);
    }

    public final void e(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953354688")) {
            iSurgeon.surgeon$dispatch("-1953354688", new Object[]{this, str, str2, str3, "emailexist", str4});
            return;
        }
        HashMap mapA = c.a("snsType", str, "email", str2);
        mapA.put("linkType", str3);
        mapA.put("sourceType", "emailexist");
        c0.h(str4, "AEMemberSNSLoginEmailLinkAccountSuccess", mapA);
    }

    public final void f(String str, String str2, String str3, f fVar, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563361236")) {
            iSurgeon.surgeon$dispatch("1563361236", new Object[]{this, str, str2, str3, "emailexist", fVar, str4});
            return;
        }
        HashMap mapA = c.a("snsType", str2, "email", str3);
        mapA.put("sourceType", "emailexist");
        c0.n(str, "AEMemberSNSLoginEmailLinkSendCodeClk", i.j(fVar, str4, "sendcodebtn", ""), mapA);
    }

    public final void g(String str, String str2, String str3, String str4, String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1617231506")) {
            iSurgeon.surgeon$dispatch("-1617231506", new Object[]{this, str, str2, str3, str4, str5, "emailexist"});
            return;
        }
        HashMap mapA = c.a("snsType", str2, "email", str3);
        mapA.put("sourceType", "emailexist");
        mapA.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
        mapA.put("utDeviceId", this.a);
        mapA.put("errCode", str4);
        mapA.put("errMsg", str5);
        c0.h(str, "AEMemberSNSLoginEmailLinkSendCodeFailed", mapA);
    }

    public final void h(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1012871904")) {
            iSurgeon.surgeon$dispatch("1012871904", new Object[]{this, str, str2, str3, "emailexist"});
            return;
        }
        HashMap mapA = c.a("snsType", str2, "email", str3);
        mapA.put("sourceType", "emailexist");
        c0.h(str, "AEMemberSNSLoginEmailLinkSendCodeSuccess", mapA);
    }

    public final void i(String str, String str2, String str3, boolean z, f fVar, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427171007")) {
            iSurgeon.surgeon$dispatch("-427171007", new Object[]{this, str, str2, str3, "emailexist", Boolean.valueOf(z), fVar, str4});
            return;
        }
        HashMap mapA = c.a("snsType", str2, "email", str3);
        mapA.put("sourceType", "emailexist");
        if (z) {
            c0.n(str, "AEMemberSNSLoginEmailLinkSwitchtoCodeClk", i.j(fVar, str4, "switchbtn", ""), mapA);
        } else {
            c0.n(str, "AEMemberSNSLoginEmailLinkSwitchtoPasswordClk", i.j(fVar, str4, "switchbtn", ""), mapA);
        }
    }

    public final void j(String str, String str2, SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714084070")) {
            iSurgeon.surgeon$dispatch("1714084070", new Object[]{this, str, str2, "emailexist", skySnsEmailExistLoginFragmentV2, str3});
        } else {
            c0.g(str, "AEMemberSNSLoginEmailLinkExposure", i.j(skySnsEmailExistLoginFragmentV2, str3, AuthenticationTokenClaims.JSON_KEY_EXP, ""), c.a("snsType", str2, "sourceType", "emailexist"));
        }
    }
}
