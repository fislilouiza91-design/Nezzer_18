package lt;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ParseResponseHelper;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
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
public class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final DMContext f61364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ParseResponseHelper f61365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ArrayList f61366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f61367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final d f61368e;

    public static abstract class a implements b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // lt.e.c
        @Nullable
        public final lt.d b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1324319017")) {
                return (lt.d) iSurgeon.surgeon$dispatch("-1324319017", new Object[]{this, iDMComponent});
            }
            List<lt.d> listA = a(iDMComponent);
            if (listA == null) {
                return null;
            }
            return (lt.d) y.J(0, listA);
        }
    }

    public interface b extends c {
        @Nullable
        List<lt.d> a(@NotNull IDMComponent iDMComponent);
    }

    public interface c {
        @Nullable
        lt.d b(@NotNull IDMComponent iDMComponent);
    }

    public static final class d extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // lt.e.b
        @Nullable
        public final List<lt.d> a(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1018295101")) {
                return (List) iSurgeon.surgeon$dispatch("1018295101", new Object[]{this, iDMComponent});
            }
            String containerType = iDMComponent.getContainerType();
            if (containerType == null) {
                return null;
            }
            int iHashCode = containerType.hashCode();
            if (iHashCode != -1052618729) {
                if (iHashCode != 96542) {
                    if (iHashCode != 128119817 || !containerType.equals(IGlobalHouyiService.Constant.TYPE_DINAMICX)) {
                        return null;
                    }
                } else if (!containerType.equals("ahe")) {
                    return null;
                }
            } else if (!containerType.equals("native")) {
                return null;
            }
            return q.b(new lt.d(iDMComponent, null, null, null, 14, null));
        }
    }

    public e(@NotNull DMContext dMContext, @NotNull c... parsers) {
        i.f(parsers, "parsers");
        this.f61364a = dMContext;
        this.f61365b = new ParseResponseHelper(dMContext);
        ArrayList arrayList = new ArrayList();
        this.f61366c = arrayList;
        this.f61367d = "default";
        this.f61368e = new d();
        synchronized (arrayList) {
            v.r(arrayList, parsers);
        }
    }

    @Nullable
    public List<lt.d> a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "634399299")) {
            return (List) iSurgeon.surgeon$dispatch("634399299", new Object[]{this, iDMComponent});
        }
        for (c cVar : this.f61366c) {
            List<lt.d> listB = null;
            b bVar = cVar instanceof b ? (b) cVar : null;
            List<lt.d> listA = bVar == null ? null : bVar.a(iDMComponent);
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
        return this.f61368e.a(iDMComponent);
    }

    @NotNull
    public lt.c b(@NotNull JSONObject response) {
        List<lt.d> listA;
        lt.c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047683451")) {
            return (lt.c) iSurgeon.surgeon$dispatch("1047683451", new Object[]{this, response});
        }
        i.f(response, "response");
        long jNanoTime = System.nanoTime();
        this.f61365b.parseResponse(response);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1422307185")) {
            cVar = (lt.c) iSurgeon2.surgeon$dispatch("-1422307185", new Object[]{this});
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            synchronized (this.f61366c) {
                try {
                    List<IDMComponent> components = this.f61364a.getComponents();
                    if (components != null) {
                        for (IDMComponent iDMComponent : components) {
                            if (iDMComponent != null && (listA = a(iDMComponent)) != null) {
                                String componentPosition = ParseModule.getComponentPosition(iDMComponent);
                                (i.a(componentPosition, "header") ? arrayList : i.a(componentPosition, ProtocolConst.VAL_POSITION_FOOTER) ? arrayList3 : arrayList2).addAll(listA);
                            }
                        }
                        l lVar = l.f58020a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            cVar = new lt.c(arrayList, arrayList2, arrayList3, this.f61364a.getDynamicTemplateList());
        }
        kt.a.f60302a.a(System.nanoTime() - jNanoTime, this.f61367d, "ultron");
        return cVar;
    }

    public final void c(@NotNull c parser) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043164021")) {
            iSurgeon.surgeon$dispatch("1043164021", new Object[]{this, parser});
            return;
        }
        i.f(parser, "parser");
        synchronized (this.f61366c) {
            this.f61366c.add(0, parser);
            l lVar = l.f58020a;
        }
    }
}
