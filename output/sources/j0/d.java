package j0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.uc.webview.export.Build;
import com.uc.webview.export.extension.ICoreVersion;
import java.net.URLEncoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f56797a;

    static {
        String strVersion;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008748657")) {
            strVersion = (String) iSurgeon.surgeon$dispatch("-1008748657", new Object[0]);
        } else {
            ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
            strVersion = iCoreVersion != null ? iCoreVersion.version() : Build.Version.NAME;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2008589152")) {
            str = (String) iSurgeon2.surgeon$dispatch("2008589152", new Object[]{strVersion});
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            String str2 = android.os.Build.VERSION.RELEASE;
            if (str2.length() <= 0) {
                stringBuffer.append("1.0");
            } else if (Character.isDigit(str2.charAt(0))) {
                stringBuffer.append(str2);
            } else {
                stringBuffer.append("4.3");
            }
            stringBuffer.append("; zh-CN");
            String str3 = android.os.Build.MODEL;
            if (str3.length() > 0) {
                stringBuffer.append("; ");
                stringBuffer.append(str3);
            }
            String str4 = android.os.Build.ID;
            if (str4 != null && str4.length() > 0) {
                String strEncode = URLEncoder.encode(str4);
                stringBuffer.append(" Build/");
                stringBuffer.append(strEncode);
            }
            str = "Mozilla/5.0 (Linux; U; Android " + ((Object) stringBuffer) + ") AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/100.0.4896.58UWS/" + strVersion + " Mobile Safari/537.36";
            try {
                String str5 = y.a.a().f73557c;
                String str6 = y.a.a().f73558d;
                if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                    str = str + " AliApp(" + str5 + MMYYInputEditText.Separator + str6 + ")";
                }
                str = str + " UCBS/2.11.1.1";
                if (!str.contains("TTID/") && !TextUtils.isEmpty(y.a.a().f73555a)) {
                    str = str + " TTID/" + y.a.a().f73555a;
                }
            } catch (Exception unused) {
            }
        }
        f56797a = str;
    }
}
