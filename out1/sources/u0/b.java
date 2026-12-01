package u0;

import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.text.TextUtils;
import c1.d;
import c1.n;
import c1.p;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import r0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f16288v = SplashScreen.track.spmD;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f16287i = SplashScreen.track.spmD;
    public String online_v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f16285a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hashtable<String, ArrayList<String>> f16286b = new Hashtable<>();

    public static class a {
        public String appName;
        public String errorCode;
        public String path;
        public long seq;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f16289v;
    }

    public void addZcacheResConfig(String str, ArrayList<String> arrayList) {
        if (str == null || arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f16286b.put(str, arrayList);
        "ZcacheforDebug 新增zcache name:".concat(str);
        n.a();
    }

    public u0.a getAppInfo(String str) {
        if (isAvailableData()) {
            return (u0.a) this.f16285a.get(str);
        }
        return null;
    }

    public Map<String, u0.a> getAppsTable() {
        return this.f16285a;
    }

    public Hashtable<String, ArrayList<String>> getZcacheResConfig() {
        return this.f16286b;
    }

    public boolean isAllAppUpdated() {
        if (!isAvailableData()) {
            return true;
        }
        try {
            Iterator it = this.f16285a.entrySet().iterator();
            while (it.hasNext()) {
                u0.a aVar = (u0.a) ((Map.Entry) it.next()).getValue();
                if (aVar.status != v0.b.ZIP_REMOVED && aVar.f16280s != aVar.installedSeq) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isAvailableData() {
        ConcurrentHashMap concurrentHashMap = this.f16285a;
        return (concurrentHashMap == null || concurrentHashMap.isEmpty()) ? false : true;
    }

    public a isZcacheUrl(String str) {
        Hashtable<String, ArrayList<String>> hashtable = this.f16286b;
        if (hashtable == null) {
            return null;
        }
        try {
            String strB = d.b(p.c(str));
            for (Map.Entry<String, ArrayList<String>> entry : hashtable.entrySet()) {
                ArrayList<String> value = entry.getValue();
                String key = entry.getKey();
                if (value != null && value.contains(strB)) {
                    ConcurrentHashMap concurrentHashMap = this.f16285a;
                    u0.a aVar = (u0.a) concurrentHashMap.get(key);
                    if (concurrentHashMap != null && aVar != null) {
                        a aVar2 = new a();
                        aVar2.appName = aVar.name;
                        aVar2.f16289v = aVar.f16282v;
                        aVar2.path = g.getInstance().getZipResAbsolutePath(aVar, strB, false);
                        aVar2.seq = aVar.f16280s;
                        return aVar2;
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            n.a();
            return null;
        }
    }

    public void putAppInfo2Table(String str, u0.a aVar) {
        ConcurrentHashMap concurrentHashMap;
        if (str == null || aVar == null || aVar.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_REACT || aVar.getAppType() == ZipAppTypeEnum.ZIP_APP_TYPE_UNKNOWN || (concurrentHashMap = this.f16285a) == null) {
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
                aVar2.f16279f = aVar.f16279f;
                return;
            }
        }
        aVar2.f16279f = aVar.f16279f;
        long j10 = aVar2.f16280s;
        long j11 = aVar.f16280s;
        if (j10 > j11) {
            return;
        }
        aVar2.f16280s = j11;
        aVar2.f16282v = aVar.f16282v;
        aVar2.f16281t = aVar.f16281t;
        aVar2.f16283z = aVar.f16283z;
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
        long j12 = aVar.installedSeq;
        if (j12 > 0) {
            aVar2.installedSeq = j12;
        }
        if (aVar.installedVersion.equals("0.0")) {
            return;
        }
        aVar2.installedVersion = aVar.installedVersion;
    }

    public void removeAppInfoFromTable(String str) {
        ConcurrentHashMap concurrentHashMap;
        if (str == null || (concurrentHashMap = this.f16285a) == null) {
            return;
        }
        concurrentHashMap.remove(str);
    }

    public void removeZcacheRes(String str) {
        if (str != null) {
            this.f16286b.remove(str);
            "ZcacheforDebug 删除zcache name:".concat(str);
            n.a();
        }
    }

    public void reset() {
        this.f16288v = SplashScreen.track.spmD;
        this.f16287i = SplashScreen.track.spmD;
        if (isAvailableData()) {
            this.f16285a.clear();
        }
        Hashtable<String, ArrayList<String>> hashtable = this.f16286b;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public void setZcacheResConfig(Hashtable<String, ArrayList<String>> hashtable) {
        Hashtable<String, ArrayList<String>> hashtable2 = this.f16286b;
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
