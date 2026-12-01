package ec;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public URL f13107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13110g;

    public static a a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044464362")) {
            return (a) iSurgeon.surgeon$dispatch("-1044464362", new Object[]{str});
        }
        a aVar = new a();
        aVar.f13104a = null;
        aVar.f13105b = null;
        aVar.f13106c = false;
        aVar.f13107d = null;
        aVar.f13108e = null;
        aVar.f13110g = false;
        try {
            if (x.c(str)) {
                throw new IllegalArgumentException("url is empty!");
            }
            aVar.f13104a = str;
            String strC = c(str);
            aVar.f13105b = strC;
            URL url = new URL(str);
            aVar.f13107d = url;
            boolean zContains = d.b().h().contains(url.getHost());
            aVar.f13106c = zContains;
            if (zContains && strC != null) {
                aVar.f13109f = true;
            }
            if (aVar.f13109f && !str.startsWith("https")) {
                String strReplaceFirst = str.replaceFirst("http", "https");
                aVar.f13104a = strReplaceFirst;
                aVar.f13107d = new URL(strReplaceFirst);
            }
            "http".equals(aVar.f13107d.getProtocol());
            return aVar;
        } catch (Exception unused) {
            com.aliexpress.service.utils.l.c("ConnectUrl", "build ConnectUrl failed", new Object[0]);
            return aVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    public static String c(String str) {
        String[] strArrSplit;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1578408479")) {
            return (String) iSurgeon.surgeon$dispatch("-1578408479", new Object[]{str, null});
        }
        if (str != null && str.length() != 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1329296925")) {
                str2 = (String) iSurgeon2.surgeon$dispatch("1329296925", new Object[]{str, "aliexpress.mobile/"});
            } else if (str.length() == 0) {
                str2 = null;
            } else {
                try {
                    String strSubstring = str.substring(str.indexOf("aliexpress.mobile/"));
                    if (strSubstring == null || strSubstring.length() == 0 || (strArrSplit = strSubstring.split("/")) == null || strArrSplit.length < 2) {
                        str2 = null;
                    } else {
                        str2 = strArrSplit[1];
                    }
                } catch (Exception unused) {
                }
            }
            if (str2 != null && str2.length() > 0) {
                return str2;
            }
        }
        return null;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "841248555")) {
            return (String) iSurgeon.surgeon$dispatch("841248555", new Object[]{this, SplashScreen.track.spmD});
        }
        String str = this.f13105b;
        return (str == null || str.length() == 0) ? SplashScreen.track.spmD : str;
    }
}
