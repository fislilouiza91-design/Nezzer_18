package hy1;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements iy1.b {
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // iy1.b
    public final String d(gy1.g gVar) {
        URL url;
        MtopNetworkProp mtopNetworkProp = gVar.a;
        tx1.a aVar = gVar.j.d;
        String str = gVar.b;
        SsrRequest ssrRequest = gVar.g;
        cy1.a aVarA = null;
        try {
            cy1.a.C0066a c0066a = new cy1.a.C0066a();
            c0066a.e = str;
            c0066a.n = mtopNetworkProp.reqAppKey;
            c0066a.o = mtopNetworkProp.authCode;
            c0066a.s = false;
            c0066a.j = mtopNetworkProp.retryTimes;
            EnvModeEnum envModeEnum = aVar.c;
            if (envModeEnum != null) {
                int i = ly1.a.C0124a.a[envModeEnum.ordinal()];
                if (i == 1) {
                    c0066a.p = 0;
                } else if (i == 2) {
                    c0066a.p = 1;
                } else if (i == 3 || i == 4) {
                    c0066a.p = 2;
                }
            }
            HashMap map = gVar.c;
            ConcurrentHashMap concurrentHashMap = aVar.y;
            Map<String, String> map2 = mtopNetworkProp.requestHeaders;
            boolean zIsEmpty = concurrentHashMap.isEmpty();
            Map<String, String> map3 = concurrentHashMap;
            if (zIsEmpty) {
                map3 = map2;
            } else if (map2 != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (!map2.containsKey(str2)) {
                        map2.put(str2, (String) entry.getValue());
                    }
                }
                map3 = map2;
            }
            Map<String, String> mapA = ly1.a.a(map, map3);
            if (map != null) {
                c0066a.r = (String) map.remove("api");
                if (TextUtils.isEmpty(Uri.parse(ssrRequest.url).getQuery())) {
                    url = yx1.a.b(ssrRequest.url, map);
                } else {
                    String strA = yx1.a.a(map);
                    if (TextUtils.isEmpty(strA)) {
                        url = null;
                    } else {
                        url = new URL(ssrRequest.url + "&" + strA);
                    }
                }
            } else {
                url = null;
            }
            String string = url == null ? ssrRequest.url : url.toString();
            if (string == null) {
                throw new IllegalArgumentException("url == null");
            }
            c0066a.a = string;
            if (mapA != null) {
                c0066a.c = mapA;
            }
            aVarA = c0066a.a();
            if (aVarA == null) {
                gVar.f = new SsrResponse.Builder().code(417).netErrorCode(417).retCode("SSER_NETWORK_REQUEST_CONVERT_ERROR").message("网络Request转换失败").build();
                ny1.a.b(gVar);
                return "STOP";
            }
            gVar.e = aVarA;
            gy1.b bVar = gVar.d;
            bVar.R = aVarA.a;
            aVarA.s = bVar.Q;
            return "CONTINUE";
        } catch (Throwable th) {
            TBSdkLog.e("ssr.AbstractSsrNetworkConverter", str, "[convert]convert Request failed!", th);
        }
    }

    @Override // ix1.c
    @NonNull
    public final String getName() {
        return "ssr.SsrNetworkConvertBeforeFilter";
    }
}
