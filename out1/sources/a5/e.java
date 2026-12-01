package a5;

import android.content.Context;
import androidx.room.j;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f42a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef<Context> f43b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHESnapshotModel f44c;

    public e(d dVar, Ref.ObjectRef<Context> objectRef, AHESnapshotModel aHESnapshotModel) {
        this.f42a = dVar;
        this.f43b = objectRef;
        this.f44c = aHESnapshotModel;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381262946")) {
            iSurgeon.surgeon$dispatch("-381262946", new Object[]{this});
            return;
        }
        d dVar = this.f42a;
        if (dVar.f33f.isEmpty()) {
            return;
        }
        f fVar = f.f45a;
        Object obj = this.f43b.element;
        i.e(obj, "context");
        fVar.a((Context) obj, this.f44c, dVar.f33f);
        if (u5.f.f16403a.d()) {
            System.out.println((Object) j.e(new StringBuilder("AHE_Snapshot_: "), dVar.f().k().name, ":cacheAppearInfo async"));
        }
    }
}
