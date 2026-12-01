package py;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$1;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements b, d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ny.b a;

    @NotNull
    public final e b;

    public h(ny.b bVar) {
        e eVar = new e();
        this.a = bVar;
        this.b = eVar;
    }

    public static l d(kv1.l lVar, h hVar, oy.g gVar, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088256406")) {
            return (l) iSurgeon.surgeon$dispatch("2088256406", new Object[]{lVar, hVar, gVar, eVar});
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        kotlin.jvm.internal.i.f(gVar, "$request");
        lVar.invoke(hVar.f(gVar));
        return l.a;
    }

    public static l e(CommonRecommendViewModel$refresh$1 commonRecommendViewModel$refresh$1, h hVar, oy.g gVar, CommonRecommendViewModel$refresh$2 commonRecommendViewModel$refresh$2, d61.f.e eVar) {
        oy.b bVar;
        oy.e eVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250931910")) {
            return (l) iSurgeon.surgeon$dispatch("1250931910", new Object[]{commonRecommendViewModel$refresh$1, hVar, gVar, commonRecommendViewModel$refresh$2, eVar});
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        kotlin.jvm.internal.i.f(gVar, "$request");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1999253396")) {
            bVar = (oy.b) iSurgeon2.surgeon$dispatch("-1999253396", new Object[]{hVar, gVar});
        } else {
            JSONObject jSONObjectA = hVar.a.a(gVar);
            bVar = (jSONObjectA == null || (eVarA = hVar.b.a(jSONObjectA, InitSecurityBridge.BLANK_STRING)) == null) ? new oy.b(null, null, 7) : new oy.b(eVarA, null, 4);
        }
        commonRecommendViewModel$refresh$1.invoke(bVar);
        commonRecommendViewModel$refresh$2.invoke(hVar.f(gVar));
        return l.a;
    }

    @Override // py.b
    public final void a(@NotNull final oy.g gVar, @NotNull final CommonRecommendViewModel$refresh$1 commonRecommendViewModel$refresh$1, @NotNull final CommonRecommendViewModel$refresh$2 commonRecommendViewModel$refresh$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624548455")) {
            iSurgeon.surgeon$dispatch("1624548455", new Object[]{this, gVar, commonRecommendViewModel$refresh$1, commonRecommendViewModel$refresh$2});
        } else {
            kotlin.jvm.internal.i.f(gVar, "request");
            d61.e.b().b(new d61.f.a() { // from class: py.f
                public final Object run(d61.f.b bVar) {
                    CommonRecommendViewModel$refresh$2 commonRecommendViewModel$refresh$3 = commonRecommendViewModel$refresh$2;
                    return h.e(commonRecommendViewModel$refresh$1, this, gVar, commonRecommendViewModel$refresh$3, (d61.f.e) bVar);
                }
            });
        }
    }

    @Override // py.d
    @NotNull
    public final oy.f b(@NotNull oy.e eVar, int i) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.aliexpress.android.aesearch.common.floor.product.d dVar;
        IAncItemModel iAncItemModel;
        IAncItemModel iAncItemModel2;
        IAncItemModel iAncItemModel3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323663373")) {
            return (oy.f) iSurgeon.surgeon$dispatch("323663373", new Object[]{this, eVar, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(eVar, "page");
        kx.a.C0156a c0156aC = kx.a.a.c(eVar.e().getJSONArray("templates"), null);
        JSONObject jSONObjectE = eVar.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1906317896")) {
            jSONObject2 = (JSONObject) iSurgeon2.surgeon$dispatch("-1906317896", new Object[]{this, jSONObjectE});
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putAll(jSONObjectE);
            JSONObject jSONObject4 = jSONObjectE.getJSONObject("modsStyle");
            if (jSONObject4 != null) {
                JSONObject jSONObject5 = jSONObjectE.getJSONObject("pageInfo");
                if (jSONObject5 != null) {
                    jSONObject = new JSONObject();
                    jSONObject.putAll(jSONObject5);
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("modsStyle", jSONObject4);
                jSONObject3.put("pageInfo", jSONObject);
            }
            jSONObject2 = jSONObject3;
        }
        fy.a aVar = new fy.a(jSONObject2, c0156aC.a(), eVar.g(), 12);
        ArrayList<JSONObject> arrayListV = y.V(r.h(eVar.f()), eVar.d());
        ArrayList arrayList = new ArrayList();
        for (JSONObject jSONObject6 : arrayListV) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-284771413")) {
                iAncItemModel3 = (IAncItemModel) iSurgeon3.surgeon$dispatch("-284771413", new Object[]{this, jSONObject6});
            } else {
                com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.c cVar = new com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.c();
                cVar.C(jSONObject6);
                iAncItemModel3 = cVar.getTitle().length() > 0 ? cVar : null;
            }
            if (iAncItemModel3 != null) {
                arrayList.add(iAncItemModel3);
            }
        }
        List<JSONObject> listA = eVar.a();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : listA) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            JSONObject jSONObject7 = (JSONObject) obj;
            int i4 = i + i2;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1519946291")) {
                iAncItemModel2 = (IAncItemModel) iSurgeon4.surgeon$dispatch("-1519946291", new Object[]{this, jSONObject7, aVar, Integer.valueOf(i4)});
            } else {
                dVar = new com.aliexpress.android.aesearch.common.floor.product.d();
                dVar.F0(aVar);
                dVar.C(jSONObject7);
                dVar.u1(i4);
                dVar.t1(i4);
                if (dVar.getTItemType().length() <= 0) {
                    iAncItemModel = dVar;
                    iAncItemModel = null;
                }
            }
            if (iAncItemModel != null) {
                iAncItemModel = iAncItemModel2;
                arrayList2.add(iAncItemModel);
            } else {
                iAncItemModel = iAncItemModel2;
            }
            i2 = i3;
        }
        return new oy.f(arrayList, arrayList2, eVar.c(), c0156aC.a(), c0156aC.b());
    }

    @Override // py.b
    public final void c(@NotNull final oy.g gVar, @NotNull final kv1.l<? super oy.b, l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461137816")) {
            iSurgeon.surgeon$dispatch("461137816", new Object[]{this, gVar, lVar});
        } else {
            kotlin.jvm.internal.i.f(gVar, "request");
            d61.e.b().b(new d61.f.a(lVar, this, gVar) { // from class: py.g
                public final /* synthetic */ Lambda a;
                public final /* synthetic */ h b;
                public final /* synthetic */ oy.g c;

                {
                    this.a = (Lambda) lVar;
                    this.b = this;
                    this.c = gVar;
                }

                public final Object run(d61.f.b bVar) {
                    return h.d(this.a, this.b, this.c, (d61.f.e) bVar);
                }
            });
        }
    }

    public final oy.b f(oy.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656454611")) {
            return (oy.b) iSurgeon.surgeon$dispatch("656454611", new Object[]{this, gVar});
        }
        oy.c cVarB = this.a.b(gVar);
        JSONObject jSONObjectB = cVarB.b();
        oy.e eVarA = jSONObjectB != null ? this.b.a(jSONObjectB, cVarB.c()) : null;
        if (cVarB.d()) {
            return eVarA != null ? new oy.b(eVarA, null, 6) : new oy.b(null, "response parse failed", 3);
        }
        return new oy.b(null, cVarB.a(), 3);
    }
}
