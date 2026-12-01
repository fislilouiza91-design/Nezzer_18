package ht;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.q;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ht.a a;

    @NotNull
    public final ArrayList b;

    @NotNull
    public String c;

    @NotNull
    public final ht.c d;

    public static abstract class a implements InterfaceC0138b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ht.b.c
        @Nullable
        public final lt.d b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1082248107")) {
                return (lt.d) iSurgeon.surgeon$dispatch("-1082248107", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            List<lt.d> listA = a(iDMComponent);
            if (listA == null) {
                return null;
            }
            return (lt.d) y.J(0, listA);
        }
    }

    /* JADX INFO: renamed from: ht.b$b, reason: collision with other inner class name */
    public interface InterfaceC0138b extends c {
        @Nullable
        List<lt.d> a(@NotNull IDMComponent iDMComponent);
    }

    public interface c {
        @Nullable
        lt.d b(@NotNull IDMComponent iDMComponent);
    }

    public b(@NotNull Context context, @NotNull c... cVarArr) {
        i.f(context, "context");
        this.a = new ht.a(context);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = ManifestProperty.FetchType.DEFAULT;
        this.d = new ht.c();
        synchronized (arrayList) {
            v.r(arrayList, cVarArr);
        }
    }

    @NotNull
    public final String a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695904841")) {
            return (String) iSurgeon.surgeon$dispatch("695904841", new Object[]{this, iDMComponent});
        }
        i.f(iDMComponent, "trigger");
        return this.a.a(iDMComponent);
    }

    @Nullable
    public final IDMContext b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1054211063") ? (IDMContext) iSurgeon.surgeon$dispatch("1054211063", new Object[]{this}) : this.a.d();
    }

    @NotNull
    public final lt.c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-988347567")) {
            return (lt.c) iSurgeon.surgeon$dispatch("-988347567", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        synchronized (this.b) {
            try {
                for (IDMComponent iDMComponent : this.a.c()) {
                    List<lt.d> listD = d(iDMComponent);
                    if (listD != null) {
                        String componentPosition = ParseModule.getComponentPosition(iDMComponent);
                        (i.a(componentPosition, "header") ? arrayList : i.a(componentPosition, "footer") ? arrayList3 : arrayList2).addAll(listD);
                    }
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new lt.c(arrayList, arrayList2, arrayList3, this.a.f());
    }

    @Nullable
    public final List<lt.d> d(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905824773")) {
            return (List) iSurgeon.surgeon$dispatch("905824773", new Object[]{this, iDMComponent});
        }
        i.f(iDMComponent, "component");
        for (c cVar : this.b) {
            List<lt.d> listB = null;
            InterfaceC0138b interfaceC0138b = cVar instanceof InterfaceC0138b ? (InterfaceC0138b) cVar : null;
            List<lt.d> listA = interfaceC0138b == null ? null : interfaceC0138b.a(iDMComponent);
            if (listA == null) {
                lt.d dVarB = cVar.b(iDMComponent);
                if (dVarB != null) {
                    listB = q.b(dVarB);
                }
            } else {
                listB = listA;
            }
            if (listB != null) {
                return listB;
            }
        }
        return this.d.a(iDMComponent);
    }

    @NotNull
    public final lt.c e(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838445064")) {
            return (lt.c) iSurgeon.surgeon$dispatch("-838445064", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, "response");
        long jNanoTime = System.nanoTime();
        ht.a aVar = this.a;
        aVar.h(jSONObject);
        lt.c cVarC = c();
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        kt.a aVar2 = kt.a.a;
        String strL = i.l("_query", this.c);
        ISurgeon iSurgeon2 = $surgeonFlag;
        aVar2.a(jNanoTime2, strL, InstrumentAPI.support(iSurgeon2, "-1843757864") ? (String) iSurgeon2.surgeon$dispatch("-1843757864", new Object[]{this}) : aVar.e());
        return cVarC;
    }

    @NotNull
    public final lt.c f(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56258823")) {
            return (lt.c) iSurgeon.surgeon$dispatch("-56258823", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, "response");
        long jNanoTime = System.nanoTime();
        ht.a aVar = this.a;
        aVar.i(jSONObject, true);
        lt.c cVarC = c();
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        kt.a aVar2 = kt.a.a;
        String str = this.c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        aVar2.a(jNanoTime2, str, InstrumentAPI.support(iSurgeon2, "-1843757864") ? (String) iSurgeon2.surgeon$dispatch("-1843757864", new Object[]{this}) : aVar.e());
        return cVarC;
    }

    public final void g(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553918223")) {
            iSurgeon.surgeon$dispatch("-1553918223", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "parser");
        synchronized (this.b) {
            this.b.add(0, cVar);
            l lVar = l.a;
        }
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341156109")) {
            iSurgeon.surgeon$dispatch("-1341156109", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }
}
