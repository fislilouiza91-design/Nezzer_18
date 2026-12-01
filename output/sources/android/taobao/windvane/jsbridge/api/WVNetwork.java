package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.taobao.analysis.v3.Constants;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVNetwork extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"getNetworkType".equals(str)) {
            return false;
        }
        getNetworkType(str2, wVCallBackContext);
        return true;
    }

    public final void getNetworkType(String str, WVCallBackContext wVCallBackContext) {
        boolean zOptBoolean;
        boolean zOptBoolean2;
        String message;
        NetworkInfo activeNetworkInfo;
        WVResult wVResult = new WVResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            zOptBoolean = jSONObject.optBoolean("wifiStatus", false);
            try {
                zOptBoolean2 = jSONObject.optBoolean("wifiList", false);
            } catch (Exception unused) {
                zOptBoolean2 = false;
            }
        } catch (Exception unused2) {
            zOptBoolean = false;
        }
        if (zOptBoolean) {
            try {
                WifiInfo connectionInfo = ((WifiManager) this.mContext.getSystemService("wifi")).getConnectionInfo();
                if (connectionInfo != null) {
                    String ssid = connectionInfo.getSSID();
                    if (ssid.startsWith("\"") && ssid.endsWith("\"")) {
                        ssid = ssid.substring(1, ssid.length() - 1);
                    }
                    wVResult.addData("ssid", ssid);
                    wVResult.addData("bssid", connectionInfo.getBSSID());
                }
            } catch (Throwable unused3) {
            }
        }
        if (zOptBoolean2) {
            try {
                WifiManager wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
                wifiManager.startScan();
                JSONArray jSONArray = new JSONArray();
                List<ScanResult> scanResults = wifiManager.getScanResults();
                for (int i12 = 0; i12 < scanResults.size(); i12++) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ssid", scanResults.get(i12).SSID);
                    jSONObject2.put("bssid", scanResults.get(i12).BSSID);
                    jSONArray.put(jSONObject2);
                }
                wVResult.addData("wifiList", jSONArray);
            } catch (Throwable unused4) {
            }
        }
        Context context = this.mContext;
        HashMap map = new HashMap(2);
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            message = "";
        } catch (Throwable th2) {
            message = th2.getMessage();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            map.put("message", message);
            map.put("type", "NONE");
        } else if (activeNetworkInfo.getType() == 1) {
            map.put("message", message);
            map.put("type", "WIFI");
        } else {
            String str2 = "2G";
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                    message = "GPRS";
                    break;
                case 2:
                    message = "EDGE";
                    break;
                case 3:
                    message = "UMTS";
                    str2 = "3G";
                    break;
                case 4:
                    message = "CDMA";
                    break;
                case 5:
                    message = "EVDO_0";
                    str2 = "3G";
                    break;
                case 6:
                    message = "EVDO_A";
                    str2 = "3G";
                    break;
                case 7:
                    message = "1xRTT";
                    break;
                case 8:
                    message = "HSDPA";
                    str2 = "3G";
                    break;
                case 9:
                    message = "HSUPA";
                    str2 = "3G";
                    break;
                case 10:
                    message = "HSPA";
                    str2 = "3G";
                    break;
                case 11:
                    message = "IDEN";
                    break;
                case 12:
                    message = "EVDO_B";
                    str2 = "3G";
                    break;
                case 13:
                    message = "LTE";
                    str2 = "4G";
                    break;
                case 14:
                    message = "EHRPD";
                    str2 = "3G";
                    break;
                case 15:
                    message = "HSPAP";
                    str2 = "3G";
                    break;
                default:
                    str2 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                    break;
            }
            map.put("message", message);
            map.put("type", str2);
        }
        if (!TextUtils.isEmpty((CharSequence) map.get("type"))) {
            wVResult.addData("message", (String) map.get("message"));
            wVResult.addData("type", (String) map.get("type"));
        }
        wVCallBackContext.success(wVResult);
    }

    public StringBuffer lookUpScan(List<ScanResult> list) {
        StringBuffer stringBuffer = new StringBuffer();
        int i12 = 0;
        while (i12 < list.size()) {
            StringBuilder sb2 = new StringBuilder("Index_");
            int i13 = i12 + 1;
            sb2.append(new Integer(i13).toString());
            sb2.append(Constants.Symbol.COLON);
            stringBuffer.append(sb2.toString());
            stringBuffer.append(list.get(i12).SSID.toString());
            stringBuffer.append("\n");
            i12 = i13;
        }
        return stringBuffer;
    }
}
