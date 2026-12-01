package v60;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX WARN: Code duplicated, block: B:108:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:66:0x0123  */
    /* JADX WARN: Code duplicated, block: B:75:0x0142  */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:80:0x0150  */
    /* JADX WARN: Code duplicated, block: B:82:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x0159  */
    /* JADX WARN: Code duplicated, block: B:85:0x0165  */
    /* JADX WARN: Code duplicated, block: B:87:0x0172  */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final List<IGalaxyComponent> a(@NotNull JSONArray jSONArray, @Nullable JSONArray jSONArray2, @Nullable JSONObject jSONObject, @Nullable String str) {
        int iIntValue;
        JSONArray jSONArray3;
        String string;
        String string2;
        String string3;
        JSONObject jSONObjectA;
        JSONObject fields;
        JSONObject fields2;
        JSONArray jSONArray4;
        int size;
        int i;
        JSONObject jSONObject2;
        JSONArray jSONArray5;
        JSONObject fields3;
        JSONObject fields4;
        JSONObject fields5;
        a aVar = this;
        JSONArray jSONArray6 = jSONArray;
        JSONObject jSONObject3 = jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224243954")) {
            return (List) iSurgeon.surgeon$dispatch("-224243954", new Object[]{aVar, jSONArray6, jSONArray2, jSONObject3, str});
        }
        ArrayList arrayList = new ArrayList();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "508520754")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("508520754", new Object[]{aVar, jSONArray6})).intValue();
        } else {
            int i2 = 0;
            int i3 = 0;
            for (int size2 = jSONArray6.size(); i3 < size2; size2 = size2) {
                JSONObject jSONObject4 = jSONArray6.getJSONObject(i3);
                if (jSONObject4 != null) {
                    String string4 = jSONObject4.getString("type");
                    if (string4 == null) {
                        string4 = InitSecurityBridge.BLANK_STRING;
                    }
                    String str2 = string4;
                    if ((str2.equals("image") || str2.equals("img")) && (jSONArray3 = jSONObject4.getJSONArray("images")) != null) {
                        int size3 = jSONArray3.size();
                        int i4 = 0;
                        while (true) {
                            int i5 = i2;
                            if (i4 < size3) {
                                JSONObject jSONObject5 = jSONArray3.getJSONObject(i4);
                                i2 = (jSONObject5 == null || (string = jSONObject5.getString("imgUrl")) == null || string.length() == 0) ? i5 : i5 + 1;
                                i4++;
                            }
                        }
                    }
                    i3++;
                }
                i3++;
            }
            iIntValue = i2;
        }
        aVar.e(iIntValue, str);
        boolean zF = aVar.f(iIntValue);
        int size4 = jSONArray6.size();
        int i6 = 0;
        while (i6 < size4) {
            JSONObject jSONObject6 = jSONArray6.getJSONObject(i6);
            if (jSONObject6 != null && (string2 = jSONObject6.getString("type")) != null) {
                switch (string2.hashCode()) {
                    case 104387:
                        if (string2.equals("img")) {
                            jSONArray4 = jSONObject6.getJSONArray("images");
                            if (jSONArray4 == null) {
                                size = jSONArray4.size();
                                i = 0;
                                while (i < size) {
                                    jSONObject2 = jSONArray4.getJSONObject(i);
                                    if (jSONObject2 == null) {
                                        jSONArray5 = jSONArray4;
                                    } else {
                                        jSONArray5 = jSONArray4;
                                        if (!aVar.d(jSONObject2.getString("imgUrl"))) {
                                            IGalaxyComponent iGalaxyComponentC = aVar.c("descImage");
                                            fields3 = iGalaxyComponentC.getFields();
                                            if (fields3 != null) {
                                                fields3.put("imageInfo", jSONObject2);
                                            }
                                            fields4 = iGalaxyComponentC.getFields();
                                            if (fields4 != null) {
                                                fields4.put("rgb565", Boolean.valueOf(zF));
                                            }
                                            if (jSONArray2 != null && (fields5 = iGalaxyComponentC.getFields()) != null) {
                                                fields5.put("urlMatchList", jSONArray2);
                                            }
                                            arrayList.add(iGalaxyComponentC);
                                        }
                                    }
                                    i++;
                                    aVar = this;
                                    jSONArray4 = jSONArray5;
                                }
                            }
                        }
                        break;
                    case 115312:
                        if (string2.equals("txt")) {
                            string3 = jSONObject6.getString("content");
                            if (string3 == null) {
                                IGalaxyComponent iGalaxyComponentC2 = aVar.c("itemDescriptionText");
                                jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("content", string3);
                                fields = iGalaxyComponentC2.getFields();
                                if (fields != null) {
                                    fields.put("textInfo", jSONObjectA);
                                }
                                if (jSONObject3 != null && (fields2 = iGalaxyComponentC2.getFields()) != null) {
                                    fields2.put("extendInfo", jSONObject3);
                                }
                                arrayList.add(iGalaxyComponentC2);
                            }
                        }
                        break;
                    case 3556653:
                        if (string2.equals(AEDetailRichTextBannerItem.TYPE_TEXT)) {
                            string3 = jSONObject6.getString("content");
                            if (string3 == null) {
                                IGalaxyComponent iGalaxyComponentC3 = aVar.c("itemDescriptionText");
                                jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("content", string3);
                                fields = iGalaxyComponentC3.getFields();
                                if (fields != null) {
                                    fields.put("textInfo", jSONObjectA);
                                }
                                if (jSONObject3 != null) {
                                    fields2.put("extendInfo", jSONObject3);
                                }
                                arrayList.add(iGalaxyComponentC3);
                            }
                        }
                        break;
                    case 100313435:
                        if (string2.equals("image")) {
                            jSONArray4 = jSONObject6.getJSONArray("images");
                            if (jSONArray4 == null) {
                                size = jSONArray4.size();
                                i = 0;
                                while (i < size) {
                                    jSONObject2 = jSONArray4.getJSONObject(i);
                                    if (jSONObject2 == null) {
                                        jSONArray5 = jSONArray4;
                                    } else {
                                        jSONArray5 = jSONArray4;
                                        if (!aVar.d(jSONObject2.getString("imgUrl"))) {
                                            IGalaxyComponent iGalaxyComponentC4 = aVar.c("descImage");
                                            fields3 = iGalaxyComponentC4.getFields();
                                            if (fields3 != null) {
                                                fields3.put("imageInfo", jSONObject2);
                                            }
                                            fields4 = iGalaxyComponentC4.getFields();
                                            if (fields4 != null) {
                                                fields4.put("rgb565", Boolean.valueOf(zF));
                                            }
                                            if (jSONArray2 != null) {
                                                fields5.put("urlMatchList", jSONArray2);
                                            }
                                            arrayList.add(iGalaxyComponentC4);
                                        }
                                    }
                                    i++;
                                    aVar = this;
                                    jSONArray4 = jSONArray5;
                                }
                            }
                        }
                        break;
                }
            }
            i6++;
            aVar = this;
            jSONArray6 = jSONArray;
            jSONObject3 = jSONObject;
        }
        return arrayList;
    }

    @NotNull
    public final List<IGalaxyComponent> b(@NotNull JSONArray jSONArray, @Nullable String str, @Nullable JSONArray jSONArray2, @Nullable JSONObject jSONObject, @Nullable String str2) {
        int iIntValue;
        String string;
        JSONObject jSONObject2;
        JSONObject fields;
        JSONObject fields2;
        JSONObject fields3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132179202")) {
            return (List) iSurgeon.surgeon$dispatch("-132179202", new Object[]{this, jSONArray, str, jSONArray2, jSONObject, str2});
        }
        ArrayList arrayList = new ArrayList();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "496811081")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("496811081", new Object[]{this, jSONArray})).intValue();
        } else {
            int size = jSONArray.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                if (jSONObject3 != null && i.a(jSONObject3.getString("type"), "image")) {
                    i++;
                }
            }
            iIntValue = i;
        }
        e(iIntValue, str2);
        boolean zF = f(iIntValue);
        int size2 = jSONArray.size();
        for (int i3 = 0; i3 < size2; i3++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i3);
            if (jSONObject4 != null && (string = jSONObject4.getString("type")) != null && (jSONObject2 = jSONObject4.getJSONObject(AHEWrapperView.DATA)) != null) {
                int iHashCode = string.hashCode();
                if (iHashCode != 3556653) {
                    if (iHashCode != 100313435) {
                        if (iHashCode == 112202875 && string.equals("video") && str != null && str.length() != 0) {
                            IGalaxyComponent iGalaxyComponentC = c("descMedia");
                            JSONObject fields4 = iGalaxyComponentC.getFields();
                            if (fields4 != null) {
                                fields4.put("mediaInfo", jSONObject2);
                            }
                            JSONObject fields5 = iGalaxyComponentC.getFields();
                            if (fields5 != null) {
                                fields5.put("descVideoUrl", str);
                            }
                            if (jSONObject != null && (fields3 = iGalaxyComponentC.getFields()) != null) {
                                fields3.put("extendInfo", jSONObject);
                            }
                            arrayList.add(iGalaxyComponentC);
                        }
                    } else if (string.equals("image") && d(jSONObject2.getString(DialogData.ActionBtn.ACTION_URL))) {
                        IGalaxyComponent iGalaxyComponentC2 = c("descImage");
                        JSONObject fields6 = iGalaxyComponentC2.getFields();
                        if (fields6 != null) {
                            fields6.put("imageInfo", jSONObject2);
                        }
                        JSONObject fields7 = iGalaxyComponentC2.getFields();
                        if (fields7 != null) {
                            fields7.put("rgb565", Boolean.valueOf(zF));
                        }
                        if (jSONArray2 != null && (fields2 = iGalaxyComponentC2.getFields()) != null) {
                            fields2.put("urlMatchList", jSONArray2);
                        }
                        arrayList.add(iGalaxyComponentC2);
                    }
                } else if (string.equals(AEDetailRichTextBannerItem.TYPE_TEXT)) {
                    IGalaxyComponent iGalaxyComponentC3 = c("itemDescriptionText");
                    JSONObject fields8 = iGalaxyComponentC3.getFields();
                    if (fields8 != null) {
                        fields8.put("textInfo", jSONObject2);
                    }
                    if (jSONObject != null && (fields = iGalaxyComponentC3.getFields()) != null) {
                        fields.put("extendInfo", jSONObject);
                    }
                    arrayList.add(iGalaxyComponentC3);
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final IGalaxyComponent c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752362383")) {
            return (IGalaxyComponent) iSurgeon.surgeon$dispatch("-752362383", new Object[]{this, str});
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("compName", str);
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject);
        return new GalaxyComponent(jSONObject2, "native", null, null);
    }

    public final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718150627")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1718150627", new Object[]{this, str})).booleanValue();
        }
        return !(str == null || str.length() == 0);
    }

    public final void e(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774017902")) {
            iSurgeon.surgeon$dispatch("-1774017902", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        if (i >= 50) {
            HashMap map = new HashMap();
            map.put("productId", str == null ? InitSecurityBridge.BLANK_STRING : str);
            map.put("imageCount", i + '#' + str);
            ke.i.u("Detail_Description_Image_Count", map);
        }
    }

    public final boolean f(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "348313096")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("348313096", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return i > 20;
    }
}
