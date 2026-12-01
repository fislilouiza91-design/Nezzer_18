package s;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f15705g = {"t", TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE, "action"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t.d f15710e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15706a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15707b = System.currentTimeMillis();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f15708c = new AtomicInteger(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicInteger f15709d = new AtomicInteger(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f15711f = null;

    public static String b(String str, String str2) {
        if (d.d.y(str)) {
            return "2";
        }
        return d.d.y(str2) ? "1" : SplashScreen.track.spmD;
    }

    @Override // s.a
    public final Object a() {
        JSONObject jSONObject = new JSONObject();
        String[] strArr = f15705g;
        for (int i10 = 0; i10 < 3; i10++) {
            String str = strArr[i10];
            Object obj = this.f15706a.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException e10) {
                    if (RDSClient.isDebug()) {
                        e10.toString();
                    }
                }
            } else if (obj != null && (obj instanceof a)) {
                try {
                    jSONObject.put(str, ((a) obj).a());
                } catch (JSONException e11) {
                    if (RDSClient.isDebug()) {
                        o.b.e("SEC_SDK-rds", e11);
                    }
                }
            }
        }
        return jSONObject;
    }
}
