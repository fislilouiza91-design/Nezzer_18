package kotlin.jvm.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.alibaba.analytics.core.config.UTDBConfigEntity;
import com.alibaba.sdk.android.media.utils.NetState;
import com.taobao.metrickit.model.IDomainStorage;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Boolean f58007a;

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final UTDBConfigEntity b(String str, long j12, Map map) {
        UTDBConfigEntity uTDBConfigEntity = new UTDBConfigEntity();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            stringBuffer.append(entry.getKey().toString());
            stringBuffer.append("'");
            String str2 = "";
            stringBuffer.append(entry.getValue() == null ? "" : entry.getValue().toString());
            if (it.hasNext()) {
                str2 = IDomainStorage.SEPARATOR;
            }
            stringBuffer.append(str2);
        }
        uTDBConfigEntity.setConfContent(stringBuffer.toString());
        uTDBConfigEntity.setGroupname(str);
        uTDBConfigEntity.setConfTimestamp(j12);
        return uTDBConfigEntity;
    }

    public static final LinkedList c(JSONObject jSONObject) {
        JSONObject jSONObject2;
        long j12;
        LinkedList linkedList = new LinkedList();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.startsWith("B02N")) {
                JSONObject jSONObject3 = null;
                try {
                    jSONObject2 = jSONObject.getJSONObject(next);
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    jSONObject2 = null;
                }
                if (next.length() > 5) {
                    next = next.substring(5);
                }
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("content");
                    if (strOptString == null || !strOptString.equals("gc_304")) {
                        try {
                            jSONObject3 = jSONObject2.getJSONObject("content");
                        } catch (JSONException e13) {
                            e13.printStackTrace();
                        }
                        if (jSONObject2.has("t")) {
                            try {
                                j12 = jSONObject2.getLong("t");
                            } catch (JSONException e14) {
                                e14.printStackTrace();
                                j12 = 0;
                            }
                        } else {
                            j12 = 0;
                        }
                        if (jSONObject3 != null) {
                            HashMap map = new HashMap();
                            try {
                                Iterator<String> itKeys2 = jSONObject3.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    String string = jSONObject3.getString(next2);
                                    if (next2 != null && string != null) {
                                        map.put(next2, string);
                                    }
                                }
                            } catch (JSONException e15) {
                                e15.printStackTrace();
                            }
                            linkedList.add(b(next, j12, map));
                        }
                    } else {
                        UTDBConfigEntity uTDBConfigEntity = new UTDBConfigEntity();
                        uTDBConfigEntity.setGroupname(next);
                        uTDBConfigEntity.set304Flag();
                        linkedList.add(uTDBConfigEntity);
                    }
                }
            }
        }
        return linkedList;
    }

    public static NetState d(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                return NetState.NET_NO;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                return type != 1 ? NetState.NET_2G : NetState.NET_WIFI;
            }
            try {
                switch (activeNetworkInfo.getSubtype()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                        return (TextUtils.isEmpty(simOperator) || !(simOperator.equals("46000") || simOperator.equals("46002"))) ? NetState.NET_3G : NetState.NET_2G;
                    case 4:
                    case 7:
                    case 11:
                    default:
                        return NetState.NET_2G;
                    case 13:
                        return NetState.NET_4G;
                }
            } catch (Exception e12) {
                e12.toString();
                return null;
            }
        } catch (Exception e13) {
            e13.toString();
            return null;
        }
    }
}
