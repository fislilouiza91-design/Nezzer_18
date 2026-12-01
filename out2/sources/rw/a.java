package rw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import kotlin.jvm.internal.i;
import nt.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements nt.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final y4.d b;

    public a(y4.d dVar) {
        i.f(dVar, "actionInterface");
        this.a = "homepage";
        this.b = dVar;
    }

    @Override // nt.c
    public final boolean Q1(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072425271")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1072425271", new Object[]{this, iAncItemModel})).booleanValue();
        }
        i.f(iAncItemModel, "model");
        return true;
    }

    public final g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2130019885") ? (g) iSurgeon.surgeon$dispatch("2130019885", new Object[]{this}) : AncSnapshotManager.a.a(this.a);
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818060269")) {
            iSurgeon.surgeon$dispatch("818060269", new Object[]{this, str});
            return;
        }
        i.f(str, "traceId");
        a().j(str);
        e eVar = e.a;
        if (eVar.f()) {
            String strConcat = "[Snapshot] setRemoteDataTag=".concat(str);
            System.out.println((Object) ("HomeFlowLog_New: " + "[Snapshot] setRemoteDataTag=".concat(str)));
            if (eVar.g()) {
                eVar.a().add(strConcat);
            }
        }
    }

    @Override // nt.c
    public final void c1(@Nullable JSONObject jSONObject, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145865049")) {
            iSurgeon.surgeon$dispatch("-145865049", new Object[]{this, jSONObject, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (jSONObject == null || !z) {
            e eVar = e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[Snapshot] onItemSnapshotResult skip: json=");
                sb.append(jSONObject != null);
                sb.append(" succeed=");
                sb.append(z);
                sb.append(" pos=");
                sb.append(i);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[Snapshot] onItemSnapshotResult skip: json=");
                sb3.append(jSONObject != null);
                sb3.append(" succeed=");
                sb3.append(z);
                sb3.append(" pos=");
                sb3.append(i);
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                    return;
                }
                return;
            }
            return;
        }
        a().g(i, jSONObject);
        e eVar2 = e.a;
        if (eVar2.f()) {
            String str = "[Snapshot] " + a() + " saveFloor pos=" + i + " id=" + jSONObject.getString("id") + " floor=" + jSONObject.getString("floorName");
            StringBuilder sb4 = new StringBuilder("HomeFlowLog_New: ");
            sb4.append("[Snapshot] " + a() + " saveFloor pos=" + i + " id=" + jSONObject.getString("id") + " floor=" + jSONObject.getString("floorName"));
            System.out.println((Object) sb4.toString());
            if (eVar2.g()) {
                eVar2.a().add(str);
            }
        }
    }

    @Override // nt.c
    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216164520") ? ((Boolean) iSurgeon.surgeon$dispatch("216164520", new Object[]{this})).booleanValue() : e.a.d();
    }

    @Override // nt.c
    @Nullable
    public final y4.d l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1403551299") ? (y4.d) iSurgeon.surgeon$dispatch("-1403551299", new Object[]{this}) : this.b;
    }

    @Override // nt.c
    @Nullable
    public final ac0.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159910731")) {
            return (ac0.a) iSurgeon.surgeon$dispatch("-159910731", new Object[]{this});
        }
        return null;
    }
}
