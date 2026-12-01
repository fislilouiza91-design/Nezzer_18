package kw;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkw/a;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "<init>", "()V", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends va0.a<JSONObject> {
    public a() {
        super("queryCoinNotDrawCount", "mtop.aliexpress.coin.not.draw.count.query", "1.0", NetType.GET);
        securitySignDegraded(true);
    }
}
