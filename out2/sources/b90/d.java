package b90;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements z80.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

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

    public d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        i.f(str, "summaryTitle");
        i.f(str2, "originTotalPrice");
        i.f(str3, "discountFee");
        i.f(str4, "subtotalFee");
        i.f(str5, "savedText");
        i.f(str6, "couponTitle");
        i.f(str7, "shippingFee");
        i.f(str8, "chargesText");
        i.f(str9, "placeholderAmount");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
    }

    @Override // z80.a
    public final void a(@NotNull JSONObject jSONObject, @NotNull d80.i iVar, @NotNull jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747672741")) {
            iSurgeon.surgeon$dispatch("-1747672741", new Object[]{this, jSONObject, iVar, aVar});
            return;
        }
        new a90.f(100).a(jSONObject, iVar, aVar);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("summaryLines", jSONArray);
        l lVar = l.a;
        jSONObject2.put("id", "TOTAL_SUMMARY");
        jSONObject2.put("tag", "aeg_summary_checkout_std");
        jSONObject2.put("type", "aeg_summary_checkout_std");
        jSONObject2.put("compName", "aeg_summary_checkout_std");
        jSONObject2.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject3);
        PoDMComponent poDMComponent = new PoDMComponent(jSONObject2, IGlobalHouyiService.Constant.TYPE_AHE, null, null, false, 16, null);
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("title", this.a);
        Boolean bool = Boolean.TRUE;
        jSONObject5.put("titlePrevious", bool);
        a90.i.a aVar2 = a90.i.m;
        jSONObject5.put("style", aVar2.a(null, bool, null, null));
        jSONObject4.put("title", jSONObject5);
        jSONObject4.put("type", "TITLE");
        jSONArray.add(jSONObject4);
        JSONObject jSONObject6 = new JSONObject();
        JSONObject jSONObject7 = new JSONObject();
        jSONObject7.put("title", this.b);
        jSONObject7.put("titlePrevious", bool);
        Boolean bool2 = Boolean.FALSE;
        jSONObject7.put("style", aVar2.a("12", bool2, "#666666", "0"));
        jSONObject6.put("title", jSONObject7);
        jSONObject6.put("hideBottomLine", "true");
        JSONObject jSONObject8 = new JSONObject();
        String str = this.i;
        jSONObject8.put("content", str);
        jSONObject8.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject6.put("content", jSONObject8);
        jSONArray.add(jSONObject6);
        JSONObject jSONObject9 = new JSONObject();
        JSONObject jSONObject10 = new JSONObject();
        jSONObject10.put("title", this.c);
        jSONObject10.put("titlePrevious", bool);
        jSONObject10.put("style", aVar2.a("12", bool2, "#666666", "0"));
        JSONObject jSONObjectA = androidx.core.os.l.a(jSONObject9, "title", jSONObject10, "content", str);
        jSONObjectA.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject9.put("content", jSONObjectA);
        jSONObject9.put("hideBottomLine", "true");
        jSONArray.add(jSONObject9);
        JSONObject jSONObject11 = new JSONObject();
        JSONObject jSONObject12 = new JSONObject();
        jSONObject12.put("title", this.d);
        jSONObject12.put("titlePrevious", bool);
        jSONObject12.put("style", aVar2.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
        JSONObject jSONObjectA2 = androidx.core.os.l.a(jSONObject11, "title", jSONObject12, "content", str);
        jSONObjectA2.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject11.put("content", jSONObjectA2);
        jSONArray.add(jSONObject11);
        JSONObject jSONObject13 = new JSONObject();
        JSONObject jSONObject14 = new JSONObject();
        jSONObject14.put("title", this.e);
        jSONObject14.put("titlePrevious", bool);
        jSONObject14.put("style", aVar2.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
        JSONObject jSONObjectA3 = androidx.core.os.l.a(jSONObject13, "title", jSONObject14, "content", str);
        jSONObjectA3.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject13.put("content", jSONObjectA3);
        jSONArray.add(jSONObject13);
        JSONObject jSONObject15 = new JSONObject();
        JSONObject jSONObject16 = new JSONObject();
        jSONObject16.put("title", this.f);
        jSONObject16.put("titlePrevious", bool);
        jSONObject16.put("style", aVar2.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
        JSONObject jSONObjectA4 = androidx.core.os.l.a(jSONObject15, "title", jSONObject16, "content", str);
        jSONObjectA4.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject15.put("content", jSONObjectA4);
        jSONArray.add(jSONObject15);
        JSONObject jSONObject17 = new JSONObject();
        JSONObject jSONObject18 = new JSONObject();
        jSONObject18.put("title", this.g);
        jSONObject18.put("titlePrevious", bool);
        jSONObject18.put("style", aVar2.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
        JSONObject jSONObjectA5 = androidx.core.os.l.a(jSONObject17, "title", jSONObject18, "content", str);
        jSONObjectA5.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject17.put("content", jSONObjectA5);
        jSONArray.add(jSONObject17);
        JSONObject jSONObject19 = new JSONObject();
        JSONObject jSONObject20 = new JSONObject();
        jSONObject20.put("title", this.h);
        jSONObject20.put("titlePrevious", bool);
        jSONObject20.put("style", aVar2.a("12", bool, CssStyle.DEFAULT_TEXT_COLOR, "0"));
        JSONObject jSONObjectA6 = androidx.core.os.l.a(jSONObject19, "title", jSONObject20, "content", str);
        jSONObjectA6.put("style", aVar2.a("12", bool, "#00000000", "0"));
        jSONObject19.put("content", jSONObjectA6);
        jSONArray.add(jSONObject19);
        List<jt.b> listC = aVar.c();
        i.d(listC, "null cannot be cast to non-null type kotlin.collections.MutableList<com.aliexpress.anc.core.container.protocol.galaxy.GalaxyFloorViewModel>");
        List listB = p.b(listC);
        poDMComponent.setFloorIndex(100);
        listB.add(new jt.b(poDMComponent, null, null, null, 14, null));
    }
}
