package y;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f73568j = {"com.taobao.taobao"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f73569k = {"com.tmall.wireless", "com.youku.phone", "com.huawei.hwvplayer.youku", "cn.damai"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f73570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f73571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f73572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f73573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f73574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f73576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f73577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f73578i;

    public final void a(String str) {
        boolean z12;
        boolean z13;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c1.n.a();
            JSONObject jSONObject = new JSONObject(str);
            new File(Environment.getExternalStorageDirectory().getAbsolutePath(), jSONObject.optString("sdCopyPathCd", "/alipay/com.eg.android.AlipayGphone/")).getAbsolutePath();
            jSONObject.optString("hostUcmVersionsCd", "");
            Application application = a.f73553n;
            String[] strArr = f73569k;
            String[] strArr2 = f73568j;
            if (application != null) {
                String packageName = application.getPackageName();
                int i12 = 0;
                while (true) {
                    if (i12 >= 4) {
                        Application application2 = a.f73553n;
                        z12 = application2 == null && application2.getPackageName().equals(strArr2[0]);
                    } else if (!packageName.equals(strArr[i12])) {
                        i12++;
                    }
                }
            } else {
                Application application3 = a.f73553n;
                if (application3 == null) {
                }
            }
            jSONObject.optString("scLoadPolicyCd", z12 ? "sc_lshco" : "");
            jSONObject.optString("scCopyToSdcardCd", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            Application application4 = a.f73553n;
            if (application4 != null) {
                application4.getPackageName().equals(strArr2[0]);
            }
            jSONObject.optString("thirtyUcmVersionsCd", "");
            jSONObject.optString("scPkgNames", "com.eg.android.AlipayGphone^^com.taobao.taobao");
            jSONObject.optString("scStillUpd", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            Application application5 = a.f73553n;
            if (application5 != null) {
                String packageName2 = application5.getPackageName();
                int i13 = 0;
                while (true) {
                    if (i13 >= 4) {
                        Application application6 = a.f73553n;
                        z13 = application6 == null && application6.getPackageName().equals(strArr2[0]);
                    } else if (!packageName2.equals(strArr[i13])) {
                        i13++;
                    }
                }
            } else {
                Application application7 = a.f73553n;
                if (application7 == null) {
                }
            }
            jSONObject.optString("scWaitMilts", z13 ? "1" : "600000");
            this.f73570a = jSONObject.optString("u4FocusAutoPopupInputHostList", this.f73570a);
            this.f73571b = jSONObject.optString("ucPageTimerCount", this.f73571b);
            this.f73572c = jSONObject.optInt("cachePageNumber", this.f73572c);
            this.f73573d = jSONObject.optInt("discardableLimitBytes", 134217728);
            this.f73574e = jSONObject.optBoolean("discardableReleaseFreeAfterTimeSwitch", false);
            this.f73575f = jSONObject.optInt("discardableReleaseFreeAfterSecond", 60);
            this.f73576g = jSONObject.optInt("discardableReleaseFreeUntilByte", 8388608);
            jSONObject.optBoolean("discardableReleaseForAllocFailedSwitch", true);
            this.f73577h = jSONObject.optInt("grDiscardableLimitByte", 100663296);
            this.f73578i = jSONObject.optInt("grResourceCacheLimitByte", 100663296);
        } catch (Throwable unused) {
            c1.n.j("failed to parse uc params", str);
        }
    }
}
