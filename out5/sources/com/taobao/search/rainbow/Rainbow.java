package com.taobao.search.rainbow;

import android.app.Application;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.android.agoo.message.MessageService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Rainbow {
    private static final String CFG_CONTENT = "content";
    private static final String CFG_VERSION = "version";
    private static final int DEFAULT_BUCKET = 0;
    private static final String GROUP_NAME = "search_abtest";
    private static final String KEY_BUCKETS = "buckets";
    private static final String KEY_BUCKET_CONFIG = "this_group_config";
    private static final String KEY_BUCKET_CONFIG_VALUES = "values";
    private static final String KEY_DISABLE_STAT = "disableStat";
    private static final String KEY_END = "end";
    private static final String KEY_ID = "id";
    private static final String KEY_NAME = "name";
    private static final String KEY_START = "start";
    private static final String PREFIX_TESTNAME = "tbAndroid";
    private static final String SUFFIX_BETA = "_beta";
    private static BigInteger bi100 = new BigInteger(MessageService.MSG_DB_COMPLETE);
    private static String sAppVersion = null;
    private static Application sApplication = null;
    private static Map<String, BucketDO> sBucketTable = null;
    private static TestcaseConfigProvider sConfigProvider = null;
    private static boolean sIsBetaVersion = false;
    private static boolean sIsForceHit = false;
    private static String sUtdid;

    public static final class OrangeConfigProvider implements TestcaseConfigProvider {
        private OrangeConfigProvider() {
        }

        @Override // com.taobao.search.rainbow.Rainbow.TestcaseConfigProvider
        public String getConfigContent() {
            return OrangeConfig.getInstance().getConfig(Rainbow.GROUP_NAME, "content", "");
        }

        @Override // com.taobao.search.rainbow.Rainbow.TestcaseConfigProvider
        public String getConfigVersion() {
            return OrangeConfig.getInstance().getConfig(Rainbow.GROUP_NAME, "version", "");
        }
    }

    public interface TestcaseConfigProvider {
        String getConfigContent();

        String getConfigVersion();
    }

    public static void clearCache() {
        Map<String, BucketDO> map = sBucketTable;
        if (map != null) {
            map.clear();
        }
        RainbowCache.clear();
    }

    private static final void ensureConfigProvider() {
        if (sConfigProvider == null) {
            sConfigProvider = new OrangeConfigProvider();
        }
    }

    private static final BucketDO findBucketFromCache(String str) {
        String strFixupTestName = fixupTestName(str);
        if (sBucketTable == null) {
            sBucketTable = new HashMap();
        }
        if (sBucketTable.containsKey(strFixupTestName)) {
            return sBucketTable.get(strFixupTestName);
        }
        BucketDO bucketDORetrieveBucket = RainbowCache.retrieveBucket(strFixupTestName);
        if (bucketDORetrieveBucket == null) {
            return null;
        }
        sBucketTable.put(strFixupTestName, bucketDORetrieveBucket);
        return bucketDORetrieveBucket;
    }

    private static JSONObject fixForceHitTestnames(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2.put(fixupTestName(next), jSONObject.optJSONObject(next));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject2;
    }

    private static final String fixupTestName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith(PREFIX_TESTNAME)) {
            str = PREFIX_TESTNAME.concat(str);
        }
        return sIsBetaVersion ? d.b(str, SUFFIX_BETA) : str;
    }

    public static void forceHit(String str) {
        JSONObject jSONObjectFixForceHitTestnames;
        RainbowCache.purgeLocalBuckets();
        Map<String, BucketDO> map = sBucketTable;
        if (map != null) {
            map.clear();
        }
        if (TextUtils.isEmpty(str)) {
            sIsForceHit = false;
            return;
        }
        JSONObject jSONObject = null;
        try {
            jSONObjectFixForceHitTestnames = fixForceHitTestnames(new JSONObject(str));
        } catch (JSONException unused) {
            jSONObjectFixForceHitTestnames = null;
        }
        if (jSONObjectFixForceHitTestnames == null || jSONObjectFixForceHitTestnames.length() == 0) {
            return;
        }
        sIsForceHit = true;
        ensureConfigProvider();
        try {
            jSONObject = new JSONObject(sConfigProvider.getConfigContent());
        } catch (JSONException unused2) {
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                BucketDO bucketDOSelectBucket = selectBucket(jSONObjectOptJSONObject, next, md5IntMod100(d.b(TextUtils.isEmpty(sUtdid) ? "" : sUtdid.trim(), next)));
                JSONObject jSONObjectOptJSONObject2 = jSONObjectFixForceHitTestnames.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                    bucketDOSelectBucket = forceSelectBucket(jSONObjectOptJSONObject, next, jSONObjectOptJSONObject2);
                }
                if (sBucketTable == null) {
                    sBucketTable = new HashMap();
                }
                sBucketTable.put(next, bucketDOSelectBucket);
                RainbowCache.persistBucket(next, bucketDOSelectBucket);
            }
        }
    }

    private static BucketDO forceSelectBucket(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        String strOptString = jSONObject2.optString("name");
        String strOptString2 = jSONObject2.optString("id");
        BucketDO bucketDO = new BucketDO();
        bucketDO.testname = str;
        bucketDO.shouldStat = !TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, jSONObject.optString(KEY_DISABLE_STAT));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(KEY_BUCKETS);
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (TextUtils.equals(jSONObjectOptJSONObject.optString("name"), strOptString) && TextUtils.equals(jSONObjectOptJSONObject.optString("id"), strOptString2)) {
                parseBucket(jSONObjectOptJSONObject, bucketDO);
                return bucketDO;
            }
        }
        return bucketDO;
    }

    public static Application getApplication() {
        return sApplication;
    }

    public static String getBucketIdsFromCache() {
        if (sBucketTable == null) {
            sBucketTable = new HashMap();
        }
        Map<String, BucketDO> mapRetrieveBuckets = RainbowCache.retrieveBuckets();
        StringBuilder sb = new StringBuilder();
        String str = "";
        for (Map.Entry<String, BucketDO> entry : mapRetrieveBuckets.entrySet()) {
            String key = entry.getKey();
            BucketDO value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                sBucketTable.put(key, value);
                if (value.shouldStat) {
                    sb.append(str);
                    sb.append(value.id);
                    str = ",";
                }
            }
        }
        return sb.toString();
    }

    public static Map<String, String> getGroupConfigFromCache(String str) {
        BucketDO bucketDOFindBucketFromCache = findBucketFromCache(str);
        if (bucketDOFindBucketFromCache == null) {
            return null;
        }
        return bucketDOFindBucketFromCache.config;
    }

    public static String getTestBucketIDFromCache(String str) {
        String strFixupTestName = fixupTestName(str);
        if (sBucketTable == null) {
            sBucketTable = new HashMap();
        }
        if (sBucketTable.containsKey(strFixupTestName)) {
            return sBucketTable.get(strFixupTestName).shouldStat ? sBucketTable.get(strFixupTestName).id : "";
        }
        BucketDO bucketDORetrieveBucket = RainbowCache.retrieveBucket(strFixupTestName);
        if (bucketDORetrieveBucket == null || !bucketDORetrieveBucket.shouldStat) {
            return "";
        }
        sBucketTable.put(strFixupTestName, bucketDORetrieveBucket);
        return bucketDORetrieveBucket.id;
    }

    public static String getTestValueFromCache(String str) {
        BucketDO bucketDOFindBucketFromCache = findBucketFromCache(str);
        return bucketDOFindBucketFromCache == null ? "" : bucketDOFindBucketFromCache.name;
    }

    public static void init(String str, String str2, Application application) {
        sAppVersion = str;
        sUtdid = str2;
        sApplication = application;
        sIsBetaVersion = initVersion(str);
    }

    private static final boolean initVersion(String str) {
        return !TextUtils.isEmpty(str) && str.split("\\.").length > 3;
    }

    public static String loadTestValueFromConfig(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectFixForceHitTestnames;
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(sUtdid)) {
            return "";
        }
        ensureConfigProvider();
        String strFixupTestName = fixupTestName(str);
        String configVersion = sConfigProvider.getConfigVersion();
        String strRetrieveConfigVersion = RainbowCache.retrieveConfigVersion();
        if (TextUtils.isEmpty(configVersion) || !TextUtils.equals(configVersion, strRetrieveConfigVersion)) {
            Map<String, BucketDO> map = sBucketTable;
            if (map != null) {
                map.clear();
            }
        } else {
            Map<String, BucketDO> map2 = sBucketTable;
            if (map2 != null && map2.containsKey(strFixupTestName)) {
                String str2 = sBucketTable.get(strFixupTestName) == null ? "" : sBucketTable.get(strFixupTestName).name;
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        String configContent = sConfigProvider.getConfigContent();
        if (TextUtils.isEmpty(configContent)) {
            return getTestValueFromCache(str);
        }
        try {
            jSONObject = new JSONObject(configContent);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return getTestValueFromCache(str);
        }
        String strRetrieveAppVersion = RainbowCache.retrieveAppVersion();
        if (!TextUtils.isEmpty(strRetrieveAppVersion) && !TextUtils.equals(strRetrieveAppVersion, sAppVersion)) {
            RainbowCache.purgeLocalBuckets();
            Map<String, BucketDO> map3 = sBucketTable;
            if (map3 != null) {
                map3.clear();
            }
        }
        RainbowCache.persistAppVersion(sAppVersion);
        RainbowCache.persistConfigVersion(configVersion);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(strFixupTestName);
        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() == 0) {
            return getTestValueFromCache(str);
        }
        BucketDO bucketDOSelectBucket = selectBucket(jSONObjectOptJSONObject2, strFixupTestName, md5IntMod100(d.b(TextUtils.isEmpty(sUtdid) ? "" : sUtdid.trim(), strFixupTestName)));
        if (sIsForceHit && (jSONObjectFixForceHitTestnames = fixForceHitTestnames(RainbowCache.retrieveForceHitConfig())) != null && !jSONObjectFixForceHitTestnames.isNull(strFixupTestName) && (jSONObjectOptJSONObject = jSONObjectFixForceHitTestnames.optJSONObject(strFixupTestName)) != null) {
            bucketDOSelectBucket = forceSelectBucket(jSONObjectOptJSONObject2, strFixupTestName, jSONObjectOptJSONObject);
        }
        if (bucketDOSelectBucket == null) {
            return "";
        }
        updateMemoryCache(strFixupTestName, bucketDOSelectBucket);
        RainbowCache.persistBucket(strFixupTestName, bucketDOSelectBucket);
        return sBucketTable.containsKey(strFixupTestName) ? sBucketTable.get(strFixupTestName).name : "";
    }

    private static final int md5IntMod100(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            byte[] bArr = new byte[8];
            for (int i = 0; i < 8; i++) {
                bArr[i] = bArrDigest[i];
            }
            return new BigInteger(1, bArr).mod(bi100).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    private static void parseBucket(JSONObject jSONObject, BucketDO bucketDO) {
        JSONObject jSONObjectOptJSONObject;
        bucketDO.name = jSONObject.optString("name");
        bucketDO.id = jSONObject.optString("id");
        if (jSONObject.isNull(KEY_BUCKET_CONFIG) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(KEY_BUCKET_CONFIG)) == null || jSONObjectOptJSONObject.isNull(KEY_BUCKET_CONFIG_VALUES)) {
            return;
        }
        bucketDO.config = parseBucketConfig(jSONObjectOptJSONObject.optJSONObject(KEY_BUCKET_CONFIG_VALUES));
    }

    private static Map<String, String> parseBucketConfig(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject.isNull(next)) {
                map.put(next, jSONObject.optString(next));
            }
        }
        return map;
    }

    private static BucketDO selectBucket(JSONObject jSONObject, String str, int i) {
        BucketDO bucketDO = new BucketDO();
        bucketDO.testname = str;
        bucketDO.shouldStat = !TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, jSONObject.optString(KEY_DISABLE_STAT));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(KEY_BUCKETS);
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            int iOptInt = jSONObjectOptJSONObject.optInt("start", -1);
            int iOptInt2 = jSONObjectOptJSONObject.optInt(KEY_END, -1);
            if (iOptInt <= 0 && iOptInt2 >= 99) {
                bucketDO.shouldStat = false;
            }
            if (i >= iOptInt && i <= iOptInt2) {
                parseBucket(jSONObjectOptJSONObject, bucketDO);
                return bucketDO;
            }
        }
        return null;
    }

    public static void setConfigProvider(TestcaseConfigProvider testcaseConfigProvider) {
        sConfigProvider = testcaseConfigProvider;
    }

    public static void updateConfig() {
        OrangeConfig.getInstance().getConfig(GROUP_NAME, "content", "");
        OrangeConfig.getInstance().getConfig(GROUP_NAME, "version", "");
    }

    private static final void updateMemoryCache(String str, BucketDO bucketDO) {
        if (sBucketTable == null) {
            sBucketTable = new HashMap();
        }
        sBucketTable.put(str, bucketDO);
    }
}
