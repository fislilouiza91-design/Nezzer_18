package g60;

import android.os.Bundle;
import android.os.Parcelable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.feedback.service.pojo.ProductEvaluationWithImageDTO;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends me0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final EventStatus c(@Nullable me0.c cVar) {
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595905842")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-1595905842", new Object[]{this, cVar});
        }
        try {
            JSONObject jSONObjectA = a();
            JSONObject jSONObject = null;
            JSONObject jSONObject2 = jSONObjectA != null ? jSONObjectA.getJSONObject("params") : null;
            if (jSONObject2 != null) {
                Integer integer = jSONObject2.getInteger("position");
                if (integer != null) {
                    iIntValue = integer.intValue();
                }
                d(iIntValue, cVar, jSONObject2.getString("productId"), jSONObject2.getString("sellerAdminSeq"));
                jSONObject = jSONObject2;
            }
            Result.constructor-impl(jSONObject);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        return EventStatus.SUCCESS;
    }

    public final void d(int i, me0.c cVar, String str, String str2) {
        String string;
        ProductEvaluationWithImageDTO productEvaluationWithImageDTO;
        JSONObject jSONObject;
        JSONObject fields;
        JSONObject jSONObject2;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-399376838")) {
            iSurgeon.surgeon$dispatch("-399376838", new Object[]{this, Integer.valueOf(i), cVar, str, str2});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("originModule", 257);
        bundle.putString("productId", str);
        bundle.putString("sellerAdminSeq", str2);
        bundle.putString("filterValue", "all");
        bundle.putBoolean("needTrack", false);
        bundle.putString("page", "ProductFullImg");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-438919006")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-438919006", new Object[]{this, bundle, Integer.valueOf(i)})).booleanValue();
        } else {
            IDMComponent iDMComponentB = b();
            JSONArray jSONArray = (iDMComponentB == null || (fields = iDMComponentB.getFields()) == null || (jSONObject2 = fields.getJSONObject("gallery")) == null) ? null : jSONObject2.getJSONArray("reviewGalleryList");
            if (jSONArray != null) {
                int i2 = i - 1;
                String string2 = (i2 < 0 || i2 >= jSONArray.size() || (jSONObject = jSONArray.getJSONObject(i2)) == null) ? null : jSONObject.getString("postUrl");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                int size = jSONArray.size();
                int i3 = 0;
                int size2 = 0;
                boolean z = false;
                while (i3 < size) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                    if (jSONObject3 != null && (string = jSONObject3.getString("postUrl")) != null && string.length() != 0) {
                        if (!z && kotlin.jvm.internal.i.a(string, string2)) {
                            size2 = arrayList2.size();
                            z = true;
                        }
                        arrayList2.add(string);
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-639489049")) {
                            productEvaluationWithImageDTO = (ProductEvaluationWithImageDTO) iSurgeon3.surgeon$dispatch("-639489049", new Object[]{this, jSONObject3, string});
                        } else {
                            ArrayList arrayListC = r.c(new String[]{string});
                            ArrayList arrayList3 = new ArrayList(arrayListC);
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            String string3 = jSONObject3.getString("buyerFeedback");
                            String str3 = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
                            String string4 = jSONObject3.getString("buyerTranslationFeedback");
                            String str4 = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
                            String string5 = jSONObject3.getString("buyerEval");
                            String str5 = string5 == null ? InitSecurityBridge.BLANK_STRING : string5;
                            String string6 = jSONObject3.getString("buyerCountry");
                            String str6 = string6 == null ? InitSecurityBridge.BLANK_STRING : string6;
                            String string7 = jSONObject3.getString("buyerName");
                            String str7 = string7 == null ? InitSecurityBridge.BLANK_STRING : string7;
                            String string8 = jSONObject3.getString("evalDate");
                            String str8 = string8 == null ? InitSecurityBridge.BLANK_STRING : string8;
                            String string9 = jSONObject3.getString("skuInfo");
                            String str9 = string9 == null ? InitSecurityBridge.BLANK_STRING : string9;
                            String string10 = jSONObject3.getString("evaluationId");
                            productEvaluationWithImageDTO = new ProductEvaluationWithImageDTO(arrayListC, arrayList3, arrayList4, arrayList5, str3, str4, str5, str6, str7, str8, str9, string10 == null ? InitSecurityBridge.BLANK_STRING : string10);
                        }
                        arrayList.add(productEvaluationWithImageDTO);
                    }
                    i3++;
                    jSONArray = jSONArray;
                }
                if (arrayList.isEmpty()) {
                    zBooleanValue = false;
                } else {
                    bundle.putParcelableArrayList("inputPicViewList", arrayList);
                    bundle.putStringArray("imgUrls", (String[]) arrayList2.toArray(new String[0]));
                    bundle.putStringArray("thumbnails", (String[]) arrayList2.toArray(new String[0]));
                    bundle.putInt("position", size2);
                    if (string2 != null) {
                        bundle.putString("clickedImageUrl", string2);
                    }
                    zBooleanValue = true;
                }
            }
        }
        if (!zBooleanValue) {
            bundle.putInt("index", i);
        }
        a9.f.a(cVar != null ? cVar.b() : null, bundle, "https://m.aliexpress.com/app/pic_view.html");
    }
}
