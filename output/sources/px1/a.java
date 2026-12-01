package px1;

import anetwork.network.cache.RpcCache;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface a {
    String a(hx1.a aVar);

    String b(String str);

    boolean c(cy1.a aVar);

    boolean d(cy1.a aVar, Map<String, List<String>> map);

    boolean e(String str, String str2, MtopResponse mtopResponse);

    RpcCache f(String str, String str2, String str3);
}
