package jr;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ir.c;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final Uri a;

    @NonNull
    public final JSONObject b;

    public a(@NonNull Uri uri, @NonNull JSONObject jSONObject) {
        this.a = uri;
        this.b = jSONObject;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0080  */
    /* JADX WARN: Code duplicated, block: B:60:0x0134  */
    public final String a(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191679304")) {
            return (String) iSurgeon.surgeon$dispatch("-1191679304", new Object[]{this, str});
        }
        if (str == null || str.length() <= 3) {
            d.l("PDataPrefetch datasource error");
            return InitSecurityBridge.BLANK_STRING;
        }
        String[] strArrSplit = str.substring(2, str.length() - 1).split("\\.");
        String strA = null;
        if (strArrSplit.length != 0) {
            int length = strArrSplit.length;
            Uri uri = this.a;
            if (length == 1) {
                String str2 = strArrSplit[0];
                if (str2 != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon2, "26378090")) {
                        String string = uri.toString();
                        switch (str2) {
                            case "queryParams":
                                strA = uri.getEncodedQuery();
                                break;
                            case "cookie":
                                Map<String, String> mapB = k.b(string);
                                if (mapB != null && !mapB.isEmpty()) {
                                    StringBuilder sb = new StringBuilder();
                                    for (Map.Entry<String, String> entry : mapB.entrySet()) {
                                        sb.append(entry.getKey());
                                        sb.append("=");
                                        sb.append(entry.getValue());
                                        sb.append(";");
                                    }
                                    strA = InitSecurityBridge.BLANK_STRING + sb.toString();
                                    break;
                                } else {
                                    strA = InitSecurityBridge.BLANK_STRING;
                                    break;
                                }
                                break;
                            case "url":
                                strA = string;
                                break;
                            default:
                                d.i("a", "unsupported method");
                                break;
                        }
                    } else {
                        strA = (String) iSurgeon2.surgeon$dispatch("26378090", new Object[]{this, str2});
                    }
                }
            } else if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                String str4 = strArrSplit[1];
                if (str3 != null && str4 != null) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon3, "1347873818")) {
                        switch (str3) {
                            case "storage":
                                qr.b bVarO = c.a().o();
                                if (bVarO != null) {
                                    strA = bVarO.a(uri.toString()).a(str4);
                                    break;
                                }
                                break;
                            case "queryParams":
                                strA = uri.getQueryParameter(str4);
                                break;
                            case "cookie":
                                Map<String, String> mapB2 = k.b(uri.toString());
                                if (mapB2 != null && mapB2.containsKey(str4)) {
                                    strA = mapB2.get(str4);
                                    break;
                                }
                                break;
                            case "env":
                                JSONObject jSONObject = this.b;
                                if (jSONObject.containsKey(str4) && (obj = jSONObject.get(str4)) != null) {
                                    strA = obj.toString();
                                    break;
                                }
                                break;
                            default:
                                d.i("a", "unsupported method");
                                break;
                        }
                    } else {
                        strA = (String) iSurgeon3.surgeon$dispatch("1347873818", new Object[]{this, str3, str4});
                    }
                }
            }
        } else {
            d.i("a", "length of split array cannot be less 1");
        }
        return strA == null ? InitSecurityBridge.BLANK_STRING : strA;
    }
}
