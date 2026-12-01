package ec;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConstant;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f52048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f52049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public URL f52051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f52052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f52053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f52054g;

    public static a a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044464362")) {
            return (a) iSurgeon.surgeon$dispatch("-1044464362", new Object[]{str});
        }
        a aVar = new a();
        aVar.f52048a = null;
        aVar.f52049b = null;
        aVar.f52050c = false;
        aVar.f52051d = null;
        aVar.f52052e = null;
        aVar.f52054g = false;
        try {
            if (x.c(str)) {
                throw new IllegalArgumentException("url is empty!");
            }
            aVar.f52048a = str;
            String strC = c(str);
            aVar.f52049b = strC;
            URL url = new URL(str);
            aVar.f52051d = url;
            boolean zContains = d.b().h().contains(url.getHost());
            aVar.f52050c = zContains;
            if (zContains && strC != null) {
                aVar.f52053f = true;
            }
            if (aVar.f52053f && !str.startsWith(OConstant.HTTPS)) {
                String strReplaceFirst = str.replaceFirst(OConstant.HTTP, OConstant.HTTPS);
                aVar.f52048a = strReplaceFirst;
                aVar.f52051d = new URL(strReplaceFirst);
            }
            OConstant.HTTP.equals(aVar.f52051d.getProtocol());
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
                    if (strSubstring == null || strSubstring.length() == 0 || (strArrSplit = strSubstring.split(MMYYInputEditText.Separator)) == null || strArrSplit.length < 2) {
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
            return (String) iSurgeon.surgeon$dispatch("841248555", new Object[]{this, "0"});
        }
        String str = this.f52049b;
        return (str == null || str.length() == 0) ? "0" : str;
    }
}
