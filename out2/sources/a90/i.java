package a90;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a m = new a();
    public final int a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @NotNull
    public final String i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @NotNull
    public final String l;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final JSONObject a(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2112650756")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("-2112650756", new Object[]{this, str, bool, str2, str3, null});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bold", bool);
            if (str2 == null) {
                str2 = CssStyle.DEFAULT_TEXT_COLOR;
            }
            jSONObject.put("color", str2);
            if (str == null) {
                str = "15";
            }
            jSONObject.put("fontSize", str);
            if (str3 == null) {
                str3 = "700";
            }
            jSONObject.put("fontWeight", str3);
            jSONObject.put("strikethrough", "false");
            return jSONObject;
        }
    }

    public i(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11) {
        kotlin.jvm.internal.i.f(str, "summaryTitle");
        kotlin.jvm.internal.i.f(str2, "originTotalPrice");
        kotlin.jvm.internal.i.f(str3, "discountFee");
        kotlin.jvm.internal.i.f(str4, "subtotalFee");
        kotlin.jvm.internal.i.f(str5, "savedText");
        kotlin.jvm.internal.i.f(str6, "couponTitle");
        kotlin.jvm.internal.i.f(str7, "shippingFee");
        kotlin.jvm.internal.i.f(str8, "chargesText");
        kotlin.jvm.internal.i.f(str9, "placeholderAmount");
        kotlin.jvm.internal.i.f(str10, "totalTitle");
        kotlin.jvm.internal.i.f(str11, "placeOrderText");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        Object obj;
        JSONObject jSONObject2;
        i iVar2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        a aVar2;
        String str7;
        String str8;
        String string;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONArray jSONArray;
        JSONObject jSONObject5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314024777")) {
            iSurgeon.surgeon$dispatch("-314024777", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("summaryLines", jSONArray2);
        l lVar = l.a;
        jSONObject6.put("id", "TOTAL_SUMMARY");
        jSONObject6.put("tag", "aeg_summary_checkout_std");
        jSONObject6.put("type", "aeg_summary_checkout_std");
        jSONObject6.put("compName", "aeg_summary_checkout_std");
        jSONObject6.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject7);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject6, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        JSONObject jSONObject8 = jSONObject.getJSONObject("summary");
        JSONArray jSONArray3 = (jSONObject8 == null || (jSONObject5 = jSONObject8.getJSONObject("summaryTabVO")) == null) ? null : jSONObject5.getJSONArray("priceBlockList");
        if (jSONArray3 == null) {
            if (jSONArray3 != null) {
                obj = jSONArray3.get(0);
            } else {
                obj = null;
            }
            if (obj instanceof JSONObject) {
                jSONObject2 = (JSONObject) obj;
            } else {
                jSONObject2 = null;
            }
        } else {
            if ((jSONObject8 != null ? jSONObject8.size() : 0) > 1) {
                Iterator it = jSONArray3.iterator();
                loop0: while (true) {
                    jSONObject2 = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break loop0;
                        }
                        Object next = it.next();
                        boolean z = next instanceof JSONObject;
                        JSONObject jSONObject9 = z ? (JSONObject) next : null;
                        Object obj2 = (jSONObject9 == null || (jSONArray = jSONObject9.getJSONArray("splitOrderItemsIds")) == null) ? null : jSONArray.get(0);
                        if (y.A(iVar.a(), obj2 instanceof String ? (String) obj2 : null)) {
                            if (z) {
                                jSONObject2 = (JSONObject) next;
                            }
                        }
                    }
                }
            } else {
                if (jSONArray3 != null) {
                    obj = jSONArray3.get(0);
                } else {
                    obj = null;
                }
                if (obj instanceof JSONObject) {
                    jSONObject2 = (JSONObject) obj;
                } else {
                    jSONObject2 = null;
                }
            }
        }
        JSONObject jSONObject10 = new JSONObject();
        JSONObject jSONObject11 = new JSONObject();
        jSONObject11.put("title", this.b);
        Boolean bool = Boolean.TRUE;
        String str9 = "titlePrevious";
        jSONObject11.put("titlePrevious", bool);
        a aVar3 = m;
        jSONObject11.put("style", aVar3.a(null, bool, null, null));
        l lVar2 = l.a;
        jSONObject10.put("title", jSONObject11);
        jSONObject10.put("type", "TITLE");
        jSONArray2.add(jSONObject10);
        String str10 = this.i;
        String str11 = this.h;
        String str12 = this.g;
        String str13 = this.j;
        String str14 = this.f;
        if (jSONObject2 == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1692442992")) {
                iSurgeon2.surgeon$dispatch("1692442992", new Object[]{this, jSONArray2});
            } else {
                JSONObject jSONObject12 = new JSONObject();
                JSONObject jSONObject13 = new JSONObject();
                jSONObject13.put("title", this.c);
                jSONObject13.put("titlePrevious", bool);
                Boolean bool2 = Boolean.FALSE;
                jSONObject13.put("style", aVar3.a("12", bool2, "#666666", "0"));
                jSONObject12.put("title", jSONObject13);
                jSONObject12.put("hideBottomLine", "true");
                JSONObject jSONObject14 = new JSONObject();
                jSONObject14.put("content", str13);
                jSONObject14.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject12.put("content", jSONObject14);
                jSONArray2.add(jSONObject12);
                JSONObject jSONObject15 = new JSONObject();
                JSONObject jSONObject16 = new JSONObject();
                iVar2 = this;
                jSONObject16.put("title", iVar2.d);
                jSONObject16.put("titlePrevious", bool);
                jSONObject16.put("style", aVar3.a("12", bool2, "#666666", "0"));
                JSONObject jSONObjectA = androidx.core.os.l.a(jSONObject15, "title", jSONObject16, "content", str13);
                jSONObjectA.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject15.put("content", jSONObjectA);
                jSONObject15.put("hideBottomLine", "true");
                jSONArray2.add(jSONObject15);
                JSONObject jSONObject17 = new JSONObject();
                JSONObject jSONObject18 = new JSONObject();
                jSONObject18.put("title", iVar2.e);
                jSONObject18.put("titlePrevious", bool);
                jSONObject18.put("style", aVar3.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
                JSONObject jSONObjectA2 = androidx.core.os.l.a(jSONObject17, "title", jSONObject18, "content", str13);
                jSONObjectA2.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject17.put("content", jSONObjectA2);
                jSONArray2.add(jSONObject17);
                JSONObject jSONObject19 = new JSONObject();
                JSONObject jSONObject20 = new JSONObject();
                jSONObject20.put("title", str14);
                jSONObject20.put("titlePrevious", bool);
                jSONObject20.put("style", aVar3.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
                JSONObject jSONObjectA3 = androidx.core.os.l.a(jSONObject19, "title", jSONObject20, "content", str13);
                jSONObjectA3.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject19.put("content", jSONObjectA3);
                jSONArray2.add(jSONObject19);
                JSONObject jSONObject21 = new JSONObject();
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("title", str12);
                jSONObject22.put("titlePrevious", bool);
                jSONObject22.put("style", aVar3.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
                JSONObject jSONObjectA4 = androidx.core.os.l.a(jSONObject21, "title", jSONObject22, "content", str13);
                jSONObjectA4.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject21.put("content", jSONObjectA4);
                jSONArray2.add(jSONObject21);
                JSONObject jSONObject23 = new JSONObject();
                JSONObject jSONObject24 = new JSONObject();
                jSONObject24.put("title", str11);
                jSONObject24.put("titlePrevious", bool);
                jSONObject24.put("style", aVar3.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
                JSONObject jSONObjectA5 = androidx.core.os.l.a(jSONObject23, "title", jSONObject24, "content", str13);
                jSONObjectA5.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject23.put("content", jSONObjectA5);
                jSONArray2.add(jSONObject23);
                JSONObject jSONObject25 = new JSONObject();
                JSONObject jSONObject26 = new JSONObject();
                jSONObject26.put("title", str10);
                jSONObject26.put("titlePrevious", bool);
                jSONObject26.put("style", aVar3.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
                JSONObject jSONObjectA6 = androidx.core.os.l.a(jSONObject25, "title", jSONObject26, "content", str13);
                jSONObjectA6.put("style", aVar3.a("12", bool, "#00000000", "0"));
                jSONObject25.put("content", jSONObjectA6);
                jSONArray2.add(jSONObject25);
            }
            List<jt.b> listC = aVar.c();
            kotlin.jvm.internal.i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
            List listB = p.b(listC);
            poDMComponent.setFloorIndex(iVar2.a);
            listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray4 = jSONObject2.getJSONArray("summaryLines");
        if (jSONArray4 != null) {
            Iterator it2 = jSONArray4.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Iterator it3 = it2;
                JSONObject jSONObject27 = next2 instanceof JSONObject ? (JSONObject) next2 : null;
                String string2 = jSONObject27 != null ? jSONObject27.getString("type") : null;
                String str15 = str9;
                if (kotlin.jvm.internal.i.a(string2, "CART_TOTAL")) {
                    str8 = str14;
                    new j(this.k, this.l).a(jSONObject27, iVar, aVar);
                } else {
                    str8 = str14;
                    if (!kotlin.jvm.internal.i.a(string2, "CART_TOTAL_SAVED")) {
                        if (jSONObject27 != null) {
                            if (kotlin.jvm.internal.i.a(jSONObject27.get("type"), "CART_ORIGIN_PRICE_TOTAL") || kotlin.jvm.internal.i.a(jSONObject27.get("type"), "CART_ITEM_DISCOUNT_TOTAL")) {
                                jSONObject27.put("hideBottomLine", "true");
                            }
                            JSONObject jSONObject28 = jSONObject27.getJSONObject("content");
                            if (jSONObject28 != null && (jSONObject4 = jSONObject28.getJSONObject("style")) != null) {
                                jSONObject4.put("fontSize", "12");
                            }
                            JSONObject jSONObject29 = jSONObject27.getJSONObject("title");
                            if (jSONObject29 != null && (jSONObject3 = jSONObject29.getJSONObject("style")) != null) {
                                jSONObject3.put("fontSize", "12");
                            }
                            JSONObject jSONObject30 = jSONObject27.getJSONObject("title");
                            if (jSONObject30 != null && (string = jSONObject30.getString("title")) != null) {
                                arrayList.add(string);
                                l lVar3 = l.a;
                            }
                            l lVar4 = l.a;
                        } else {
                            jSONObject27 = null;
                        }
                        jSONArray2.add(jSONObject27);
                    }
                }
                it2 = it3;
                str9 = str15;
                str14 = str8;
            }
            str = str9;
            l lVar5 = l.a;
            str2 = str14;
        } else {
            str = "titlePrevious";
            str2 = str14;
        }
        if (arrayList.contains(str2)) {
            str3 = "#00000000";
            str4 = CssStyle.DEFAULT_TEXT_COLOR;
            str5 = str13;
            str6 = "0";
            aVar2 = aVar3;
            str7 = str;
        } else {
            JSONObject jSONObject31 = new JSONObject();
            JSONObject jSONObjectA7 = com.aliexpress.android.aeaicart.ui.a.a("title", str2);
            Boolean bool3 = Boolean.TRUE;
            str7 = str;
            jSONObjectA7.put(str7, bool3);
            str4 = CssStyle.DEFAULT_TEXT_COLOR;
            str6 = "0";
            aVar2 = aVar3;
            jSONObjectA7.put("style", aVar2.a("12", bool3, str4, str6));
            str5 = str13;
            JSONObject jSONObjectA8 = androidx.core.os.l.a(jSONObject31, "title", jSONObjectA7, "content", str5);
            str3 = "#00000000";
            jSONObjectA8.put("style", aVar2.a("12", bool3, str3, str6));
            jSONObject31.put("content", jSONObjectA8);
            jSONArray2.add(jSONObject31);
        }
        if (!arrayList.contains(str12)) {
            JSONObject jSONObject32 = new JSONObject();
            JSONObject jSONObjectA9 = com.aliexpress.android.aeaicart.ui.a.a("title", str12);
            Boolean bool4 = Boolean.TRUE;
            jSONObjectA9.put(str7, bool4);
            jSONObjectA9.put("style", aVar2.a("12", bool4, str4, str6));
            jSONObject32.put("title", jSONObjectA9);
            jSONArray2.add(jSONObject32);
        }
        if (!arrayList.contains(str11)) {
            JSONObject jSONObject33 = new JSONObject();
            JSONObject jSONObjectA10 = com.aliexpress.android.aeaicart.ui.a.a("title", str11);
            Boolean bool5 = Boolean.TRUE;
            jSONObjectA10.put(str7, bool5);
            jSONObjectA10.put("style", aVar2.a("12", bool5, str4, str6));
            jSONObject33.put("title", jSONObjectA10);
            jSONArray2.add(jSONObject33);
        }
        if (!arrayList.contains(str10)) {
            JSONObject jSONObject34 = new JSONObject();
            JSONObject jSONObjectA11 = com.aliexpress.android.aeaicart.ui.a.a("title", str10);
            Boolean bool6 = Boolean.TRUE;
            jSONObjectA11.put(str7, bool6);
            jSONObjectA11.put("style", aVar2.a("12", bool6, str4, str6));
            JSONObject jSONObjectA12 = androidx.core.os.l.a(jSONObject34, "title", jSONObjectA11, "content", str5);
            jSONObjectA12.put("style", aVar2.a("12", bool6, str3, str6));
            jSONObject34.put("content", jSONObjectA12);
            jSONArray2.add(jSONObject34);
        }
        iVar2 = this;
        List<jt.b> listC2 = aVar.c();
        kotlin.jvm.internal.i.d(listC2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB2 = p.b(listC2);
        poDMComponent.setFloorIndex(iVar2.a);
        listB2.add(new jt.b(poDMComponent, null, null, null, 14, null));
    }
}
