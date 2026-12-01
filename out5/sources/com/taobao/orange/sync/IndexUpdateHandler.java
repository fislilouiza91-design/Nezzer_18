package com.taobao.orange.sync;

import android.text.TextUtils;
import androidx.credentials.d1;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IndexUpdateHandler {
    private static final long CHECK_INDEX_UPD_INTERVAL = 20000;
    static final String TAG = "IndexUpdateHandler";
    private static boolean disableTaobaoClientIndexCheckUpd = true;
    private static volatile long lastIndexUpdTime;
    static final Set<IndexUpdateInfo> mCurIndexUpdInfo = new HashSet();

    public static class IndexUpdateInfo implements Serializable {
        static final String SYNC_KEY_BASE_VERSION = "baseVersion";
        static final String SYNC_KEY_CDN = "cdn";
        static final String SYNC_KEY_MD5 = "md5";
        static final String SYNC_KEY_PROTOCOL = "protocol";
        static final String SYNC_KEY_RESOURCEID = "resourceId";
        public String baseVersion;
        public String cdn;
        public String md5;
        public String protocol;
        public String resourceId;

        public boolean checkValid() {
            if (!TextUtils.isEmpty(this.cdn) && !TextUtils.isEmpty(this.resourceId) && !TextUtils.isEmpty(this.md5)) {
                return true;
            }
            OLog.w(IndexUpdateHandler.TAG, "lack param", new Object[0]);
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            IndexUpdateInfo indexUpdateInfo = (IndexUpdateInfo) obj;
            if (this.cdn.equals(indexUpdateInfo.cdn) && this.resourceId.equals(indexUpdateInfo.resourceId)) {
                return this.md5.equals(indexUpdateInfo.md5);
            }
            return false;
        }

        public int hashCode() {
            return this.md5.hashCode() + d1.a(this.cdn.hashCode() * 31, 31, this.resourceId);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("IndexUpdateInfo{cdn='");
            sb.append(this.cdn);
            sb.append("', resourceId='");
            sb.append(this.resourceId);
            sb.append("', md5='");
            sb.append(this.md5);
            sb.append("', protocol='");
            sb.append(this.protocol);
            sb.append("', baseVersion='");
            return a0.b(sb, this.baseVersion, "'}");
        }
    }

    public static void checkIndexUpdate(final String str, final String str2) {
        if (AndroidUtil.isTaobaoPackage(GlobalOrange.context) && disableTaobaoClientIndexCheckUpd) {
            OLog.w(TAG, "checkIndexUpdate skip as in com.taobao.taobao package", new Object[0]);
            return;
        }
        synchronized (IndexUpdateHandler.class) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - lastIndexUpdTime <= CHECK_INDEX_UPD_INTERVAL) {
                    OLog.w(TAG, "checkIndexUpdate too frequently, interval should more than 20s", new Object[0]);
                    return;
                }
                lastIndexUpdTime = jCurrentTimeMillis;
                OLog.i(TAG, "checkIndexUpdate", OConstant.DIMEN_INDEX_UPDATE_APP_INDEX_VERSION, str, "versionIndexVersion", str2);
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.IndexUpdateHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IndexUpdateHandler.updateIndex(new BaseAuthRequest<String>(null, false, GlobalOrange.indexDiff == 0 ? OConstant.REQTYPE_INDEX_UPDATE : OConstant.REQTYPE_PROBE_UPDATE) { // from class: com.taobao.orange.sync.IndexUpdateHandler.1.1
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Map<String, String> getReqParams() {
                                HashMap map = new HashMap();
                                map.put(OConstant.KEY_CLIENTAPPINDEXVERSION, str);
                                map.put(OConstant.KEY_CLIENTVERSIONINDEXVERSION, str2);
                                return map;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String getReqPostBody() {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String parseResContent(String str3) {
                                return str3;
                            }
                        }.syncRequest(), true);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static IndexUpdateInfo parseIndexUpdInfo(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z) {
            return (IndexUpdateInfo) JSON.parseObject(str, IndexUpdateInfo.class);
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit == null) {
            return null;
        }
        IndexUpdateInfo indexUpdateInfo = new IndexUpdateInfo();
        for (String str2 : strArrSplit) {
            if (str2 != null) {
                String strSubstring = str2.substring(str2.indexOf("=") + 1);
                if (str2.startsWith("cdn")) {
                    indexUpdateInfo.cdn = strSubstring.trim();
                } else if (str2.startsWith("md5")) {
                    indexUpdateInfo.md5 = strSubstring.trim();
                } else if (str2.startsWith("resourceId")) {
                    indexUpdateInfo.resourceId = strSubstring.trim();
                } else if (str2.startsWith("protocol")) {
                    indexUpdateInfo.protocol = strSubstring;
                } else if (str2.startsWith("baseVersion")) {
                    indexUpdateInfo.baseVersion = strSubstring.trim();
                }
            }
        }
        return indexUpdateInfo;
    }

    public static void updateIndex(String str, boolean z) {
        try {
            IndexUpdateInfo indexUpdInfo = parseIndexUpdInfo(str, z);
            if (indexUpdInfo == null || !indexUpdInfo.checkValid()) {
                return;
            }
            Set<IndexUpdateInfo> set = mCurIndexUpdInfo;
            synchronized (set) {
                try {
                    if (!set.add(indexUpdInfo)) {
                        if (OLog.isPrintLog(0)) {
                            OLog.v(TAG, "updateIndex is ongoing", new Object[0]);
                        }
                        return;
                    }
                    if (OLog.isPrintLog(2)) {
                        OLog.i(TAG, "updateIndex", indexUpdInfo);
                    }
                    GlobalOrange.schema = OConstant.HTTPS.equalsIgnoreCase(indexUpdInfo.protocol) ? OConstant.HTTPS : OConstant.HTTP;
                    ConfigCenter.getInstance().updateIndex(indexUpdInfo);
                    synchronized (set) {
                        set.remove(indexUpdInfo);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            OLog.e(TAG, "updateIndex", th2, new Object[0]);
        }
    }
}
