package zx;

import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.pageflashservice.IPageFlashService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import yx.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:36:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    public final void a(@NotNull ArrayList arrayList, int i, int i2, @NotNull String str) {
        IPageFlashService iPageFlashService;
        EmptyList emptyList;
        String string;
        JSONObject jSONObject;
        String string2;
        JSONObject jSONObject2;
        yx.a aVar;
        Map mapE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "118268017")) {
            iSurgeon.surgeon$dispatch("118268017", new Object[]{this, arrayList, Integer.valueOf(i), Integer.valueOf(i2), str});
            return;
        }
        i.f(arrayList, "floors");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1994441959")) {
            iPageFlashService = (IPageFlashService) iSurgeon2.surgeon$dispatch("-1994441959", new Object[]{this});
        } else {
            try {
                iPageFlashService = (IPageFlashService) c.getServiceInstance(IPageFlashService.class);
            } catch (Exception unused) {
                iPageFlashService = null;
            }
        }
        if (iPageFlashService == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1133279636")) {
            emptyList = (List) iSurgeon3.surgeon$dispatch("1133279636", new Object[]{this, arrayList, Integer.valueOf(i), Integer.valueOf(i2)});
        } else if (arrayList.isEmpty()) {
            emptyList = EmptyList.INSTANCE;
        } else {
            int i3 = i < 0 ? 0 : i;
            int size = arrayList.size() - 1;
            if (i2 <= size) {
                size = i2;
            }
            if (i3 > size) {
                emptyList = EmptyList.INSTANCE;
            } else {
                List listSubList = arrayList.subList(i3, size + 1);
                EmptyList arrayList2 = new ArrayList();
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectY0 = ((wx.a) it.next()).y0();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1263022446")) {
                        string = (String) iSurgeon4.surgeon$dispatch("1263022446", new Object[]{this, jSONObjectY0});
                    } else if (jSONObjectY0 == null) {
                        string = null;
                    } else {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "1059941736")) {
                            string = (String) iSurgeon5.surgeon$dispatch("1059941736", new Object[]{this, jSONObjectY0});
                        } else {
                            JSONObject jSONObject3 = jSONObjectY0.getJSONObject("trace");
                            String string3 = (jSONObject3 == null || (jSONObject = jSONObject3.getJSONObject("pdpParams")) == null) ? null : jSONObject.getString("pdp_cdi");
                            if (string3 == null) {
                                string = null;
                            } else {
                                try {
                                    JSONObject object = JSON.parseObject(ky.c.a(string3));
                                    if (object == null || (string = object.getString("itemId")) == null || string.length() <= 0) {
                                        string = null;
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                        }
                        if ((string == null || string.length() == 0) && (((string = jSONObjectY0.getString("redirectedId")) == null || string.length() == 0) && ((string = jSONObjectY0.getString("productId")) == null || string.length() <= 0))) {
                            string = null;
                        }
                    }
                    if (string == null) {
                        aVar = null;
                    } else {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "508533671")) {
                            string2 = (String) iSurgeon6.surgeon$dispatch("508533671", new Object[]{this, jSONObjectY0});
                        } else {
                            JSONObject jSONObject4 = (jSONObjectY0 == null || (jSONObject2 = jSONObjectY0.getJSONObject("trace")) == null) ? null : jSONObject2.getJSONObject("pdpParams");
                            string2 = jSONObject4 == null ? null : jSONObject4.getString("pdp_npi");
                        }
                        aVar = new yx.a(string, string2);
                    }
                    if (aVar != null) {
                        arrayList2.add(aVar);
                    }
                }
                emptyList = arrayList2;
            }
        }
        if (emptyList.isEmpty()) {
            return;
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1164790518")) {
            mapE = (Map) iSurgeon7.surgeon$dispatch("1164790518", new Object[]{this, emptyList, str});
        } else if (emptyList.isEmpty()) {
            mapE = i0.e();
        } else {
            LinkedHashMap linkedHashMapD = ag0.i.d("source", OrderSearchActivity.CLICK_CONTROL_SPM, "channel", str);
            Iterable iterable = (Iterable) emptyList;
            linkedHashMapD.put("productIdList", y.N(iterable, ",", (String) null, (String) null, new l<yx.a, CharSequence>() { // from class: com.aliexpress.android.aesearch.common.floor.detailpreload.usecase.DetailPreloadUseCase$buildPreloadParams$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final CharSequence invoke(@NotNull a aVar2) {
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "1381500208")) {
                        return (CharSequence) iSurgeon8.surgeon$dispatch("1381500208", new Object[]{this, aVar2});
                    }
                    i.f(aVar2, "it");
                    return aVar2.b();
                }
            }, 30));
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                String strA = ((yx.a) it2.next()).a();
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                jSONArray.add(strA);
            }
            String jSONString = jSONArray.toJSONString();
            i.e(jSONString, "npiArray.toJSONString()");
            linkedHashMapD.put("pdp_npi", jSONString);
            mapE = linkedHashMapD;
        }
        if (mapE.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject5 = new JSONObject();
            for (Map.Entry entry : mapE.entrySet()) {
                jSONObject5.put((String) entry.getKey(), (String) entry.getValue());
            }
            iPageFlashService.preLoadBatchForBiz("Batch-UltronDetail", jSONObject5);
        } catch (Exception unused3) {
        }
    }
}
