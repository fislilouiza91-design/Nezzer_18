package com.aliexpress.android.aehome.modules.topBar.viewmodel;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.TopBarItemType;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import lw.g;
import lw.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends com.aliexpress.android.aehome.modules.base.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0037a b = new C0037a();

    @NotNull
    public g a = new g(0);

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.topBar.viewmodel.a$a, reason: collision with other inner class name */
    public static final class C0037a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g a(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-8956433")) {
                return (g) iSurgeon.surgeon$dispatch("-8956433", new Object[]{this, jSONObject});
            }
            JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("name", "ae_home_kr_topBar");
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObjectA.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject2);
            JSONObject jSONObject3 = jSONObject.getJSONObject("extension");
            if (jSONObject3 != null) {
                jSONObjectA.put("extension", jSONObject3);
            }
            a aVar = new a();
            aVar.b(jSONObjectA);
            return aVar.c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111 A[SYNTHETIC] */
    @Override // com.aliexpress.android.aehome.modules.base.a
    public final void a(@NotNull JSONObject jSONObject) {
        JSONArray jSONArrayE;
        boolean zBooleanValue;
        EmptyList emptyList;
        Object obj;
        h hVar;
        int i = 2;
        char c = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594987996")) {
            iSurgeon.surgeon$dispatch("1594987996", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        if (jSONObject2 == null) {
            this.a = new g(0);
            return;
        }
        String strD = d(jSONObject2.getString("titleImage"));
        String strD2 = d(jSONObject2.getString("lightTitleImage"));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-65356329")) {
            jSONArrayE = (JSONArray) iSurgeon2.surgeon$dispatch("-65356329", new Object[]{this, jSONObject2});
        } else {
            jSONArrayE = e(jSONObject2, "homeItems");
            if (jSONArrayE == null && (jSONArrayE = e(jSONObject2, "items")) == null) {
                jSONArrayE = e(jSONObject2, "item");
            }
        }
        if (jSONArrayE == null || jSONArrayE.isEmpty()) {
            zBooleanValue = true;
            emptyList = EmptyList.INSTANCE;
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1718430828")) {
                emptyList = (List) iSurgeon3.surgeon$dispatch("-1718430828", new Object[]{this, jSONArrayE});
            } else {
                EmptyList arrayList = new ArrayList(jSONArrayE.size());
                int size = jSONArrayE.size();
                int i2 = 0;
                while (i2 < size) {
                    JSONObject jSONObject3 = jSONArrayE.getJSONObject(i2);
                    if (jSONObject3 != null) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1681064446")) {
                            Object[] objArr = new Object[i];
                            objArr[0] = this;
                            objArr[c] = jSONObject3;
                            hVar = (h) iSurgeon4.surgeon$dispatch("-1681064446", objArr);
                        } else {
                            TopBarItemType topBarItemTypeA = TopBarItemType.INSTANCE.a(jSONObject3.getString("type"));
                            if (topBarItemTypeA == null) {
                                hVar = null;
                            } else {
                                hVar = new h(topBarItemTypeA, d(jSONObject3.getString("imgUrl")), d(jSONObject3.getString("actionUrl")), d(jSONObject3.getString("itemBgColor")));
                            }
                            if (hVar == null) {
                                arrayList.add(hVar);
                            }
                        }
                        if (hVar == null) {
                            arrayList.add(hVar);
                        }
                    }
                    i2++;
                    i = 2;
                    c = 1;
                }
                emptyList = arrayList;
            }
            zBooleanValue = true;
        }
        EmptyList emptyList2 = emptyList;
        JSONObject jSONObject4 = jSONObject.getJSONObject("extension");
        String strD3 = d(jSONObject4 != null ? jSONObject4.getString("spmc") : null);
        if (strD3 == null) {
            strD3 = "topbar";
        }
        String str = strD3;
        String strD4 = d(jSONObject2.getString("lottieUrlStr"));
        String strD5 = d(jSONObject2.getString("appendCoinString"));
        String strD6 = d(jSONObject2.getString("pillBgColor"));
        String strD7 = d(jSONObject2.getString("fontColor"));
        String strD8 = d(jSONObject2.getString("arrowImgUrl"));
        try {
            obj = Result.constructor-impl(jSONObject2.getBoolean("needShowPigRedPoint"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.a = new g(strD, strD2, emptyList2, str, strD4, strD5, strD6, strD7, strD8, jSONObject2.getBooleanValue("hideCoin"), zBooleanValue);
    }

    @NotNull
    public final g c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-705337671") ? (g) iSurgeon.surgeon$dispatch("-705337671", new Object[]{this}) : this.a;
    }

    public final String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229331624")) {
            return (String) iSurgeon.surgeon$dispatch("229331624", new Object[]{this, str});
        }
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public final JSONArray e(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232005432")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("232005432", new Object[]{this, jSONObject, str});
        }
        try {
            return jSONObject.getJSONArray(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
