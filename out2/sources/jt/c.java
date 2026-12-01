package jt;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.q;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmField
    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a a;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.d b;

    @NotNull
    public final ArrayList c;

    @NotNull
    public final String d;

    @NotNull
    public final d e;

    public static abstract class a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.InterfaceC0150c
        @Nullable
        public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-931702776")) {
                return (jt.b) iSurgeon.surgeon$dispatch("-931702776", new Object[]{this, iGalaxyComponent});
            }
            List<jt.b> listB = b(iGalaxyComponent);
            if (listB == null) {
                return null;
            }
            return (jt.b) y.J(0, listB);
        }
    }

    public interface b extends InterfaceC0150c {
        @Nullable
        List<jt.b> b(@NotNull IGalaxyComponent iGalaxyComponent);
    }

    /* JADX INFO: renamed from: jt.c$c, reason: collision with other inner class name */
    public interface InterfaceC0150c {
        @Nullable
        jt.b a(@NotNull IGalaxyComponent iGalaxyComponent);
    }

    public static final class d extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.b
        @Nullable
        public final List<jt.b> b(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "141979118")) {
                return (List) iSurgeon.surgeon$dispatch("141979118", new Object[]{this, iGalaxyComponent});
            }
            String engineType = iGalaxyComponent.getEngineType();
            if (i.a(engineType, IGlobalHouyiService.Constant.TYPE_AHE) ? true : i.a(engineType, "native")) {
                return q.b(new jt.b(iGalaxyComponent, null, null, null, 14, null));
            }
            return null;
        }
    }

    public c(@NotNull com.aliexpress.android.galaxy.datamodel.imp.a aVar, @NotNull InterfaceC0150c... interfaceC0150cArr) {
        this.a = aVar;
        this.b = new com.aliexpress.android.galaxy.datamodel.imp.d(aVar);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = ManifestProperty.FetchType.DEFAULT;
        this.e = new d();
        synchronized (arrayList) {
            v.r(arrayList, interfaceC0150cArr);
        }
    }

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "769723428") ? (com.aliexpress.android.galaxy.datamodel.imp.a) iSurgeon.surgeon$dispatch("769723428", new Object[]{this}) : this.a;
    }

    @NotNull
    public final jt.a b() {
        List<jt.b> listC;
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159820629")) {
            return (jt.a) iSurgeon.surgeon$dispatch("-159820629", new Object[]{this});
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        synchronized (this.c) {
            try {
                List<IDMComponent> components = this.a.getComponents();
                if (components != null) {
                    for (IDMComponent iDMComponent : components) {
                        if (iDMComponent != null && (listC = c((IGalaxyComponent) iDMComponent)) != null) {
                            String strC = com.aliexpress.android.galaxy.datamodel.imp.c.c((IGalaxyComponent) iDMComponent);
                            if (strC != null) {
                                int iHashCode = strC.hashCode();
                                if (iHashCode != -1268861541) {
                                    arrayList = (iHashCode == -1221270899 && strC.equals("header")) ? arrayList2 : arrayList3;
                                } else if (strC.equals("footer")) {
                                    arrayList = arrayList4;
                                }
                            }
                            arrayList.addAll(listC);
                        }
                    }
                    l lVar = l.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new jt.a(arrayList2, arrayList3, arrayList4, this.a.b());
    }

    @Nullable
    public final List<jt.b> c(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287817204")) {
            return (List) iSurgeon.surgeon$dispatch("287817204", new Object[]{this, iGalaxyComponent});
        }
        for (InterfaceC0150c interfaceC0150c : this.c) {
            List<jt.b> listB = null;
            b bVar = interfaceC0150c instanceof b ? (b) interfaceC0150c : null;
            List<jt.b> listB2 = bVar == null ? null : bVar.b(iGalaxyComponent);
            if (listB2 == null) {
                jt.b bVarA = interfaceC0150c.a(iGalaxyComponent);
                if (bVarA != null) {
                    listB = q.b(bVarA);
                }
            } else {
                listB = listB2;
            }
            if (listB != null) {
                return listB;
            }
        }
        return this.e.b(iGalaxyComponent);
    }

    @NotNull
    public final jt.a d(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479150086")) {
            return (jt.a) iSurgeon.surgeon$dispatch("-479150086", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, "response");
        long jNanoTime = System.nanoTime();
        this.b.a(jSONObject);
        jt.a aVarB = b();
        kt.a.a.a(System.nanoTime() - jNanoTime, this.d, "galaxy");
        return aVarB;
    }

    @NotNull
    public final jt.a e(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012982917")) {
            return (jt.a) iSurgeon.surgeon$dispatch("-2012982917", new Object[]{this, jSONObject});
        }
        i.f(jSONObject, "response");
        long jNanoTime = System.nanoTime();
        this.b.b(jSONObject);
        jt.a aVarB = b();
        kt.a.a.a(System.nanoTime() - jNanoTime, this.d, "galaxy");
        return aVarB;
    }

    public final void f(@NotNull InterfaceC0150c interfaceC0150c) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398818421")) {
            iSurgeon.surgeon$dispatch("398818421", new Object[]{this, interfaceC0150c});
            return;
        }
        synchronized (this.c) {
            this.c.add(0, interfaceC0150c);
            l lVar = l.a;
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621178563")) {
            iSurgeon.surgeon$dispatch("1621178563", new Object[]{this});
            return;
        }
        this.a.x();
        synchronized (this.c) {
            this.c.clear();
            l lVar = l.a;
        }
    }
}
