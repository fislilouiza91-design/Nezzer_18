package zb0;

import a5.f;
import android.graphics.PointF;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotActionModel;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final AHESnapshotModel a;

    @Nullable
    public final d b;

    public b(@Nullable AHESnapshotModel aHESnapshotModel, @Nullable d dVar) {
        this.a = aHESnapshotModel;
        this.b = dVar;
    }

    public final void a(@Nullable AHESnapshotImageView aHESnapshotImageView, @NotNull PointF pointF) {
        d dVar;
        AHESnapshotActionModel aHESnapshotActionModel;
        List<AHESnapshotActionModel.EventModel> eventList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33947347")) {
            iSurgeon.surgeon$dispatch("-33947347", new Object[]{this, aHESnapshotImageView, pointF});
            return;
        }
        AHESnapshotModel aHESnapshotModel = this.a;
        if (aHESnapshotModel == null || (dVar = this.b) == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "258203550")) {
            f fVar = f.a;
            AEApp aEApp = com.aidc.immortal.a.a;
            i.e(aEApp, "getContext()");
            List listD = fVar.d(aEApp, aHESnapshotModel);
            if (listD == null) {
                aHESnapshotActionModel = null;
                break;
            }
            Iterator it = listD.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aHESnapshotActionModel = null;
                    break;
                }
                AHESnapshotActionModel aHESnapshotActionModel2 = (AHESnapshotActionModel) it.next();
                if (aHESnapshotActionModel2.contains(pointF.x, pointF.y)) {
                    aHESnapshotActionModel = aHESnapshotActionModel2;
                    break;
                }
            }
        } else {
            aHESnapshotActionModel = (AHESnapshotActionModel) iSurgeon2.surgeon$dispatch("258203550", new Object[]{this, aHESnapshotModel, pointF});
        }
        if (aHESnapshotActionModel == null || (eventList = aHESnapshotActionModel.getEventList()) == null) {
            return;
        }
        for (AHESnapshotActionModel.EventModel eventModel : eventList) {
            JSONObject params = eventModel.getParams();
            if (params != null) {
                dVar.a(eventModel.getEventId(), params);
            }
        }
    }
}
