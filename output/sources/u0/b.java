package u0;

import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.text.TextUtils;
import c1.d;
import c1.n;
import c1.p;
import com.taobao.ju.track.constants.Constants;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import r0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f70191v = "0";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f70190i = "0";
    public String online_v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f70188a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hashtable<String, ArrayList<String>> f70189b = new Hashtable<>();

    public static class a {
        public String appName;
        public String errorCode;
        public String path;
        public long seq;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f70192v;
    }

    public void addZcacheResConfig(String str, ArrayList<String> arrayList) {
        if (str == null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f70189b.put(str, arrayList);
        "ZcacheforDebug 新增zcache name:".concat(str);
        n.a();
    }

    public u0.a getAppInfo(String str) {
        if (isAvailableData()) {
            return (u0.a) this.f70188a.get(str);
        }
        return null;
    }

    public Map<String, u0.a> getAppsTable() {
        return this.f70188a;
    }

    public Hashtable<String, ArrayList<String>> getZcacheResConfig() {
        return this.f70189b;
    }

    public boolean isAllAppUpdated() {
        if (!isAvailableData()) {
            return true;
        }
        try {
            Iterator it = this.f70188a.entrySet().iterator();
            while (it.hasNext()) {
                u0.a aVar = (u0.a) ((Map.Entry) it.next()).getValue();
                if (aVar.status != v0.b.ZIP_REMOVED && aVar.f70183s != aVar.installedSeq) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isAvailableData() {
        ConcurrentHashMap concurrentHashMap = this.f70188a;
        return (concurrentHashMap == null || concurrentHashMap.isEmpty()) ? false : true;
    }

    public a isZcacheUrl(String str) {
        Hashtable<String, ArrayList<String>> hashtable = this.f70189b;
        if (hashtable == null) {
            return null;
        }
        try {
            String strB = d.b(p.c(str));
            for (Map.Entry<String, ArrayList<String>> entry : hashtable.entrySet()) {
                ArrayList<String> value = entry.getValue();
                String key = entry.getKey();
                if (value != null && value.contains(strB)) {
                    ConcurrentHashMap concurrentHashMap = this.f70188a;
                    u0.a aVar = (u0.a) concurrentHashMap.get(key);
                    if (concurrentHashMap != null && aVar != null) {
                        a aVar2 = new a();
                        aVar2.appName = aVar.name;
                        aVar2.f70192v = aVar.f70185v;
                        aVar2.path = g.getInstance().getZipResAbsolutePath(aVar, strB, false);
                        aVar2.seq = aVar.f70183s;
                        return aVar2;
                    }
                }
            }
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            n.a();
            return null;
        }
    }

    public void putAppInfo2Table(String str, u0.a aVar) {
        ConcurrentHashMap concurrentHashMap;
        if (str == null || aVar == null || aVar.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_REACT || aVar.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN || (concurrentHashMap = this.f70188a) == null) {
            return;
        }
        if (!concurrentHashMap.containsKey(str)) {
            concurrentHashMap.put(str, aVar);
            return;
        }
        u0.a aVar2 = (u0.a) concurrentHashMap.get(str);
        if (aVar.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE) {
            if (!aVar2.isOptional && aVar.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE) {
                aVar2.isOptional = true;
                return;
            } else {
                aVar2.status = v0.b.ZIP_REMOVED;
                aVar2.f70182f = aVar.f70182f;
                return;
            }
        }
        aVar2.f70182f = aVar.f70182f;
        long j12 = aVar2.f70183s;
        long j13 = aVar.f70183s;
        if (j12 > j13) {
            return;
        }
        aVar2.f70183s = j13;
        aVar2.f70185v = aVar.f70185v;
        aVar2.f70184t = aVar.f70184t;
        aVar2.f70186z = aVar.f70186z;
        aVar2.isOptional = aVar.isOptional;
        aVar2.isPreViewApp = aVar.isPreViewApp;
        ArrayList<String> arrayList = aVar.folders;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList<String> arrayList2 = aVar2.folders;
            if (arrayList2 != null) {
                arrayList2.size();
            }
            n.g();
            aVar2.folders = aVar.folders;
            aVar.folders.size();
            n.g();
        }
        if (!TextUtils.isEmpty(aVar.mappingUrl)) {
            aVar2.mappingUrl = aVar.mappingUrl;
        }
        long j14 = aVar.installedSeq;
        if (j14 > 0) {
            aVar2.installedSeq = j14;
        }
        if (aVar.installedVersion.equals(Constants.PARAM_OUTER_SPM_AB_OR_CD_NONE)) {
            return;
        }
        aVar2.installedVersion = aVar.installedVersion;
    }

    public void removeAppInfoFromTable(String str) {
        ConcurrentHashMap concurrentHashMap;
        if (str == null || (concurrentHashMap = this.f70188a) == null) {
            return;
        }
        concurrentHashMap.remove(str);
    }

    public void removeZcacheRes(String str) {
        if (str != null) {
            this.f70189b.remove(str);
            "ZcacheforDebug 删除zcache name:".concat(str);
            n.a();
        }
    }

    public void reset() {
        this.f70191v = "0";
        this.f70190i = "0";
        if (isAvailableData()) {
            this.f70188a.clear();
        }
        Hashtable<String, ArrayList<String>> hashtable = this.f70189b;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public void setZcacheResConfig(Hashtable<String, ArrayList<String>> hashtable) {
        Hashtable<String, ArrayList<String>> hashtable2 = this.f70189b;
        if (hashtable2 != null) {
            hashtable2.putAll(hashtable);
            if (n.e()) {
                if (hashtable != null) {
                    hashtable.size();
                }
                n.a();
            }
        }
    }
}
