package com.aliexpress.android.moduleaidetail.ui.description;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String g;

    @Nullable
    public final String h;

    @Nullable
    public final JSONArray i;

    @Nullable
    public final JSONObject j;

    @Nullable
    public final JSONObject k;

    @Nullable
    public final JSONObject l;

    @Nullable
    public final JSONObject m;

    @Nullable
    public final JSONObject n;

    @Nullable
    public final String o;
    public final boolean p;

    @Nullable
    public final String q;

    @Nullable
    public final String r;

    @Nullable
    public final JSONObject s;

    @Nullable
    public final String t;

    @Nullable
    public final String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:314:0x03fd  */
    public n(AIProductDetailViewModel aIProductDetailViewModel, GalaxyComponent galaxyComponent, RenderDataType renderDataType) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        JSONArray jSONArray;
        JSONObject jSONObject;
        String string;
        JSONObject fields;
        JSONArray jSONArray2;
        JSONObject fields2;
        JSONArray jSONArray3;
        String string2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject fields3;
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        try {
            JSONObject fields4 = galaxyComponent.getFields();
            obj = Result.constructor-impl(fields4 != null ? fields4.getString("title") : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        this.g = (String) (Result.isFailure-impl(obj) ? null : obj);
        try {
            JSONObject fields5 = galaxyComponent.getFields();
            obj2 = Result.constructor-impl(fields5 != null ? fields5.getString("productId") : null);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.h = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        try {
            JSONObject fields6 = galaxyComponent.getFields();
            obj3 = Result.constructor-impl((fields6 == null || !fields6.containsKey("outerProps") || (fields3 = galaxyComponent.getFields()) == null) ? null : fields3.getJSONArray("outerProps"));
        } catch (Throwable th3) {
            obj3 = Result.constructor-impl(kotlin.g.a(th3));
        }
        this.i = (JSONArray) (Result.isFailure-impl(obj3) ? null : obj3);
        try {
            JSONObject fields7 = galaxyComponent.getFields();
            obj4 = Result.constructor-impl(fields7 != null ? fields7.getJSONObject("sellingPointInfo") : null);
        } catch (Throwable th4) {
            obj4 = Result.constructor-impl(kotlin.g.a(th4));
        }
        this.j = (JSONObject) (Result.isFailure-impl(obj4) ? null : obj4);
        int i = 0;
        try {
            JSONObject fields8 = galaxyComponent.getFields();
            JSONArray jSONArray4 = fields8 != null ? fields8.getJSONArray("preContent") : null;
            if (jSONArray4 == null) {
                jSONObject4 = null;
                break;
            }
            int size = jSONArray4.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    jSONObject4 = null;
                    break;
                }
                JSONObject jSONObject5 = jSONArray4.getJSONObject(i2);
                if (jSONObject5 != null && kotlin.jvm.internal.i.a(jSONObject5.getString("type"), "brandPlus")) {
                    jSONObject4 = jSONObject5.getJSONObject(AHEWrapperView.DATA);
                    break;
                }
                i2++;
            }
            obj5 = Result.constructor-impl(jSONObject4);
        } catch (Throwable th5) {
            obj5 = Result.constructor-impl(kotlin.g.a(th5));
        }
        this.k = (JSONObject) (Result.isFailure-impl(obj5) ? null : obj5);
        try {
            JSONObject fields9 = galaxyComponent.getFields();
            JSONArray jSONArray5 = fields9 != null ? fields9.getJSONArray("preContent") : null;
            if (jSONArray5 == null) {
                jSONObject3 = null;
                break;
            }
            int size2 = jSONArray5.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    jSONObject3 = null;
                    break;
                }
                JSONObject jSONObject6 = jSONArray5.getJSONObject(i3);
                if (jSONObject6 != null && kotlin.jvm.internal.i.a(jSONObject6.getString("type"), "richText")) {
                    jSONObject3 = jSONObject6.getJSONObject(AHEWrapperView.DATA);
                    break;
                }
                i3++;
            }
            obj6 = Result.constructor-impl(jSONObject3);
        } catch (Throwable th6) {
            obj6 = Result.constructor-impl(kotlin.g.a(th6));
        }
        this.l = (JSONObject) (Result.isFailure-impl(obj6) ? null : obj6);
        try {
            JSONObject fields10 = galaxyComponent.getFields();
            JSONArray jSONArray6 = fields10 != null ? fields10.getJSONArray("preContent") : null;
            if (jSONArray6 != null) {
                int size3 = jSONArray6.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size3) {
                        JSONObject jSONObject7 = jSONArray6.getJSONObject(i4);
                        if (jSONObject7 != null && kotlin.jvm.internal.i.a(jSONObject7.getString("type"), "material")) {
                            JSONObject jSONObject8 = jSONObject7.getJSONObject(AHEWrapperView.DATA);
                            if (jSONObject8 != null) {
                                jSONObject2 = jSONObject8.getJSONObject("materials");
                                break;
                            }
                        }
                        i4++;
                    }
                    jSONObject2 = null;
                    break;
                }
            } else {
                jSONObject2 = null;
                break;
            }
            obj7 = Result.constructor-impl(jSONObject2);
        } catch (Throwable th7) {
            obj7 = Result.constructor-impl(kotlin.g.a(th7));
        }
        this.m = (JSONObject) (Result.isFailure-impl(obj7) ? null : obj7);
        try {
            JSONObject fields11 = galaxyComponent.getFields();
            JSONArray jSONArray7 = fields11 != null ? fields11.getJSONArray("preContent") : null;
            if (jSONArray7 != null) {
                int size4 = jSONArray7.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size4) {
                        JSONObject jSONObject9 = jSONArray7.getJSONObject(i5);
                        if (jSONObject9 != null && kotlin.jvm.internal.i.a(jSONObject9.getString("type"), "image")) {
                            JSONObject jSONObject10 = jSONObject9.getJSONObject(AHEWrapperView.DATA);
                            if (jSONObject10 != null) {
                                string2 = jSONObject10.getString(DialogData.ActionBtn.ACTION_URL);
                                break;
                            }
                        }
                        i5++;
                    }
                    string2 = null;
                    break;
                }
            } else {
                string2 = null;
                break;
            }
            obj8 = Result.constructor-impl(string2);
        } catch (Throwable th8) {
            obj8 = Result.constructor-impl(kotlin.g.a(th8));
        }
        try {
            JSONObject fields12 = galaxyComponent.getFields();
            obj9 = Result.constructor-impl(fields12 != null ? fields12.getJSONObject("AIGuide") : null);
        } catch (Throwable th9) {
            obj9 = Result.constructor-impl(kotlin.g.a(th9));
        }
        this.n = (JSONObject) (Result.isFailure-impl(obj9) ? null : obj9);
        try {
            JSONObject fields13 = galaxyComponent.getFields();
            obj10 = Result.constructor-impl(fields13 != null ? fields13.getString("reportText") : null);
        } catch (Throwable th10) {
            obj10 = Result.constructor-impl(kotlin.g.a(th10));
        }
        this.o = (String) (Result.isFailure-impl(obj10) ? null : obj10);
        try {
            JSONObject fields14 = galaxyComponent.getFields();
            obj11 = Result.constructor-impl(Boolean.valueOf(fields14 != null ? fields14.getBooleanValue("showPropsGroups") : false));
        } catch (Throwable th11) {
            obj11 = Result.constructor-impl(kotlin.g.a(th11));
        }
        this.p = ((Boolean) (Result.isFailure-impl(obj11) ? Boolean.FALSE : obj11)).booleanValue();
        try {
            JSONObject fields15 = galaxyComponent.getFields();
            obj12 = Result.constructor-impl((fields15 == null || !fields15.containsKey("propGroups") || (fields2 = galaxyComponent.getFields()) == null || (jSONArray3 = fields2.getJSONArray("propGroups")) == null) ? null : jSONArray3.toJSONString());
        } catch (Throwable th12) {
            obj12 = Result.constructor-impl(kotlin.g.a(th12));
        }
        this.q = (String) (Result.isFailure-impl(obj12) ? null : obj12);
        try {
            JSONObject fields16 = galaxyComponent.getFields();
            obj13 = Result.constructor-impl((fields16 == null || !fields16.containsKey("allAppGroups") || (fields = galaxyComponent.getFields()) == null || (jSONArray2 = fields.getJSONArray("allAppGroups")) == null) ? null : jSONArray2.toJSONString());
        } catch (Throwable th13) {
            obj13 = Result.constructor-impl(kotlin.g.a(th13));
        }
        this.r = (String) (Result.isFailure-impl(obj13) ? null : obj13);
        try {
            JSONObject fields17 = galaxyComponent.getFields();
            obj14 = Result.constructor-impl(fields17 != null ? fields17.getJSONObject("productSheet") : null);
        } catch (Throwable th14) {
            obj14 = Result.constructor-impl(kotlin.g.a(th14));
        }
        this.s = (JSONObject) (Result.isFailure-impl(obj14) ? null : obj14);
        try {
            JSONObject fields18 = galaxyComponent.getFields();
            obj15 = Result.constructor-impl(fields18 != null ? fields18.getString("preContentTitle") : null);
        } catch (Throwable th15) {
            obj15 = Result.constructor-impl(kotlin.g.a(th15));
        }
        this.t = (String) (Result.isFailure-impl(obj15) ? null : obj15);
        try {
            JSONObject fields19 = galaxyComponent.getFields();
            String string3 = fields19 != null ? fields19.getString("sizeChartUrl") : null;
            if (string3 == null || string3.length() == 0) {
                JSONObject fields20 = galaxyComponent.getFields();
                if (fields20 == null || (obj17 = fields20.get("skuPropertyList")) == null) {
                    string3 = null;
                    break;
                }
                if (!(obj17 instanceof JSONArray)) {
                    if (obj17 instanceof String) {
                        try {
                            obj18 = Result.constructor-impl(JSON.parseArray((String) obj17));
                        } catch (Throwable th16) {
                            obj18 = Result.constructor-impl(kotlin.g.a(th16));
                        }
                        jSONArray = (JSONArray) (Result.isFailure-impl(obj18) ? null : obj18);
                        if (jSONArray == null) {
                        }
                    }
                    string3 = null;
                    break;
                }
                jSONArray = (JSONArray) obj17;
                int size5 = jSONArray.size();
                while (true) {
                    if (i >= size5) {
                        string3 = null;
                        break;
                    }
                    JSONObject jSONObject11 = jSONArray.getJSONObject(i);
                    if (jSONObject11 != null && (jSONObject = jSONObject11.getJSONObject("sizeInfo")) != null && jSONObject.getBooleanValue("hasSizeInfo") && (string = jSONObject.getString(DialogData.ActionBtn.ACTION_URL)) != null && string.length() != 0) {
                        string3 = string;
                        break;
                    }
                    i++;
                }
                this.u = (String) (Result.isFailure-impl(obj16) ? null : obj16);
            }
            obj16 = Result.constructor-impl(string3);
        } catch (Throwable th17) {
            obj16 = Result.constructor-impl(kotlin.g.a(th17));
        }
        this.u = (String) (Result.isFailure-impl(obj16) ? null : obj16);
    }

    @Nullable
    public final JSONObject T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "887750209") ? (JSONObject) iSurgeon.surgeon$dispatch("887750209", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1343125087") ? (String) iSurgeon.surgeon$dispatch("1343125087", new Object[]{this}) : this.r;
    }

    @Nullable
    public final JSONObject V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1268573012") ? (JSONObject) iSurgeon.surgeon$dispatch("1268573012", new Object[]{this}) : this.k;
    }

    @Nullable
    public final JSONObject W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197284759") ? (JSONObject) iSurgeon.surgeon$dispatch("197284759", new Object[]{this}) : this.m;
    }

    @Nullable
    public final JSONArray X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1544546178") ? (JSONArray) iSurgeon.surgeon$dispatch("-1544546178", new Object[]{this}) : this.i;
    }

    @Nullable
    public final String Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1095043955") ? (String) iSurgeon.surgeon$dispatch("-1095043955", new Object[]{this}) : this.t;
    }

    @Nullable
    public final String Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "444834645") ? (String) iSurgeon.surgeon$dispatch("444834645", new Object[]{this}) : this.h;
    }

    @Nullable
    public final JSONObject a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1170586875") ? (JSONObject) iSurgeon.surgeon$dispatch("-1170586875", new Object[]{this}) : this.s;
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2001034430") ? (String) iSurgeon.surgeon$dispatch("-2001034430", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1981150292") ? (String) iSurgeon.surgeon$dispatch("-1981150292", new Object[]{this}) : this.o;
    }

    @Nullable
    public final JSONObject d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752041886") ? (JSONObject) iSurgeon.surgeon$dispatch("-1752041886", new Object[]{this}) : this.l;
    }

    @Nullable
    public final JSONObject e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2044672249") ? (JSONObject) iSurgeon.surgeon$dispatch("-2044672249", new Object[]{this}) : this.j;
    }

    public final boolean f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-671523374") ? ((Boolean) iSurgeon.surgeon$dispatch("-671523374", new Object[]{this})).booleanValue() : this.p;
    }

    @Nullable
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-387768195") ? (String) iSurgeon.surgeon$dispatch("-387768195", new Object[]{this}) : this.u;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-698794941") ? (String) iSurgeon.surgeon$dispatch("-698794941", new Object[]{this}) : this.g;
    }
}
