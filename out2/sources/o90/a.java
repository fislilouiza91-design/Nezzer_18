package o90;

import ah1.d;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kb0.c;
import ke.e;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    @NotNull
    public final WeakReference<e> b;

    public a(@NotNull e eVar, @NotNull c cVar) {
        i.f(eVar, "pageTrack");
        this.a = cVar;
        this.b = new WeakReference<>(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    public final void a(@Nullable IDMComponent iDMComponent, boolean z) {
        List list;
        IDMEvent iDMEvent;
        JSONObject fields;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115482565")) {
            iSurgeon.surgeon$dispatch("-1115482565", new Object[]{this, Boolean.valueOf(z), iDMComponent});
            return;
        }
        ArrayList arrayListC = null;
        if (iDMComponent != null) {
            try {
                Map eventMap = iDMComponent.getEventMap();
                if (eventMap == null || (list = (List) eventMap.get("exposure")) == null) {
                    fields = null;
                } else {
                    if (list.isEmpty()) {
                        list = null;
                    }
                    if (list == null || (iDMEvent = (IDMEvent) list.get(0)) == null) {
                        fields = null;
                    } else {
                        fields = iDMEvent.getFields();
                    }
                }
            } catch (Exception e) {
                ph.e.i("UltronTracker", new Object[]{d.a(e, new StringBuilder("exposure exception: "))});
                return;
            }
        } else {
            fields = null;
        }
        if (fields == null) {
            return;
        }
        String string2 = fields.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        JSONObject jSONObject = fields.getJSONObject("params");
        if (jSONObject != null) {
            HashMap map = new HashMap();
            Set<String> setKeySet = jSONObject.keySet();
            i.e(setKeySet, "it.keys");
            for (String str : setKeySet) {
                i.e(str, "key");
                String string3 = jSONObject.getString(str);
                i.e(string3, "it.getString(key)");
                map.put(str, string3);
            }
            arrayListC = r.c(new Map[]{map});
        }
        i.e(string2, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        if (jSONObject == null || (string = jSONObject.getString("uniqueId")) == null) {
            string = string2;
        }
        b(string2, string, arrayListC, z);
    }

    public final void b(@NotNull String str, @Nullable String str2, @Nullable ArrayList arrayList, boolean z) {
        c cVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230029781")) {
            iSurgeon.surgeon$dispatch("230029781", new Object[]{this, str, arrayList, Boolean.valueOf(z), str2});
            return;
        }
        try {
            if (this.b.get() != null) {
                HashMap<String, kb0.i> mapA = cVar.a();
                if (mapA != null && !mapA.containsKey(str)) {
                    cVar.e(str, str);
                }
                cVar.b(str, str2, arrayList, z);
            }
        } catch (Exception e) {
            ph.e.i("UltronTracker", new Object[]{d.a(e, new StringBuilder("markExposure exception: "))});
        }
    }
}
