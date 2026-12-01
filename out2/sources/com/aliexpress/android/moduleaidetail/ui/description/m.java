package com.aliexpress.android.moduleaidetail.ui.description;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.AIDetailComponentRegistry$registerDescriptionProviders$1;
import com.aliexpress.android.moduleaidetail.ui.a0;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.ui.i1;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements i1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIDetailComponentRegistry$registerDescriptionProviders$1 a;

    public m(@NotNull AIDetailComponentRegistry$registerDescriptionProviders$1 aIDetailComponentRegistry$registerDescriptionProviders$1) {
        this.a = aIDetailComponentRegistry$registerDescriptionProviders$1;
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.j1
    @NotNull
    public final jt.b a(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-176131882") ? (jt.b) iSurgeon.surgeon$dispatch("-176131882", new Object[]{this, aIProductDetailViewModel, galaxyComponent, renderDataType}) : i1.a.a(this, aIProductDetailViewModel, galaxyComponent, renderDataType);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x023d  */
    /* JADX WARN: Code duplicated, block: B:109:0x024f  */
    /* JADX WARN: Code duplicated, block: B:114:0x025e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0269  */
    /* JADX WARN: Code duplicated, block: B:118:0x0285  */
    /* JADX WARN: Code duplicated, block: B:120:0x028d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0295  */
    /* JADX WARN: Code duplicated, block: B:123:0x0298  */
    /* JADX WARN: Code duplicated, block: B:60:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x015f  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01da  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x0211  */
    /* JADX WARN: Code duplicated, block: B:99:0x0219  */
    @Override // com.aliexpress.android.moduleaidetail.ui.i1
    @NotNull
    public final List b(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull a0 a0Var, @NotNull RenderDataType renderDataType) {
        String string;
        JSONObject jSONObject;
        Object obj;
        JSONObject jSONObject2;
        char c;
        char c2;
        String string2;
        v60.a aVar;
        v60.a aVar2;
        List<IGalaxyComponent> listB;
        ArrayList arrayList;
        String string3;
        JSONObject jSONObject3;
        Object obj2;
        Integer integer;
        ISurgeon iSurgeon;
        int iIntValue;
        ISurgeon iSurgeon2;
        int size;
        int i;
        Object obj3;
        j jVar;
        JSONObject fields;
        com.aliexpress.android.moduleaidetail.ui.c c0Var;
        JSONObject fields2;
        JSONObject fields3;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1825357939")) {
            return (List) iSurgeon3.surgeon$dispatch("1825357939", new Object[]{this, aIProductDetailViewModel, galaxyComponent, a0Var, renderDataType});
        }
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(a0Var, "registry");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        JSONObject fields4 = galaxyComponent.getFields();
        if (fields4 == null) {
            return EmptyList.INSTANCE;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon4, "-1044148365");
        AIDetailComponentRegistry$registerDescriptionProviders$1 aIDetailComponentRegistry$registerDescriptionProviders$1 = this.a;
        if (zSupport) {
            jSONObject2 = (JSONObject) iSurgeon4.surgeon$dispatch("-1044148365", new Object[]{this, fields4});
        } else {
            Object obj4 = fields4.get("itemDesc");
            if (obj4 instanceof JSONObject) {
                jSONObject2 = (JSONObject) obj4;
            } else {
                JSONObject jSONObject4 = fields4.getJSONObject("async");
                jSONObject2 = (jSONObject4 == null || (string = jSONObject4.getString("mountedKey")) == null || string.length() == 0 || (jSONObject = (JSONObject) aIDetailComponentRegistry$registerDescriptionProviders$1.invoke()) == null || (obj = jSONObject.get(string)) == null || !(obj instanceof JSONObject)) ? null : (JSONObject) obj;
            }
        }
        if (jSONObject2 == null) {
            return EmptyList.INSTANCE;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("moduleList");
        JSONArray jSONArray2 = jSONObject2.getJSONArray("mobileDetail");
        JSONArray jSONArray3 = jSONObject2.getJSONArray("mobileStdDetail");
        String string4 = fields4.getString("descVideoUrl");
        JSONArray jSONArray4 = fields4.getJSONArray("urlMatchList");
        JSONObject jSONObject5 = fields4.getJSONObject("extension");
        Boolean bool = fields4.getBoolean("hide");
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon5, "59242542")) {
            c = 0;
            JSONArray jSONArray5 = fields4.getJSONArray("preContent");
            if (jSONArray5 != null) {
                int size2 = jSONArray5.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        c2 = 1;
                        JSONObject jSONObject6 = jSONArray5.getJSONObject(i2);
                        if (jSONObject6 != null && kotlin.jvm.internal.i.a(jSONObject6.getString("type"), "image")) {
                            JSONObject jSONObject7 = jSONObject6.getJSONObject(AHEWrapperView.DATA);
                            if (jSONObject7 != null) {
                                string2 = jSONObject7.getString(DialogData.ActionBtn.ACTION_URL);
                                break;
                            }
                        } else {
                            i2++;
                        }
                    } else {
                        c2 = 1;
                    }
                    string2 = null;
                    break;
                }
            } else {
                string2 = null;
            }
            String strF2 = aIProductDetailViewModel.F2();
            aVar = v60.a.a;
            if (jSONArray != null || jSONArray.isEmpty()) {
                aVar2 = aVar;
                if (jSONArray2 == null && !jSONArray2.isEmpty()) {
                    listB = aVar2.a(jSONArray2, jSONArray4, jSONObject5, strF2);
                } else {
                    if (jSONArray3 != null || jSONArray3.isEmpty()) {
                        return EmptyList.INSTANCE;
                    }
                    listB = aVar2.b(jSONArray3, string4, jSONArray4, jSONObject5, strF2);
                }
            } else {
                listB = aVar.b(jSONArray, string4, jSONArray4, jSONObject5, strF2);
                aVar2 = aVar;
            }
            if (listB.isEmpty()) {
                return EmptyList.INSTANCE;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new n(aIProductDetailViewModel, galaxyComponent, renderDataType));
            arrayList = new ArrayList();
            if (string2 != null && string2.length() != 0) {
                IGalaxyComponent iGalaxyComponentC = aVar2.c("descImage");
                fields2 = iGalaxyComponentC.getFields();
                if (fields2 != null) {
                    JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a(DialogData.ActionBtn.ACTION_URL, string2);
                    kotlin.l lVar = kotlin.l.a;
                    fields2.put("imageInfo", jSONObjectA);
                }
                fields3 = iGalaxyComponentC.getFields();
                if (fields3 != null) {
                    fields3.put("hide", bool);
                }
                arrayList.add(new j(aIProductDetailViewModel, iGalaxyComponentC, renderDataType));
            }
            for (IGalaxyComponent iGalaxyComponent : listB) {
                fields = iGalaxyComponent.getFields();
                if (fields != null) {
                    fields.put("hide", bool);
                }
                if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "descImage")) {
                    c0Var = new j(aIProductDetailViewModel, iGalaxyComponent, renderDataType);
                } else {
                    c0Var = new c0(aIProductDetailViewModel, iGalaxyComponent, renderDataType);
                }
                arrayList.add(c0Var);
            }
            string3 = fields4.getString("descViewMoreText");
            jSONObject3 = (JSONObject) aIDetailComponentRegistry$registerDescriptionProviders$1.invoke();
            if (jSONObject3 != null) {
                obj2 = jSONObject3.get("descFolded");
            } else {
                obj2 = null;
            }
            if (!kotlin.jvm.internal.i.a(obj2, Boolean.FALSE) && string3 != null && string3.length() != 0) {
                integer = fields4.getInteger("descFoldThreshold");
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1355476149")) {
                    Object[] objArr = new Object[2];
                    objArr[c] = this;
                    objArr[c2] = integer;
                    iIntValue = ((Integer) iSurgeon.surgeon$dispatch("-1355476149", objArr)).intValue();
                } else if (integer != null || integer.intValue() < 1) {
                    iIntValue = 5;
                } else {
                    iIntValue = integer.intValue();
                }
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1287143656")) {
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    Object[] objArr2 = new Object[6];
                    objArr2[c] = this;
                    objArr2[1] = arrayList;
                    objArr2[2] = numValueOf;
                    objArr2[3] = string3;
                    objArr2[4] = aIProductDetailViewModel;
                    objArr2[5] = renderDataType;
                    iSurgeon2.surgeon$dispatch("1287143656", objArr2);
                } else {
                    size = arrayList.size();
                    int i3 = 0;
                    for (i = 0; i < size; i++) {
                        obj3 = arrayList.get(i);
                        if (obj3 instanceof j) {
                            jVar = (j) obj3;
                        } else {
                            jVar = null;
                        }
                        if (jVar != null && "descImage".equals(jVar.getData().getCompName()) && (i3 = i3 + 1) >= iIntValue && i < arrayList.size() - 1) {
                            int i4 = i + 1;
                            List<? extends jt.b> listI0 = y.i0(arrayList.subList(i4, arrayList.size()));
                            List listI1 = y.i0(arrayList.subList(0, i4));
                            arrayList.clear();
                            arrayList.addAll(listI1);
                            jVar.W0(listI0);
                            jVar.X0(string3);
                            arrayList.add(new l(aIProductDetailViewModel, aVar2.c("descViewMore"), renderDataType));
                            break;
                        }
                    }
                }
            }
            arrayList2.addAll(arrayList);
            return arrayList2;
        }
        c = 0;
        string2 = (String) iSurgeon5.surgeon$dispatch("59242542", new Object[]{this, fields4});
        c2 = 1;
        String strF3 = aIProductDetailViewModel.F2();
        aVar = v60.a.a;
        if (jSONArray != null) {
            aVar2 = aVar;
            if (jSONArray2 == null) {
                if (jSONArray3 != null) {
                }
                return EmptyList.INSTANCE;
            }
            if (jSONArray3 != null) {
            }
            return EmptyList.INSTANCE;
        }
        aVar2 = aVar;
        if (jSONArray2 == null) {
            if (jSONArray3 != null) {
            }
            return EmptyList.INSTANCE;
        }
        if (jSONArray3 != null) {
        }
        return EmptyList.INSTANCE;
        if (listB.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new n(aIProductDetailViewModel, galaxyComponent, renderDataType));
        arrayList = new ArrayList();
        if (string2 != null) {
            IGalaxyComponent iGalaxyComponentC2 = aVar2.c("descImage");
            fields2 = iGalaxyComponentC2.getFields();
            if (fields2 != null) {
                JSONObject jSONObjectA2 = com.aliexpress.android.aeaicart.ui.a.a(DialogData.ActionBtn.ACTION_URL, string2);
                kotlin.l lVar2 = kotlin.l.a;
                fields2.put("imageInfo", jSONObjectA2);
            }
            fields3 = iGalaxyComponentC2.getFields();
            if (fields3 != null) {
                fields3.put("hide", bool);
            }
            arrayList.add(new j(aIProductDetailViewModel, iGalaxyComponentC2, renderDataType));
        }
        while (r0.hasNext()) {
            fields = iGalaxyComponent.getFields();
            if (fields != null) {
                fields.put("hide", bool);
            }
            if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "descImage")) {
                c0Var = new j(aIProductDetailViewModel, iGalaxyComponent, renderDataType);
            } else {
                c0Var = new c0(aIProductDetailViewModel, iGalaxyComponent, renderDataType);
            }
            arrayList.add(c0Var);
        }
        string3 = fields4.getString("descViewMoreText");
        jSONObject3 = (JSONObject) aIDetailComponentRegistry$registerDescriptionProviders$1.invoke();
        if (jSONObject3 != null) {
            obj2 = jSONObject3.get("descFolded");
        } else {
            obj2 = null;
        }
        if (!kotlin.jvm.internal.i.a(obj2, Boolean.FALSE)) {
            integer = fields4.getInteger("descFoldThreshold");
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1355476149")) {
                Object[] objArr3 = new Object[2];
                objArr3[c] = this;
                objArr3[c2] = integer;
                iIntValue = ((Integer) iSurgeon.surgeon$dispatch("-1355476149", objArr3)).intValue();
            } else if (integer != null) {
                iIntValue = 5;
            } else {
                iIntValue = 5;
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1287143656")) {
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                Object[] objArr4 = new Object[6];
                objArr4[c] = this;
                objArr4[1] = arrayList;
                objArr4[2] = numValueOf2;
                objArr4[3] = string3;
                objArr4[4] = aIProductDetailViewModel;
                objArr4[5] = renderDataType;
                iSurgeon2.surgeon$dispatch("1287143656", objArr4);
            } else {
                size = arrayList.size();
                int i5 = 0;
                while (i < size) {
                    obj3 = arrayList.get(i);
                    if (obj3 instanceof j) {
                        jVar = (j) obj3;
                    } else {
                        jVar = null;
                    }
                    if (jVar != null) {
                        int i6 = i + 1;
                        List<? extends jt.b> listI2 = y.i0(arrayList.subList(i6, arrayList.size()));
                        List listI3 = y.i0(arrayList.subList(0, i6));
                        arrayList.clear();
                        arrayList.addAll(listI3);
                        jVar.W0(listI2);
                        jVar.X0(string3);
                        arrayList.add(new l(aIProductDetailViewModel, aVar2.c("descViewMore"), renderDataType));
                        break;
                    }
                }
            }
        }
        arrayList3.addAll(arrayList);
        return arrayList3;
    }
}
