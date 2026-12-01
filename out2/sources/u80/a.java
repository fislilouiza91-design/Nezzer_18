package u80;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.summary.SummaryData;
import java.util.ArrayList;
import java.util.List;
import jt.c;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0215a a = new C0215a();

    /* JADX INFO: renamed from: u80.a$a, reason: collision with other inner class name */
    public static final class C0215a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<SummaryData> a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object obj;
            SummaryData summaryData;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1952883421")) {
                return (List) iSurgeon.surgeon$dispatch("1952883421", new Object[]{this, iGalaxyComponent});
            }
            JSONObject fields = iGalaxyComponent.getFields();
            JSONArray jSONArray = fields != null ? fields.getJSONArray("summaryLines") : null;
            if (jSONArray == null) {
                return EmptyList.INSTANCE;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1893164861")) {
                return (List) iSurgeon2.surgeon$dispatch("1893164861", new Object[]{this, jSONArray});
            }
            IntRange intRangeE = h.e(0, jSONArray.size());
            ArrayList arrayList = new ArrayList();
            d0 it = intRangeE.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(it.c());
                if (jSONObject == null) {
                    summaryData = null;
                } else {
                    try {
                        obj = Result.constructor-impl((SummaryData) JSON.toJavaObject(jSONObject, SummaryData.class));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    summaryData = (SummaryData) obj;
                }
                if (summaryData != null) {
                    arrayList.add(summaryData);
                }
            }
            return arrayList;
        }
    }

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541375898")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1541375898", new Object[]{this, iGalaxyComponent});
        }
        if (!i.a(iGalaxyComponent.getCompName(), "aeg_summary_checkout_std")) {
            return null;
        }
        List<SummaryData> listA = a.a(iGalaxyComponent);
        i.f(listA, "summaryLines");
        b bVar = new b(iGalaxyComponent);
        bVar.d = listA;
        return bVar;
    }
}
