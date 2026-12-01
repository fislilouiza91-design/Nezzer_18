package y;

import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f17030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Pattern f17031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f17032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Pattern f17033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f17034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Pattern f17035f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f17036g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Pattern f17037h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f17038i;

    static {
        JSONObject jSONObject;
        boolean z10;
        try {
            String strD = c1.b.d("WVURLCacheDefault", "wv-data");
            if (!TextUtils.isEmpty(strD)) {
                try {
                    jSONObject = new JSONObject(strD);
                    z10 = true;
                } catch (JSONException unused) {
                    c1.n.g();
                    jSONObject = null;
                    z10 = false;
                }
                if (!z10) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject.optInt("lock", 0);
                    jSONObject.optInt("log");
                    jSONObject.optInt("statistics");
                    f17030a = jSONObject.optString("alidomain");
                    f17031b = null;
                }
            }
        } catch (Exception unused2) {
        }
        f17030a = "^https?:\\/\\/(([^/\\?#]+\\.)*((taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688)\\.com|(tb|tbcdn|weibo|mashort|mybank|ba\\.ugame\\.uc|game\\.uc)\\.cn|(fastidea|juzone)\\.(me|cc)|lwurl\\.to|taobao\\.net|tdd\\.la|yao\\.95095\\.com|tmall\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|juhs\\.me|xianyu\\.mobi)([\\?|#|/].*)?|go(/.*)?)$";
        f17031b = null;
        f17032c = CodeInputView.EMPTY_TEXT;
        f17033d = null;
        f17034e = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|web\\.chelaile\\.net)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc)([\\?|#|/|:].*)?)$";
        f17035f = null;
        f17036g = CodeInputView.EMPTY_TEXT;
        f17037h = null;
        f17038i = SplashScreen.track.spmD;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f17037h == null) {
            if (TextUtils.isEmpty(f17036g)) {
                f17036g = CodeInputView.EMPTY_TEXT;
            }
            try {
                f17037h = Pattern.compile(f17036g, 2);
                c1.n.a();
            } catch (PatternSyntaxException e10) {
                e10.getMessage();
                c1.n.g();
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return f17037h.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f17033d == null) {
            if (TextUtils.isEmpty(f17032c)) {
                f17032c = CodeInputView.EMPTY_TEXT;
            }
            try {
                f17033d = Pattern.compile(f17032c, 2);
                c1.n.a();
            } catch (PatternSyntaxException e10) {
                e10.getMessage();
                c1.n.g();
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return f17033d.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f17035f == null) {
            if (TextUtils.isEmpty(f17034e)) {
                f17034e = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|web\\.chelaile\\.net)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc)([\\?|#|/|:].*)?)$";
            }
            try {
                f17035f = Pattern.compile(f17034e, 2);
                c1.n.a();
            } catch (PatternSyntaxException e10) {
                e10.getMessage();
                c1.n.g();
            }
        }
        try {
            Pattern pattern = f17035f;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f17031b == null) {
            if (TextUtils.isEmpty(f17030a)) {
                f17030a = "^https?:\\/\\/(([^/\\?#]+\\.)*((taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688)\\.com|(tb|tbcdn|weibo|mashort|mybank|ba\\.ugame\\.uc|game\\.uc)\\.cn|(fastidea|juzone)\\.(me|cc)|lwurl\\.to|taobao\\.net|tdd\\.la|yao\\.95095\\.com|tmall\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|juhs\\.me|xianyu\\.mobi)([\\?|#|/].*)?|go(/.*)?)$";
            }
            try {
                f17031b = Pattern.compile(f17030a, 2);
                c1.n.a();
            } catch (PatternSyntaxException e10) {
                e10.getMessage();
                c1.n.g();
            }
        }
        try {
            Pattern pattern = f17031b;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
