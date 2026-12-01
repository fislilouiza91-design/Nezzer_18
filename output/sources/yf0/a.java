package yf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import y51.c;
import y51.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends ua0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f74222a = {"device_info", "deviceInfo", "101", "POST"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f74223b = {"getProfile", "buyerMemberProfileService.getAeMemberProfile", "102", "POST"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f74224c = {"updateProfile", "buyerMemberProfileService.updateAeMemberProfile", "102", "POST"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f74225d = {"cookieRender", "mtop.ae.cookie.render", "1.0", "POST"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f74226e = {"trafficRedirect", "mtop.aliexpress.traffic.redirect.get", "1.2", "POST"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f74227f = {"cookieReload", "mtop.aliexpress.member.ssocookie.reload", "1.0", "POST"};

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159536974")) {
            return (String) iSurgeon.surgeon$dispatch("-159536974", new Object[0]);
        }
        d dVarC = c.b().c();
        return dVarC.b() + "/openapi/param2/2/system.oauth2/icbu.sso/" + dVarC.c();
    }
}
