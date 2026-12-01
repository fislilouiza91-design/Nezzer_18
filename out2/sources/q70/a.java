package q70;

import android.app.Activity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.util.o;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.task.task.BusinessResult;
import ec.l;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a;

    /* JADX INFO: renamed from: q70.a$a, reason: collision with other inner class name */
    public static final class C0186a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Map<String, String> a;

        @NotNull
        public final WeakReference<e0<i<AISkuAddToShopcartResultPdpExtend>>> b;

        public C0186a(@Nullable Map map, @NotNull b bVar) {
            this.a = map;
            this.b = new WeakReference<>(bVar);
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend;
            i iVar;
            AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend2;
            AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "396511630")) {
                iSurgeon.surgeon$dispatch("396511630", new Object[]{this, businessResult});
                return;
            }
            WeakReference<e0<i<AISkuAddToShopcartResultPdpExtend>>> weakReference = this.b;
            String localizedMessage = null;
            e0<i<AISkuAddToShopcartResultPdpExtend>> e0Var = weakReference != null ? weakReference.get() : null;
            if (e0Var == null) {
                return;
            }
            Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
            o oVar = o.a;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                Object obj = businessResult != null ? businessResult.get("StatisticData") : null;
                l lVar = obj instanceof l ? (l) obj : null;
                z zVar = z.a;
                boolean zL1 = zVar.l1();
                gd0.e eVar = gd0.e.a;
                if (!zL1) {
                    eVar.a().a("SKU", lVar);
                }
                System.currentTimeMillis();
                oVar.g("EDG_SKUAddtocart_Success");
                if (businessResult.getData() instanceof JSONObject) {
                    Object data = businessResult.getData();
                    aISkuAddToShopcartResultPdpExtend3 = (AISkuAddToShopcartResultPdpExtend) JSON.toJavaObject(data instanceof JSONObject ? (JSONObject) data : null, AISkuAddToShopcartResultPdpExtend.class);
                } else {
                    Object data2 = businessResult.getData();
                    aISkuAddToShopcartResultPdpExtend3 = data2 instanceof AISkuAddToShopcartResultPdpExtend ? (AISkuAddToShopcartResultPdpExtend) data2 : null;
                }
                if (!zVar.l1()) {
                    eVar.a().q("SKU");
                }
                if (aISkuAddToShopcartResultPdpExtend3 != null) {
                    Map<String, String> map = this.a;
                    aISkuAddToShopcartResultPdpExtend3.setDetailDealToast(kotlin.jvm.internal.i.a(map != null ? map.get("detailDealToast") : null, "true"));
                }
                iVar = new i(com.alibaba.arch.h.d, aISkuAddToShopcartResultPdpExtend3);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                oVar.g("EDG_SKUAddtocart_Fail");
                Object data3 = businessResult.getData();
                GdmBaseException gdmBaseException = data3 instanceof AkException ? (AkException) data3 : null;
                if (businessResult.getData() instanceof JSONObject) {
                    Object data4 = businessResult.getData();
                    aISkuAddToShopcartResultPdpExtend2 = (AISkuAddToShopcartResultPdpExtend) JSON.toJavaObject(data4 instanceof JSONObject ? (JSONObject) data4 : null, AISkuAddToShopcartResultPdpExtend.class);
                } else if (businessResult.getData() instanceof AddToShopcartResult) {
                    aISkuAddToShopcartResultPdpExtend2 = new AISkuAddToShopcartResultPdpExtend();
                    Object data5 = businessResult.getData();
                    AddToShopcartResult addToShopcartResult = data5 instanceof AddToShopcartResult ? (AddToShopcartResult) data5 : null;
                    ((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend2).exception = addToShopcartResult != null ? addToShopcartResult.exception : null;
                } else {
                    aISkuAddToShopcartResultPdpExtend2 = new AISkuAddToShopcartResultPdpExtend();
                }
                String resultMsg = businessResult.getResultMsg();
                if (resultMsg != null) {
                    localizedMessage = resultMsg;
                } else if (gdmBaseException != null) {
                    localizedMessage = gdmBaseException.getLocalizedMessage();
                }
                com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                iVar = new i(com.alibaba.arch.h.a.a(localizedMessage, gdmBaseException), aISkuAddToShopcartResultPdpExtend2);
            } else {
                if ((businessResult != null ? businessResult.getData() : null) instanceof JSONObject) {
                    Object data6 = businessResult != null ? businessResult.getData() : null;
                    aISkuAddToShopcartResultPdpExtend = (AISkuAddToShopcartResultPdpExtend) JSON.toJavaObject(data6 instanceof JSONObject ? (JSONObject) data6 : null, AISkuAddToShopcartResultPdpExtend.class);
                } else {
                    if ((businessResult != null ? businessResult.getData() : null) instanceof AddToShopcartResult) {
                        AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend4 = new AISkuAddToShopcartResultPdpExtend();
                        Object data7 = businessResult != null ? businessResult.getData() : null;
                        AddToShopcartResult addToShopcartResult2 = data7 instanceof AddToShopcartResult ? (AddToShopcartResult) data7 : null;
                        ((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend4).exception = addToShopcartResult2 != null ? addToShopcartResult2.exception : null;
                        aISkuAddToShopcartResultPdpExtend = aISkuAddToShopcartResultPdpExtend4;
                    } else {
                        aISkuAddToShopcartResultPdpExtend = new AISkuAddToShopcartResultPdpExtend();
                    }
                }
                com.alibaba.arch.h hVar2 = com.alibaba.arch.h.d;
                iVar = new i(com.alibaba.arch.h.a.a("response null", (Throwable) null), aISkuAddToShopcartResultPdpExtend);
            }
            e0Var.m(iVar);
        }
    }

    public a(@NotNull f fVar) {
        kotlin.jvm.internal.i.f(fVar, "repo");
        this.a = fVar;
    }

    @NotNull
    public final LiveData a(@Nullable String str, int i, @Nullable GalaxySKUInfo galaxySKUInfo, @Nullable String str2, @Nullable Map map, @Nullable Activity activity, @Nullable Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-786878031") ? (LiveData) iSurgeon.surgeon$dispatch("-786878031", new Object[]{this, str, Integer.valueOf(i), null, galaxySKUInfo, str2, map, activity, map2}) : new b(activity, str, i, galaxySKUInfo, str2, map, this, map2);
    }
}
