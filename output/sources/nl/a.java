package nl;

import com.taobao.accs.common.Constants;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, String> f63125a;

    public a(String str) {
        HashMap<String, String> map = new HashMap<>();
        this.f63125a = map;
        map.put(Constants.KEY_MODEL, "mediaAndroid");
        map.put("version", "4.2.0");
        map.put("sub_model", str);
        map.put("appKey", null);
        map.put("sdkType", "Android");
    }

    public final void a(String str, Object obj) {
        this.f63125a.put(str, String.valueOf(obj));
    }

    public final void b(Long l12, Integer num, String str, Long l13, Object obj) {
        a(ImageStatistics.KEY_TOTAL_TIME, l12);
        a("code", num);
        a("message", str);
        a("startDate", l13);
        a(TLogEventConst.PARAM_SESSION_ID, obj);
    }

    public final void c(Object obj, String str, Object obj2, Object obj3, Long l12) {
        Boolean bool = Boolean.FALSE;
        a(OfficialTabModelKey.NAMESPACE, obj);
        if (str != null) {
            a("requestId", str);
        }
        a("useHttpdns", bool);
        a("dir", obj2);
        a("name", obj3);
        a("uploadSize", l12);
    }
}
