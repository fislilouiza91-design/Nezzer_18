package com.aliexpress.anc.core.container.snapshot;

import android.content.SharedPreferences;
import androidx.room.j;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import nt.g;
import org.jetbrains.annotations.NotNull;
import wt.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AncSnapshotManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AncSnapshotManager a = new AncSnapshotManager();

    @NotNull
    public static final e b = f.b(new a<HashMap<String, WeakReference<g>>>() { // from class: com.aliexpress.anc.core.container.snapshot.AncSnapshotManager$repositoryCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HashMap<String, WeakReference<g>> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1944325019") ? (HashMap) iSurgeon.surgeon$dispatch("-1944325019", new Object[]{this}) : new HashMap<>();
        }
    });

    @NotNull
    public static final e c = f.b(new a<SharedPreferences>() { // from class: com.aliexpress.anc.core.container.snapshot.AncSnapshotManager$sp$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m82invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2040684487") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-2040684487", new Object[]{this}) : com.aidc.immortal.a.a.getSharedPreferences("anc_snapshot_status", 0);
        }
    });

    public static nt.f e(AncSnapshotManager ancSnapshotManager, String str) throws Throwable {
        JSONObject jSONObjectA;
        AHESnapshotModel aHESnapshotModelFromJSON;
        ancSnapshotManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453386271")) {
            return (nt.f) iSurgeon.surgeon$dispatch("453386271", new Object[]{ancSnapshotManager, str, null});
        }
        if (h.a.c()) {
            System.out.println((Object) j.e(new StringBuilder("AncSPMonitor-->: "), "Snapshot start pre load SP data: ", str));
        }
        nt.f fVarD = ancSnapshotManager.a(str).d();
        List<IDMComponent> listB = fVarD.b();
        if (!listB.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (IDMComponent iDMComponent : listB) {
                if (i.a(gt.a.b(iDMComponent), IGlobalHouyiService.Constant.TYPE_AHE) && (jSONObjectA = gt.a.a(iDMComponent)) != null && jSONObjectA.getString("filePath") != null && (aHESnapshotModelFromJSON = AHESnapshotModel.Companion.fromJSON(jSONObjectA)) != null) {
                    arrayList.add(aHESnapshotModelFromJSON);
                }
            }
        }
        return fVarD;
    }

    @NotNull
    public final g a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "34670246")) {
            return (g) iSurgeon.surgeon$dispatch("34670246", new Object[]{this, str});
        }
        i.f(str, "pageName");
        WeakReference<g> weakReference = b().get(str);
        if ((weakReference == null ? null : weakReference.get()) == null) {
            g gVar = new g(str);
            b().put(str, new WeakReference<>(gVar));
            return gVar;
        }
        WeakReference<g> weakReference2 = b().get(str);
        i.c(weakReference2);
        g gVar2 = weakReference2.get();
        i.c(gVar2);
        return gVar2;
    }

    public final Map<String, WeakReference<g>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-457822641") ? (Map) iSurgeon.surgeon$dispatch("-457822641", new Object[]{this}) : (Map) b.getValue();
    }

    public final SharedPreferences c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802350737")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-1802350737", new Object[]{this});
        }
        Object value = c.getValue();
        i.e(value, "<get-sp>(...)");
        return (SharedPreferences) value;
    }

    public final boolean d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598621263")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-598621263", new Object[]{this, str})).booleanValue();
        }
        i.f(str, "pageName");
        if (i.a(tg0.e.q().g(), c().getString(i.l(str, "sp_ship_to_"), InitSecurityBridge.BLANK_STRING))) {
            return c().getBoolean(i.l(str, "sp_data_valid_"), false);
        }
        return false;
    }

    public final void f(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082592186")) {
            iSurgeon.surgeon$dispatch("1082592186", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        i.f(str, "pageName");
        SharedPreferences.Editor editorEdit = c().edit();
        i.e(editorEdit, "editor");
        editorEdit.putBoolean(i.l(str, "sp_data_valid_"), z);
        editorEdit.putString(i.l(str, "sp_ship_to_"), tg0.e.q().g());
        editorEdit.apply();
        editorEdit.apply();
    }
}
