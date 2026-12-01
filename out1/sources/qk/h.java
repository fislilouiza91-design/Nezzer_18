package qk;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.l;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    public static void a(@NotNull d dVar) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("patchVersion", Integer.valueOf(dVar.f15534d));
            linkedHashMap.put("appVersion", dVar.f15533c);
            linkedHashMap.put("id", dVar.f15531a);
            linkedHashMap.put(AHESnapshotModel.KEY_FILE_PATH, dVar.f15532b);
            linkedHashMap.put("url", dVar.f15535e);
            String jSONString = JSON.toJSONString(linkedHashMap);
            ib0.a.c().A("resource_patch_current", jSONString);
            l.a("resourcePatch", "save patch = " + jSONString, new Object[0]);
        } catch (Throwable th2) {
            b.a("savePatchToCache", th2.getMessage());
            l.a("resourcePatch", i.a.a(th2, new StringBuilder("save patch error: ")), new Object[0]);
            th2.printStackTrace();
        }
    }
}
