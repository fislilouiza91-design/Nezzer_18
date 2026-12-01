package y;

import android.text.TextUtils;
import com.taobao.orange.OConstant;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f73634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Pattern f73635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f73636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Pattern f73637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f73638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Pattern f73639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f73640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Pattern f73641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f73642i;

    static {
        JSONObject jSONObject;
        boolean z12;
        try {
            String strD = c1.b.d("WVURLCacheDefault", "wv-data");
            if (!TextUtils.isEmpty(strD)) {
                try {
                    jSONObject = new JSONObject(strD);
                    z12 = true;
                } catch (JSONException unused) {
                    c1.n.g();
                    jSONObject = null;
                    z12 = false;
                }
                if (!z12) {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONObject.optInt(OConstant.DIMEN_FILE_LOCK, 0);
                    jSONObject.optInt("log");
                    jSONObject.optInt("statistics");
                    f73634a = jSONObject.optString("alidomain");
                    f73635b = null;
                }
            }
        } catch (Exception unused2) {
        }
        f73634a = "^https?:\\/\\/(([^/\\?#]+\\.)*((taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688)\\.com|(tb|tbcdn|weibo|mashort|mybank|ba\\.ugame\\.uc|game\\.uc)\\.cn|(fastidea|juzone)\\.(me|cc)|lwurl\\.to|taobao\\.net|tdd\\.la|yao\\.95095\\.com|tmall\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|juhs\\.me|xianyu\\.mobi)([\\?|#|/].*)?|go(/.*)?)$";
        f73635b = null;
        f73636c = "";
        f73637d = null;
        f73638e = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|web\\.chelaile\\.net)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc)([\\?|#|/|:].*)?)$";
        f73639f = null;
        f73640g = "";
        f73641h = null;
        f73642i = "0";
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f73641h == null) {
            if (TextUtils.isEmpty(f73640g)) {
                f73640g = "";
            }
            try {
                f73641h = Pattern.compile(f73640g, 2);
                c1.n.a();
            } catch (PatternSyntaxException e12) {
                e12.getMessage();
                c1.n.g();
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return f73641h.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f73637d == null) {
            if (TextUtils.isEmpty(f73636c)) {
                f73636c = "";
            }
            try {
                f73637d = Pattern.compile(f73636c, 2);
                c1.n.a();
            } catch (PatternSyntaxException e12) {
                e12.getMessage();
                c1.n.g();
            }
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return f73637d.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (f73639f == null) {
            if (TextUtils.isEmpty(f73638e)) {
                f73638e = "^((https?:)?\\/\\/([^/\\?#]+\\.)*((5317wan|wap\\.wandafilm|wrating|alipayobjects|(hft|\\w+app)\\.evergrande|mt\\.locojoy|cpa1\\.locojoy|miiee|imaijia)\\.com|(h5\\.edaijia|web\\.chelaile\\.net)\\.cn|(aliplay|ali\\.hk515)\\.net|tmall\\.pp\\.cc)([\\?|#|/|:].*)?)$";
            }
            try {
                f73639f = Pattern.compile(f73638e, 2);
                c1.n.a();
            } catch (PatternSyntaxException e12) {
                e12.getMessage();
                c1.n.g();
            }
        }
        try {
            Pattern pattern = f73639f;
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
        if (f73635b == null) {
            if (TextUtils.isEmpty(f73634a)) {
                f73634a = "^https?:\\/\\/(([^/\\?#]+\\.)*((taobao|tmall|juhuasuan|xiami|amap|taobaocdn|alipay|etao|alibaba|aliyun|alimama|weibo|tanx|laiwang|alicdn|mmstat|yunos|alibaba-inc|alitrip|aliloan|kanbox|wirlesshare|dingtalk|alimei|cnzz|kuaidadi|autonavi|m\\.yintai|polyinno|spdyidea|h5util|h5tool|5945i|miaostreet|1688)\\.com|(tb|tbcdn|weibo|mashort|mybank|ba\\.ugame\\.uc|game\\.uc)\\.cn|(fastidea|juzone)\\.(me|cc)|lwurl\\.to|taobao\\.net|tdd\\.la|yao\\.95095\\.com|tmall\\.hk|ahd\\.so|atb\\.so|mshare\\.cc|juhs\\.me|xianyu\\.mobi)([\\?|#|/].*)?|go(/.*)?)$";
            }
            try {
                f73635b = Pattern.compile(f73634a, 2);
                c1.n.a();
            } catch (PatternSyntaxException e12) {
                e12.getMessage();
                c1.n.g();
            }
        }
        try {
            Pattern pattern = f73635b;
            if (pattern != null) {
                return pattern.matcher(str).matches();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
