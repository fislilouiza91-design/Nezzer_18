package ec;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(Method method, a aVar, ArrayList<NameValuePair> arrayList) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029759624")) {
            return (String) iSurgeon.surgeon$dispatch("1029759624", new Object[]{method, aVar, arrayList});
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (method == null || aVar == null) {
            stringBuffer.append("null");
        } else {
            stringBuffer.append(method);
            stringBuffer.append(":");
            stringBuffer.append(aVar.f13104a);
        }
        if (arrayList != null) {
            for (NameValuePair nameValuePair : arrayList) {
                if (z10) {
                    stringBuffer.append(WVUtils.URL_DATA_CHAR);
                } else {
                    stringBuffer.append("&");
                }
                stringBuffer.append(nameValuePair.getName());
                stringBuffer.append("=");
                stringBuffer.append(nameValuePair.getValue());
                z10 = false;
            }
        }
        stringBuffer.append(" ip:");
        stringBuffer.append(aVar.f13108e);
        return stringBuffer.toString();
    }
}
