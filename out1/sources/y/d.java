package y;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f16964j = {"com.taobao.taobao"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f16965k = {"com.tmall.wireless", "com.youku.phone", "com.huawei.hwvplayer.youku", "cn.damai"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16972g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16973h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16974i;

    public final void a(String str) {
        boolean z10;
        boolean z11;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c1.n.a();
            JSONObject jSONObject = new JSONObject(str);
            new File(Environment.getExternalStorageDirectory().getAbsolutePath(), jSONObject.optString("sdCopyPathCd", "/alipay/com.eg.android.AlipayGphone/")).getAbsolutePath();
            jSONObject.optString("hostUcmVersionsCd", CodeInputView.EMPTY_TEXT);
            Application application = a.f16949n;
            String[] strArr = f16965k;
            String[] strArr2 = f16964j;
            if (application != null) {
                String packageName = application.getPackageName();
                int i10 = 0;
                while (true) {
                    if (i10 >= 4) {
                        Application application2 = a.f16949n;
                        z10 = application2 == null && application2.getPackageName().equals(strArr2[0]);
                    } else if (!packageName.equals(strArr[i10])) {
                        i10++;
                    }
                }
            } else {
                Application application3 = a.f16949n;
                if (application3 == null) {
                }
            }
            jSONObject.optString("scLoadPolicyCd", z10 ? "sc_lshco" : CodeInputView.EMPTY_TEXT);
            jSONObject.optString("scCopyToSdcardCd", "true");
            Application application4 = a.f16949n;
            if (application4 != null) {
                application4.getPackageName().equals(strArr2[0]);
            }
            jSONObject.optString("thirtyUcmVersionsCd", CodeInputView.EMPTY_TEXT);
            jSONObject.optString("scPkgNames", "com.eg.android.AlipayGphone^^com.taobao.taobao");
            jSONObject.optString("scStillUpd", "true");
            Application application5 = a.f16949n;
            if (application5 != null) {
                String packageName2 = application5.getPackageName();
                int i11 = 0;
                while (true) {
                    if (i11 >= 4) {
                        Application application6 = a.f16949n;
                        z11 = application6 == null && application6.getPackageName().equals(strArr2[0]);
                    } else if (!packageName2.equals(strArr[i11])) {
                        i11++;
                    }
                }
            } else {
                Application application7 = a.f16949n;
                if (application7 == null) {
                }
            }
            jSONObject.optString("scWaitMilts", z11 ? "1" : "600000");
            this.f16966a = jSONObject.optString("u4FocusAutoPopupInputHostList", this.f16966a);
            this.f16967b = jSONObject.optString("ucPageTimerCount", this.f16967b);
            this.f16968c = jSONObject.optInt("cachePageNumber", this.f16968c);
            this.f16969d = jSONObject.optInt("discardableLimitBytes", 134217728);
            this.f16970e = jSONObject.optBoolean("discardableReleaseFreeAfterTimeSwitch", false);
            this.f16971f = jSONObject.optInt("discardableReleaseFreeAfterSecond", 60);
            this.f16972g = jSONObject.optInt("discardableReleaseFreeUntilByte", 8388608);
            jSONObject.optBoolean("discardableReleaseForAllocFailedSwitch", true);
            this.f16973h = jSONObject.optInt("grDiscardableLimitByte", 100663296);
            this.f16974i = jSONObject.optInt("grResourceCacheLimitByte", 100663296);
        } catch (Throwable unused) {
            c1.n.j("failed to parse uc params", str);
        }
    }
}
