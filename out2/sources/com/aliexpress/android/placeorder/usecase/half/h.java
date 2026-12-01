package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import java.util.List;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.collections.c0;
import kotlin.collections.y;
import kotlin.sequences.v;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1489028397") ? ((Boolean) iSurgeon.surgeon$dispatch("-1489028397", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "true");
    }

    public final boolean b(@Nullable i iVar, @Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343531394")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1343531394", new Object[]{this, iVar, bool})).booleanValue();
        }
        if (iVar == null) {
            return false;
        }
        return kotlin.jvm.internal.i.a(bool, Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    @Nullable
    public final i c(@Nullable SemiSummaryData semiSummaryData) {
        List<SemiSummaryData.SummaryLine> list;
        i iVar;
        Object obj;
        JSONObject object;
        Boolean bool;
        final JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400780473")) {
            return (i) iSurgeon.surgeon$dispatch("-400780473", new Object[]{this, semiSummaryData});
        }
        if (semiSummaryData == null || (list = semiSummaryData.summaryLines) == null) {
            return null;
        }
        c0 it = y.n0(list).iterator();
        do {
            c0 c0Var = it;
            if (!c0Var.a.hasNext()) {
                return null;
            }
            a0 a0Var = (a0) c0Var.next();
            int i = a0Var.a;
            SemiSummaryData.SummaryLine summaryLine = (SemiSummaryData.SummaryLine) a0Var.b;
            SemiSummaryData.LineBlock lineBlock = summaryLine.title;
            String str = lineBlock != null ? lineBlock.schema : null;
            if (str == null || !w.u(str, "popup/tax_us", false)) {
                iVar = null;
            } else {
                SemiSummaryData.LineBlock lineBlock2 = summaryLine.title;
                String str2 = lineBlock2 != null ? lineBlock2.data : null;
                String str3 = lineBlock2 != null ? lineBlock2.data : null;
                h hVar = a;
                hVar.getClass();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "459498768")) {
                    bool = (Boolean) iSurgeon2.surgeon$dispatch("459498768", new Object[]{hVar, str3});
                } else {
                    if (str3 != null) {
                        try {
                            if (w.E(str3)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                object = JSON.parseObject(str3);
                            } else {
                                object = null;
                            }
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                    } else {
                        object = null;
                    }
                    obj = Result.constructor-impl((object == null || (jSONArray = object.getJSONArray("groupList")) == null) ? null : (Boolean) v.h(v.k(y.y(kotlin.ranges.h.e(0, jSONArray.size())), new l<Integer, Boolean>() { // from class: com.aliexpress.android.placeorder.usecase.half.SemiSummaryTaxUseCase$parseInitialChecked$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Nullable
                        public final Boolean invoke(int i2) {
                            JSONObject jSONObject;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2033666329")) {
                                return (Boolean) iSurgeon3.surgeon$dispatch("2033666329", new Object[]{this, Integer.valueOf(i2)});
                            }
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                            if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("subDesc")) == null) {
                                return null;
                            }
                            return jSONObject.getBoolean("checked");
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return invoke(((Number) obj2).intValue());
                        }
                    })));
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    bool = (Boolean) obj;
                }
                iVar = new i(i, str, str2, bool);
            }
        } while (iVar == null);
        return iVar;
    }
}
