package x4;

import a5.d;
import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.ahe.handler.AHESearchUTEventHandler;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import u5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f16864a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f16865b;

    static {
        int iA = g4.a.a(com.aidc.immortal.a.f6247a);
        f16865b = iA * iA;
    }

    @JvmStatic
    public static final void d(long j10, long j11, @NotNull Object[] objArr, @NotNull AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166747000")) {
            iSurgeon.surgeon$dispatch("-166747000", new Object[]{Long.valueOf(j10), Long.valueOf(j11), objArr, aHERuntimeContext});
            return;
        }
        i.f(aHERuntimeContext, "runtimeContext");
        if (aHERuntimeContext.W() == null) {
            return;
        }
        if (j11 == AHESearchUTEventHandler.AHE_EVENT_AEUT || j11 == 34696035233L || j11 == 2355536058331757187L) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("args", objArr);
            View viewK = aHERuntimeContext.K();
            if (viewK == null) {
                return;
            }
            Object tag = viewK.getTag(2131362113);
            if (tag != null) {
                jSONObject.put("spm", tag);
            }
            Object tag2 = viewK.getTag(2131362114);
            if (tag2 != null) {
                jSONObject.put("spmC", tag2);
            }
            Object tag3 = viewK.getTag(2131362115);
            if (tag3 != null) {
                jSONObject.put("spmD", tag3);
            }
            aHERuntimeContext.W().b(j10, j11, viewK, jSONObject);
        }
    }

    public final void a(@NotNull AHERootView aHERootView, @NotNull y4.b bVar, @NotNull d.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848753552")) {
            iSurgeon.surgeon$dispatch("1848753552", new Object[]{this, aHERootView, bVar, aVar});
        } else {
            new y4.c().d(aHERootView).c(bVar).b(aVar).a();
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1047170576") ? ((Integer) iSurgeon.surgeon$dispatch("1047170576", new Object[]{this})).intValue() : f16865b;
    }

    public final boolean c(@NotNull String str, @NotNull List<AHESnapshotModel> list) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19398533")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-19398533", new Object[]{this, str, list})).booleanValue();
        }
        i.f(str, AHESnapshotModel.KEY_BIZ_TYPE);
        i.f(list, "reuseList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = b.f16866a;
        Context contextP = AHEngine.p();
        i.e(contextP, "getApplicationContext()");
        File file = new File(bVar.a(contextP, str));
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        boolean z10 = true;
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            i.e(name, "it.name");
            if (t.l(name, ".temp", false)) {
                String name2 = file2.getName();
                i.e(name2, "it.name");
                z10 = z10 && bVar.b(file, file2, t.p(name2, ".temp", ".nomedia"));
            } else {
                boolean z11 = false;
                for (AHESnapshotModel aHESnapshotModel : list) {
                    String name3 = file2.getName();
                    i.e(name3, "it.name");
                    if (w.u(name3, aHESnapshotModel.getCacheKey(), false)) {
                        z11 = true;
                    }
                }
                if (!z11 && System.currentTimeMillis() - file2.lastModified() > 86400000) {
                    file2.delete();
                }
            }
        }
        if (f.f16403a.d()) {
            System.out.println((Object) ("AHE_Snapshot_: " + i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "AHE-onSavePageSnapshot cost: ")));
        }
        return z10;
    }
}
