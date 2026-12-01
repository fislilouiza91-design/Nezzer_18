package zb0;

import a5.f;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotActionModel;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import y4.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final AHESnapshotModel a;

    @Nullable
    public final d b;

    public a(@Nullable AHESnapshotModel aHESnapshotModel, @Nullable d dVar) {
        this.a = aHESnapshotModel;
        this.b = dVar;
    }

    public final void a() {
        AHESnapshotModel aHESnapshotModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640171195")) {
            iSurgeon.surgeon$dispatch("640171195", new Object[]{this});
            return;
        }
        if (this.b == null || (aHESnapshotModel = this.a) == null) {
            return;
        }
        try {
            c cVar = c.a;
            boolean zC = cVar.c();
            f fVar = f.a;
            if (zC) {
                List<AHESnapshotActionModel.EventModel> listC = cVar.b().get(aHESnapshotModel.getCacheKey());
                if (listC == null) {
                    AEApp aEApp = com.aidc.immortal.a.a;
                    i.e(aEApp, "getContext()");
                    listC = fVar.c(aEApp, aHESnapshotModel);
                }
                b(listC);
                return;
            }
            List<AHESnapshotActionModel.EventModel> listRemove = cVar.b().remove(aHESnapshotModel.getCacheKey());
            if (listRemove == null) {
                AEApp aEApp2 = com.aidc.immortal.a.a;
                i.e(aEApp2, "getContext()");
                listRemove = fVar.c(aEApp2, aHESnapshotModel);
            }
            b(listRemove);
        } catch (Exception e) {
            LogUtil.e(e.getMessage());
        }
    }

    public final void b(List<AHESnapshotActionModel.EventModel> list) {
        d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376169393")) {
            iSurgeon.surgeon$dispatch("-1376169393", new Object[]{this, list});
            return;
        }
        if (list == null) {
            return;
        }
        for (AHESnapshotActionModel.EventModel eventModel : list) {
            JSONObject params = eventModel.getParams();
            if (params != null && (dVar = this.b) != null) {
                dVar.a(eventModel.getEventId(), params);
            }
        }
    }
}
