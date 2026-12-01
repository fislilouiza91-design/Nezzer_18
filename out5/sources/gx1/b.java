package gx1;

import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import com.facebook.m;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.cache.domain.ApiCacheDo;
import mtopsdk.mtop.cache.domain.AppConfigDo;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static String c = "";
    public static b d;
    public final ConcurrentHashMap<String, ApiCacheDo> a = new ConcurrentHashMap<>();
    public HashSet b = new HashSet();

    public static b c() {
        if (d == null) {
            synchronized (b.class) {
                try {
                    if (d == null) {
                        d = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    public static void e(@NonNull String str, @NonNull ApiCacheDo apiCacheDo) {
        byte b;
        if (str != null) {
            for (String str2 : str.split(",")) {
                try {
                    if ("of=on".equalsIgnoreCase(str2)) {
                        apiCacheDo.offline = true;
                    } else if ("private=false".equalsIgnoreCase(str2)) {
                        apiCacheDo.privateScope = false;
                    } else if (str2.contains("kt=")) {
                        switch (str2.substring(3)) {
                            case "ALL":
                                b = 0;
                                break;
                            case "EXC":
                                b = 3;
                                break;
                            case "INC":
                                b = 2;
                                break;
                            case "NONE":
                                b = 1;
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            apiCacheDo.cacheKeyType = "ALL";
                        } else if (b == 1) {
                            apiCacheDo.cacheKeyType = "NONE";
                        } else if (b == 2) {
                            apiCacheDo.cacheKeyType = "INC";
                        } else if (b == 3) {
                            apiCacheDo.cacheKeyType = "EXC";
                        }
                    } else {
                        if (str2.contains("ks=")) {
                            apiCacheDo.cacheKeyItems = Arrays.asList(str2.substring(3).split("\\|"));
                        }
                        apiCacheDo.cacheControlHeader = str;
                    }
                } catch (Exception unused) {
                    TBSdkLog.i("mtopsdk.AppConfigManager", null, m.c("[parseCacheControlHeader] parse item in CacheControlHeader error.item =", str2, ",CacheControlHeader=", str));
                }
            }
        }
    }

    public final void a(String str, ApiCacheDo apiCacheDo) {
        if (c3.c(str)) {
            return;
        }
        if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.b("mtopsdk.AppConfigManager", null, "[addApiCacheDoToGroup] apiCacheDo:" + apiCacheDo);
        }
        this.a.put(str, apiCacheDo);
    }

    public final ApiCacheDo b(String str) {
        if (c3.c(str)) {
            return null;
        }
        return this.a.get(str);
    }

    public final boolean d(@NonNull String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clientCache");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("clientCacheAppConfList")) != null) {
                for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(length);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString("api");
                        String strOptString2 = jSONObjectOptJSONObject2.optString(MtopJSBridge.MtopJSParam.V);
                        String strOptString3 = jSONObjectOptJSONObject2.optString("block");
                        String strB = c3.b(strOptString, strOptString2);
                        ApiCacheDo apiCacheDoB = c().b(strB);
                        if (apiCacheDoB != null) {
                            apiCacheDoB.blockName = strOptString3;
                        } else {
                            c().a(strB, new ApiCacheDo(strOptString, strOptString2, strOptString3));
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("unit");
                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("tradeUnitApiList")) != null) {
                    HashSet hashSet = new HashSet();
                    for (int length2 = jSONArrayOptJSONArray2.length() - 1; length2 >= 0; length2--) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(length2);
                        if (jSONObjectOptJSONObject4 != null) {
                            hashSet.add(c3.b(jSONObjectOptJSONObject4.optString("api"), jSONObjectOptJSONObject4.optString(MtopJSBridge.MtopJSParam.V)));
                        }
                    }
                    this.b = hashSet;
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.AppConfigManager", str2, "[parseAppConfig]parse appConf node error.", e);
            return false;
        }
    }

    public final void f(tx1.a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            File file = new File(aVar.e.getExternalFilesDir(null).getAbsoluteFile() + "/mtop");
            AppConfigDo appConfigDo = (AppConfigDo) mtopsdk.common.util.c.h(file, "appConf");
            if (appConfigDo != null && c3.e(appConfigDo.appConf) && appConfigDo.appConfigVersion > aVar.o) {
                synchronized (aVar.p) {
                    try {
                        if (appConfigDo.appConfigVersion > aVar.o && c().d(appConfigDo.appConf, "")) {
                            aVar.o = appConfigDo.appConfigVersion;
                            TBSdkLog.g("mtopsdk.AppConfigManager", null, "[reloadAppConfig] reload appConf succeed. appConfVersion=" + aVar.o);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Map map = (Map) mtopsdk.common.util.c.h(file, "apiCacheConf");
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    ApiCacheDo apiCacheDo = (ApiCacheDo) entry.getValue();
                    ApiCacheDo apiCacheDo2 = this.a.get(str);
                    if (apiCacheDo2 == null) {
                        this.a.put(str, apiCacheDo);
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.AppConfigManager", null, "[reloadAppConfig] add apiCacheDo config,apiKey=" + str);
                        }
                    } else if (!apiCacheDo2.equals(apiCacheDo)) {
                        apiCacheDo2.cacheControlHeader = apiCacheDo.cacheControlHeader;
                        apiCacheDo2.privateScope = apiCacheDo.privateScope;
                        apiCacheDo2.offline = apiCacheDo.offline;
                        apiCacheDo2.cacheKeyType = apiCacheDo.cacheKeyType;
                        apiCacheDo2.cacheKeyItems = apiCacheDo.cacheKeyItems;
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.AppConfigManager", null, "[reloadAppConfig] update apiCacheDo config,apiKey=" + str);
                        }
                    }
                }
            }
        } catch (Exception unused) {
            TBSdkLog.d("mtopsdk.AppConfigManager", null, "[reloadAppConfig] reload appConf file error.");
        }
    }
}
