package r61;

import android.taobao.windvane.jsbridge.c;
import androidx.appcompat.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment;
import com.aliexpress.sky.user.util.c0;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.DataflowMonitorModel;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import dm.j;
import java.util.HashMap;
import java.util.Map;
import ke.f;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String a;

    public static class a {
        public final String a;
        public final String b;
        public final String c;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    public static void a(f fVar, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540533377")) {
            iSurgeon.surgeon$dispatch("540533377", new Object[]{fVar, str, str2});
        } else {
            c0.n(str, "AEMemberAgreementClick", i.j(fVar, str2, "agreement", ""), null);
        }
    }

    public static void c(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578779177")) {
            iSurgeon.surgeon$dispatch("1578779177", new Object[]{str, str2, str3});
            return;
        }
        HashMap mapA = c.a("countryIn", str2, "countryOut", str3);
        mapA.put(DictionaryKeys.V2_PAGENAME, str);
        c0.e(str, "Register_Country_Change_Result", mapA);
    }

    public static void d(SkyLoginRegisterGuideBaseFragment skyLoginRegisterGuideBaseFragment, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315350932")) {
            iSurgeon.surgeon$dispatch("-315350932", new Object[]{skyLoginRegisterGuideBaseFragment, str, str2});
        } else {
            c0.n(str, "GuideMoreOptions_Click", i.j(skyLoginRegisterGuideBaseFragment, str2, "moreoptions", ""), null);
        }
    }

    public static void e(SkyLoginRegisterGuideBaseFragment skyLoginRegisterGuideBaseFragment, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "119108195")) {
            iSurgeon.surgeon$dispatch("119108195", new Object[]{skyLoginRegisterGuideBaseFragment, str, str2});
        } else {
            c0.n(str, "AEMemberLoginRegisterGuide_Close_Clk", i.j(skyLoginRegisterGuideBaseFragment, str2, DataflowMonitorModel.METHOD_NAME_CLOSE, ""), null);
        }
    }

    public static void f(f fVar, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2116399059")) {
            iSurgeon.surgeon$dispatch("-2116399059", new Object[]{fVar, str, str2, str3});
        } else {
            c0.n(str, "AEMemberSNSClick", i.j(fVar, str2, "snsclick", ""), k.b("snsType", str3));
        }
    }

    public static void g(SkyLoginRegisterGuideBaseFragment skyLoginRegisterGuideBaseFragment, String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111382862")) {
            iSurgeon.surgeon$dispatch("-111382862", new Object[]{skyLoginRegisterGuideBaseFragment, str, str2, str3});
        } else {
            c0.n(str, "Register_Country_Change_Clk", i.j(skyLoginRegisterGuideBaseFragment, str2, "countryin", ""), k.b("countryIn", str3));
        }
    }

    public static void h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1987003797")) {
            iSurgeon.surgeon$dispatch("-1987003797", new Object[]{str, str2});
            return;
        }
        try {
            Map mapC = c0.c(CrashHianalyticsData.TIME, String.valueOf(System.currentTimeMillis()));
            mapC.put("snsParentPage", c0.a(str));
            mapC.put("snsType", str2);
            c0.n(str, "AEMemberSNSClick", "a1z65.register.snsaccount.0", mapC);
        } catch (Exception e) {
            j.a("SkyUserTrack_onSnsFragmentSnsClicked", e);
        }
    }

    public static void p(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378974621")) {
            iSurgeon.surgeon$dispatch("1378974621", new Object[]{str, str2});
            return;
        }
        String str3 = wl.a.b(str) + "_BtnClick";
        try {
            Map mapC = c0.c(CrashHianalyticsData.TIME, String.valueOf(System.currentTimeMillis()));
            mapC.put("snsParentPage", c0.a(str2));
            c0.f(str3, mapC);
        } catch (Exception e) {
            l.a("SkyUserTrack", "onTrack", new Object[]{e});
            j.a("SkyUserTrack_trackSnsLoginBtnClickEvent", e);
        }
    }

    public static void q(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130633857")) {
            iSurgeon.surgeon$dispatch("2130633857", new Object[]{str, str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("loginType", str);
            map.put("snsParentPage", c0.a(str2));
            c0.f("AEMemberLoginRegisterGuideSNSClick", map);
        } catch (Exception e) {
            l.a("SkyUserTrack", "onTrack", new Object[]{e});
            j.a("SkyUserTrack_trackSnsLoginBtnClickEventV2", e);
        }
    }

    public final void b(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040567984")) {
            iSurgeon.surgeon$dispatch("-2040567984", new Object[]{this, str, map});
            return;
        }
        try {
            if (x.f(str)) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
                map.put("utDeviceId", a);
                c0.f(str, map);
            }
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_onCommitEvent", e);
        }
    }

    public final void i(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936478842")) {
            iSurgeon.surgeon$dispatch("-936478842", new Object[]{this, str, str2, str3});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("email", str);
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", str2);
            c0.e(str3, "Login_DoLogin", map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackDoLogin", e);
        }
    }

    public final void j(int i, String str, String str2, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240058052")) {
            iSurgeon.surgeon$dispatch("-1240058052", new Object[]{this, aVar, Integer.valueOf(i), str, str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("email", aVar.a);
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", aVar.b);
            map.put("apiConsumeTime", aVar.c);
            map.put("exception", str);
            map.put("errCode", String.valueOf(i));
            map.put("errMsg", str);
            c0.e(str2, "Login_DoLoginFailed", map);
            map.put("loginType", "email");
            c0.e(str2, "AEMember_Relogin_Failed", map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackDoLoginFailed", e);
        }
    }

    public final void k(int i, String str, String str2, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945140437")) {
            iSurgeon.surgeon$dispatch("-1945140437", new Object[]{this, aVar, str, Integer.valueOf(i), str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("email", aVar.a);
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", aVar.b);
            map.put("apiConsumeTime", aVar.c);
            map.put("err_code", "" + i);
            map.put("err_msg", str2);
            c0.f(str, map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackDoLoginFailed_OtherError", e);
        }
    }

    public final void l(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567995357")) {
            iSurgeon.surgeon$dispatch("567995357", new Object[]{this, aVar, "Login_DoLoginFailed_OtherServiceException_HsfTimeOut"});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("email", aVar.a);
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", aVar.b);
            map.put("apiConsumeTime", aVar.c);
            c0.f("Login_DoLoginFailed_OtherServiceException_HsfTimeOut", map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackDoLoginFailed_OtherError_ServerError_HsfTimeOut", e);
        }
    }

    public final void m(a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501743542")) {
            iSurgeon.surgeon$dispatch("-1501743542", new Object[]{this, aVar, str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("email", aVar.a);
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", aVar.b);
            map.put("apiConsumeTime", aVar.c);
            c0.f(str, map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackDoLoginFailed_ServerStatusException", e);
        }
    }

    public final void n(a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461836167")) {
            iSurgeon.surgeon$dispatch("-1461836167", new Object[]{this, aVar, str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("email", aVar.a);
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", aVar.b);
            map.put("apiConsumeTime", aVar.c);
            c0.e(str, "Login_DoLoginSuccess", map);
            map.put("loginType", "email");
            c0.e(str, "AEMember_Relogin_Success", map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackDoLoginSuccess", e);
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444798080")) {
            iSurgeon.surgeon$dispatch("-444798080", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(CrashHianalyticsData.TIME, "" + System.currentTimeMillis());
            map.put("utDeviceId", a);
            c0.f("FindPassword", map);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyUserTrack_trackFindPasswordEvent", e);
        }
    }
}
