package ns;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import kotlin.Pair;
import kotlin.collections.i0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static final JSONObject a(ReloginConfig reloginConfig) {
        return new JSONObject(i0.i(new Pair[]{new Pair("accountName", reloginConfig.accountName), new Pair("firstName", reloginConfig.firstName), new Pair("portraitUrl", reloginConfig.portraitUrl), new Pair("countryNum", reloginConfig.countryNum), new Pair("loginType", Integer.valueOf(reloginConfig.loginType)), new Pair("snsType", reloginConfig.snsType)}));
    }
}
