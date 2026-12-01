package ia;

import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IAVFSCache f14010b;

    public final boolean a() {
        AVFSCache aVFSCacheCacheForModule;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397123913")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-397123913", new Object[]{this})).booleanValue();
        }
        if (this.f14010b == null && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule("aesearch_rcmd_data_cache", false)) != null) {
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = 3145728L;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
            this.f14010b = aVFSCacheCacheForModule.getFileCache();
        }
        return this.f14010b != null;
    }

    public final boolean b(String str) {
        String str2 = this.f14009a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2033385737")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2033385737", new Object[]{this, str})).booleanValue();
        }
        try {
            JSONArray jSONArray = JSON.parseObject(str).getJSONArray("result").getJSONObject(0).getJSONObject("mods").getJSONArray("listItems");
            for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                String string = jSONArray.getJSONObject(i10).getString("tItemType");
                if (!TextUtils.isEmpty(string) && string.startsWith("ms_")) {
                    HashMap map = new HashMap();
                    map.put("tItemType", string);
                    map.put(AHESnapshotModel.KEY_BIZ_TYPE, str2);
                    i.t(CodeInputView.EMPTY_TEXT, "AENewSearchCheckMuiseExceptions", map);
                    return true;
                }
            }
        } catch (Exception e10) {
            HashMap map2 = new HashMap();
            map2.put(AHESnapshotModel.KEY_BIZ_TYPE, str2);
            map2.put("code", "error");
            if (e10.getMessage() != null) {
                map2.put("exception", e10.getMessage());
            }
            i.t(CodeInputView.EMPTY_TEXT, "AENewSearchCheckMuiseExceptions", map2);
        }
        return false;
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893649575")) {
            return (String) iSurgeon.surgeon$dispatch("893649575", new Object[]{this});
        }
        try {
            if (a()) {
                Object objObjectForKey = this.f14010b.objectForKey(this.f14009a);
                if ((objObjectForKey instanceof String) && !b((String) objObjectForKey)) {
                    return (String) objObjectForKey;
                }
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240012983")) {
            iSurgeon.surgeon$dispatch("240012983", new Object[]{this, str});
            return;
        }
        try {
            if (a()) {
                this.f14010b.setObjectForKey(this.f14009a, str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
