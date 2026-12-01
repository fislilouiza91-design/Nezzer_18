package bz;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.component.photopicker.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageFragment.AnonymousClass1 a;

    public g(@NotNull RcmdTabPageFragment.AnonymousClass1 anonymousClass1) {
        this.a = anonymousClass1;
    }

    public final void a(int i, @NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032832990")) {
            iSurgeon.surgeon$dispatch("1032832990", new Object[]{this, Integer.valueOf(i), jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "jsonObject");
        nt.g gVar = (nt.g) this.a.invoke();
        if (gVar != null) {
            gVar.g(i, jSONObject);
        }
    }

    public final void b(@NotNull Context context, @NotNull String str, @NotNull ArrayList arrayList) {
        nt.g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169490074")) {
            iSurgeon.surgeon$dispatch("1169490074", new Object[]{this, context, str, arrayList});
            return;
        }
        kotlin.jvm.internal.i.f(str, "dataTag");
        kotlin.jvm.internal.i.f(arrayList, "floors");
        if (str.length() == 0 || (gVar = (nt.g) this.a.invoke()) == null) {
            return;
        }
        try {
            List<? extends IAncItemModel> listI0 = y.i0(arrayList);
            gVar.h(context, str, listI0);
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdSnapshotRepo"));
                sb.append(": ");
                sb.append("saveSnapshot done: tag=" + str + ", floors=" + listI0.size());
                System.out.println((Object) sb.toString());
            }
        } catch (Exception e) {
            if (ky.b.a.b()) {
                StringBuilder sb2 = new StringBuilder();
                System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdSnapshotRepo", ": ", "saveSnapshot failed: ", sb2), sb2));
            }
        }
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "455797484")) {
            iSurgeon.surgeon$dispatch("455797484", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "tag");
        nt.g gVar = (nt.g) this.a.invoke();
        if (gVar != null) {
            gVar.j(str);
        }
    }
}
