package xa;

import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f16882a = new a();

    public final ja.a a(JSONObject jSONObject, ia.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362370765")) {
            return (ja.a) iSurgeon.surgeon$dispatch("-1362370765", new Object[]{this, jSONObject, cVar});
        }
        if (jSONObject == null) {
            return null;
        }
        String string = jSONObject.getJSONObject("trace").getJSONObject("utLogMap").getString("x_object_id");
        String strValueOf = String.valueOf(cVar.j());
        kotlin.jvm.internal.i.e(strValueOf, "valueOf(datasource.currentPage)");
        if (string == null) {
            return null;
        }
        return new ja.a(CodeInputView.EMPTY_TEXT + System.currentTimeMillis(), string, strValueOf);
    }

    public final w9.c b(JSONObject jSONObject, la.a aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230071140")) {
            return (w9.c) iSurgeon.surgeon$dispatch("230071140", new Object[]{this, jSONObject, aVar, Integer.valueOf(i10)});
        }
        if (aVar != null && jSONObject != null) {
            try {
                String string = jSONObject.getJSONObject("trace").getJSONObject("utLogMap").getString("x_object_id");
                String strValueOf = String.valueOf(aVar.getPage());
                if (string != null && strValueOf != null) {
                    int size = aVar.getCellsAllData().size();
                    int i11 = 0;
                    while (i11 < size) {
                        n nVar = aVar.getCellsAllData().get(i11);
                        w9.a aVar2 = nVar instanceof w9.a ? (w9.a) nVar : null;
                        BaseSearchBean bean = aVar2 != null ? aVar2.getBean() : null;
                        if (bean instanceof AHEListBean) {
                            String string2 = ((AHEListBean) bean).getModel().getJSONObject("trace").getJSONObject("utLogMap").getString("x_object_id");
                            kotlin.jvm.internal.i.e(string2, "cell.model.getJSONObject….getString(\"x_object_id\")");
                            JSONObject jSONObject2 = ((AHEListBean) bean).getModel().getJSONObject("p4p");
                            if (string2.equals(string)) {
                                return new w9.c(string, CodeInputView.EMPTY_TEXT + System.currentTimeMillis(), strValueOf, jSONObject2 == null ? 0 : 1, i10);
                            }
                        }
                        i11++;
                        i10 = i10;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final void c(@NotNull Object obj, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415184971")) {
            iSurgeon.surgeon$dispatch("415184971", new Object[]{this, obj, str});
            return;
        }
        try {
            if (((BaseAHEViewHolder) obj).d0() == null) {
                return;
            }
            AHEListBean aHEListBeanD0 = ((BaseAHEViewHolder) obj).d0();
            JSONObject model = aHEListBeanD0 != null ? aHEListBeanD0.getModel() : null;
            w8.a<?> aVarK0 = ((BaseAHEViewHolder) obj).k0();
            w9.b searchResult = aVarK0 != null ? aVarK0.getSearchResult() : null;
            if (!(searchResult instanceof ia.d)) {
                if (searchResult instanceof la.a) {
                    if (str.equals("Product_Exposure_Event")) {
                        w9.c cVarB = b(model, (la.a) searchResult, 0);
                        if (cVarB != null) {
                            y9.b<?> dataSource = searchResult.getDataSource();
                            la.e eVar = dataSource instanceof la.e ? (la.e) dataSource : null;
                            if (eVar != null) {
                                eVar.U(cVarB);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (str.equals("Product_Click_Event")) {
                        w9.c cVarB2 = b(model, (la.a) searchResult, 1);
                        y9.b<?> dataSource2 = searchResult.getDataSource();
                        la.e eVar2 = dataSource2 instanceof la.e ? (la.e) dataSource2 : null;
                        if (eVar2 != null) {
                            eVar2.T(cVarB2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            y9.b<?> dataSource3 = ((ia.d) searchResult).getDataSource();
            ia.c cVar = dataSource3 instanceof ia.c ? (ia.c) dataSource3 : null;
            if (cVar == null || !cVar.f14015v) {
                return;
            }
            if (str.equals("Product_Exposure_Event")) {
                y9.b<?> dataSource4 = ((ia.d) searchResult).getDataSource();
                kotlin.jvm.internal.i.d(dataSource4, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.net.rcmd.RcmdDatasource");
                ja.a aVarA = a(model, (ia.c) dataSource4);
                if (aVarA != null) {
                    y9.b<?> dataSource5 = ((ia.d) searchResult).getDataSource();
                    kotlin.jvm.internal.i.d(dataSource5, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.net.rcmd.RcmdDatasource");
                    ((ia.c) dataSource5).i0(aVarA);
                    return;
                }
                return;
            }
            if (str.equals("Product_Click_Event")) {
                String string = model != null ? model.getString("productId") : null;
                String str2 = CodeInputView.EMPTY_TEXT + System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(CodeInputView.EMPTY_TEXT);
                AHEListBean aHEListBeanD1 = ((BaseAHEViewHolder) obj).d0();
                sb2.append(aHEListBeanD1 != null ? Integer.valueOf(aHEListBeanD1.getPageNo()) : null);
                lb0.b bVar = new lb0.b(string, str2, sb2.toString());
                y9.b<?> dataSource6 = ((ia.d) searchResult).getDataSource();
                kotlin.jvm.internal.i.d(dataSource6, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.net.rcmd.RcmdDatasource");
                ((ia.c) dataSource6).h0(bVar);
            }
        } catch (Exception unused) {
        }
    }
}
