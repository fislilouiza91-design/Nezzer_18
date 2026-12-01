package a5;

import android.content.Context;
import androidx.room.j;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef<Context> f123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHESnapshotModel f124c;

    public e(d dVar, Ref$ObjectRef<Context> ref$ObjectRef, AHESnapshotModel aHESnapshotModel) {
        this.f122a = dVar;
        this.f123b = ref$ObjectRef;
        this.f124c = aHESnapshotModel;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381262946")) {
            iSurgeon.surgeon$dispatch("-381262946", new Object[]{this});
            return;
        }
        d dVar = this.f122a;
        if (dVar.f113f.isEmpty()) {
            return;
        }
        f fVar = f.f125a;
        Context context = this.f123b.element;
        i.e(context, "context");
        fVar.a(context, this.f124c, dVar.f113f);
        if (u5.f.f70365a.d()) {
            System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), dVar.f().k().name, ":cacheAppearInfo async"));
        }
    }
}
