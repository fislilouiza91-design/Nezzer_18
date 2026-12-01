package f70;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.common.io.net.akita.net.NetType;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lf70/d;", "Lva0/a;", "Lcom/alibaba/fastjson/JSONObject;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends va0.a<JSONObject> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String str) {
        super("mtop.ae.myae.size.tag.update", "mtop.ae.myae.size.tag.update", "1.0", NetType.POST);
        i.f(str, "fashionSizeCountry");
        putRequest("fashionSizeCountry", str);
    }
}
