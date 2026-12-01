package qc;

import android.content.Context;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.SecurityGuardParamContext;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ISecureSignatureComponent f15445a;

    public static String a(Context context, String str, String str2, ArrayList<NameValuePair> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929053480")) {
            return (String) iSurgeon.surgeon$dispatch("1929053480", new Object[]{context, str, str2, arrayList});
        }
        int iIndexOf = str2.indexOf("param2");
        if (iIndexOf != -1) {
            str2 = str2.substring(iIndexOf);
        }
        ArrayList arrayList2 = new ArrayList();
        for (NameValuePair nameValuePair : arrayList) {
            arrayList2.add(nameValuePair.getName() + nameValuePair.getValue());
        }
        int size = arrayList2.size() + 1;
        String[] strArr = new String[size];
        strArr[0] = str2;
        Collections.sort(arrayList2);
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            int i11 = i10 + 1;
            strArr[i11] = (String) arrayList2.get(i10);
            i10 = i11;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1899851483")) {
            return (String) iSurgeon2.surgeon$dispatch("-1899851483", new Object[]{context, str, strArr});
        }
        if (f15445a == null) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager == null) {
                    return null;
                }
                ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
                f15445a = secureSignatureComp;
                if (secureSignatureComp == null) {
                    return null;
                }
            } catch (Exception unused) {
                return null;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < size; i12++) {
            stringBuffer.append(strArr[i12]);
        }
        HashMap map = new HashMap();
        map.put("INPUT", stringBuffer.toString());
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.appKey = str;
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 1;
        String strSignRequest = f15445a.signRequest(securityGuardParamContext);
        return strSignRequest != null ? strSignRequest.toUpperCase() : strSignRequest;
    }
}
