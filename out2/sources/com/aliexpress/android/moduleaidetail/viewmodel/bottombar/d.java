package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<z50.d> g;

    @NotNull
    public final e0 h;

    @Nullable
    public JSONObject i;

    @NotNull
    public final e0<z50.d> j;

    @NotNull
    public final e0 k;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final z50.a a;

        @NotNull
        public final z50.a b;

        @NotNull
        public final z50.a c;

        @NotNull
        public final z50.a d;

        @NotNull
        public final z50.a e;

        @NotNull
        public final z50.a f;

        @NotNull
        public final z50.a g;

        @NotNull
        public final z50.a h;

        @NotNull
        public final z50.a i;

        public a() {
            this(0);
        }

        public static a a(a aVar, z50.a aVar2, z50.a aVar3, z50.a aVar4, z50.a aVar5, z50.a aVar6, z50.a aVar7, z50.a aVar8, z50.a aVar9, z50.a aVar10, int i) {
            z50.a aVar11 = (i & 1) != 0 ? aVar.a : aVar2;
            z50.a aVar12 = (i & 2) != 0 ? aVar.b : aVar3;
            z50.a aVar13 = (i & 4) != 0 ? aVar.c : aVar4;
            z50.a aVar14 = (i & 8) != 0 ? aVar.d : aVar5;
            z50.a aVar15 = (i & 16) != 0 ? aVar.e : aVar6;
            z50.a aVar16 = (i & 32) != 0 ? aVar.f : aVar7;
            z50.a aVar17 = (i & 64) != 0 ? aVar.g : aVar8;
            z50.a aVar18 = (i & 128) != 0 ? aVar.h : aVar9;
            z50.a aVar19 = (i & 256) != 0 ? aVar.i : aVar10;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1636919338")) {
                return (a) iSurgeon.surgeon$dispatch("-1636919338", new Object[]{aVar, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19});
            }
            i.f(aVar11, "addCart");
            i.f(aVar12, "buyNow");
            i.f(aVar13, "groupBuyNormal");
            i.f(aVar14, "groupBuy");
            i.f(aVar15, "share");
            i.f(aVar16, "ladderAddCart");
            i.f(aVar17, "remindMe");
            i.f(aVar18, "findSimilar");
            i.f(aVar19, "jumpUrl");
            return new a(aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19);
        }

        @NotNull
        public final z50.a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1853499219") ? (z50.a) iSurgeon.surgeon$dispatch("-1853499219", new Object[]{this}) : this.a;
        }

        @NotNull
        public final z50.a c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2012937252") ? (z50.a) iSurgeon.surgeon$dispatch("2012937252", new Object[]{this}) : this.b;
        }

        @NotNull
        public final z50.a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1278011196") ? (z50.a) iSurgeon.surgeon$dispatch("1278011196", new Object[]{this}) : this.h;
        }

        @NotNull
        public final z50.a e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1871904685") ? (z50.a) iSurgeon.surgeon$dispatch("1871904685", new Object[]{this}) : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1967074083")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1967074083", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && i.a(this.e, aVar.e) && i.a(this.f, aVar.f) && i.a(this.g, aVar.g) && i.a(this.h, aVar.h) && i.a(this.i, aVar.i);
        }

        @NotNull
        public final z50.a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1438481670") ? (z50.a) iSurgeon.surgeon$dispatch("1438481670", new Object[]{this}) : this.c;
        }

        @NotNull
        public final z50.a g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "584525229") ? (z50.a) iSurgeon.surgeon$dispatch("584525229", new Object[]{this}) : this.i;
        }

        @NotNull
        public final z50.a h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1814998481") ? (z50.a) iSurgeon.surgeon$dispatch("-1814998481", new Object[]{this}) : this.f;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1589912212") ? ((Integer) iSurgeon.surgeon$dispatch("1589912212", new Object[]{this})).intValue() : this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        @NotNull
        public final z50.a i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-698458761") ? (z50.a) iSurgeon.surgeon$dispatch("-698458761", new Object[]{this}) : this.g;
        }

        @NotNull
        public final z50.a j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-884209617") ? (z50.a) iSurgeon.surgeon$dispatch("-884209617", new Object[]{this}) : this.e;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "261921776")) {
                return (String) iSurgeon.surgeon$dispatch("261921776", new Object[]{this});
            }
            return "RightSlots(addCart=" + this.a + ", buyNow=" + this.b + ", groupBuyNormal=" + this.c + ", groupBuy=" + this.d + ", share=" + this.e + ", ladderAddCart=" + this.f + ", remindMe=" + this.g + ", findSimilar=" + this.h + ", jumpUrl=" + this.i + ')';
        }

        public a(@NotNull z50.a aVar, @NotNull z50.a aVar2, @NotNull z50.a aVar3, @NotNull z50.a aVar4, @NotNull z50.a aVar5, @NotNull z50.a aVar6, @NotNull z50.a aVar7, @NotNull z50.a aVar8, @NotNull z50.a aVar9) {
            i.f(aVar, "addCart");
            i.f(aVar2, "buyNow");
            i.f(aVar3, "groupBuyNormal");
            i.f(aVar4, "groupBuy");
            i.f(aVar5, "share");
            i.f(aVar6, "ladderAddCart");
            i.f(aVar7, "remindMe");
            i.f(aVar8, "findSimilar");
            i.f(aVar9, "jumpUrl");
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.e = aVar5;
            this.f = aVar6;
            this.g = aVar7;
            this.h = aVar8;
            this.i = aVar9;
        }

        public /* synthetic */ a(int i) {
            this(z50.e.a(), z50.e.a(), z50.e.a(), z50.e.a(), z50.e.a(), z50.e.a(), z50.e.a(), z50.e.a(), z50.e.a());
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ButtonType.values().length];
            iArr[ButtonType.AddToCart.ordinal()] = 1;
            iArr[ButtonType.BuyNow.ordinal()] = 2;
            iArr[ButtonType.GroupBuyNow.ordinal()] = 3;
            iArr[ButtonType.GroupBuyShare.ordinal()] = 4;
            iArr[ButtonType.AddToCartMulti.ordinal()] = 5;
            iArr[ButtonType.RemindMe.ordinal()] = 6;
            iArr[ButtonType.FindSimilar.ordinal()] = 7;
            iArr[ButtonType.SkipPage.ordinal()] = 8;
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull GalaxyComponent galaxyComponent, @NotNull RenderDataType renderDataType) {
        super(aIProductDetailViewModel, galaxyComponent, renderDataType);
        i.f(aIProductDetailViewModel, "detailVM");
        i.f(renderDataType, "renderDataType");
        e0<z50.d> e0Var = new e0<>(new z50.d((z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.g) null, (z50.c) null, false, (String) null, 131071));
        this.g = e0Var;
        this.h = e0Var;
        e0<z50.d> e0Var2 = new e0<>((Object) null);
        this.j = e0Var2;
        this.k = e0Var2;
        f1(galaxyComponent.getFields());
        aIProductDetailViewModel.p3().g(new com.aliexpress.android.aesearch.category.module.content.b(this, 3));
    }

    public static void T0(d dVar, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617207548")) {
            iSurgeon.surgeon$dispatch("617207548", new Object[]{dVar, bool});
            return;
        }
        i.f(dVar, "this$0");
        if (i.a(bool, Boolean.TRUE)) {
            dVar.b1();
        } else {
            i.a(bool, Boolean.FALSE);
        }
    }

    public static final a U0(d dVar, a aVar, z50.a aVar2, JSONObject jSONObject) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932540419")) {
            return (a) iSurgeon.surgeon$dispatch("932540419", new Object[]{dVar, aVar, aVar2, jSONObject});
        }
        switch (b.a[aVar2.i().ordinal()]) {
            case 1:
                return a.a(aVar, aVar2, null, null, null, null, null, null, null, null, 510);
            case 2:
                return z.a.c0(jSONObject) ? a.a(aVar, null, null, aVar2, null, null, null, null, null, null, 507) : a.a(aVar, null, aVar2, null, null, null, null, null, null, null, 509);
            case 3:
                return a.a(aVar, null, null, null, aVar2, null, null, null, null, null, SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED);
            case 4:
                return a.a(aVar, null, null, null, null, aVar2, null, null, null, null, 495);
            case 5:
                return a.a(aVar, null, null, null, null, null, aVar2, null, null, null, 479);
            case 6:
                return a.a(aVar, null, null, null, null, null, null, aVar2, null, null, 447);
            case 7:
                return a.a(aVar, null, null, null, null, null, null, null, aVar2, null, 383);
            case 8:
                return a.a(aVar, null, null, null, null, null, null, null, null, aVar2, CommonSearchBar.STROKE_ALPHA_OPAQUE);
            default:
                return aVar;
        }
    }

    public static final z50.a V0(d dVar, JSONObject jSONObject) {
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885986936")) {
            return (z50.a) iSurgeon.surgeon$dispatch("-1885986936", new Object[]{dVar, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("extraMap");
        String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        boolean zG1 = dVar.g1(jSONObject, "show");
        boolean zG2 = dVar.g1(jSONObject, "enable");
        String string2 = jSONObject.getString("backgroundColor");
        String string3 = jSONObject.getString("bgStartColor");
        String string4 = jSONObject.getString("bgEndColor");
        String string5 = jSONObject.getString("strokeColor");
        String string6 = jSONObject.getString("textColor");
        String string7 = jSONObject.getString("subtitleTextColor");
        String string8 = jSONObject.getString("subtitleText");
        ButtonType.Companion companion = ButtonType.INSTANCE;
        String string9 = jSONObject.getString("type");
        if (string9 == null) {
            string9 = jSONObject.getString("buttonType");
        }
        ButtonType buttonTypeA = companion.a(string9);
        String string10 = jSONObject.getString("actionTarget");
        String string11 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        if (string11 == null) {
            string11 = jSONObject.getString("iconAddress");
        }
        return new z50.a(string, zG1, zG2, string2, string3, string4, string5, string6, string7, string8, buttonTypeA, string10, string11, jSONObject2 != null ? jSONObject2.getString("iconSelectedAddress") : null, i.a(jSONObject2 != null ? jSONObject2.getString("wishState") : null, "true"), jSONObject2, 64);
    }

    public static final z50.a W0(d dVar, JSONObject jSONObject) {
        String string;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "20691162")) {
            return (z50.a) iSurgeon.surgeon$dispatch("20691162", new Object[]{dVar, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("extraMap");
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("remindMeInfo") : null;
        if (jSONObject3 == null) {
            return z50.e.a();
        }
        boolean zA = i.a(jSONObject3.getString("remindMe"), "true");
        boolean zA2 = i.a(jSONObject3.getString("disable"), "true");
        if (zA2) {
            string = jSONObject3.getString("disableTxt");
        } else {
            string = !zA ? jSONObject3.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        }
        boolean z = (zA || zA2) ? false : true;
        String string2 = jSONObject3.getString("backgroundColor");
        boolean z2 = !z;
        String string3 = jSONObject.getString("bgStartColor");
        String string4 = jSONObject.getString("bgEndColor");
        String string5 = jSONObject.getString("strokeColor");
        String string6 = jSONObject.getString("textColor");
        String string7 = jSONObject.getString("subtitleTextColor");
        String string8 = jSONObject.getString("subtitleText");
        ButtonType buttonType = ButtonType.RemindMe;
        String string9 = jSONObject.getString("actionTarget");
        String string10 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        if (string10 == null) {
            string10 = jSONObject.getString("iconAddress");
        }
        return new z50.a(string, true, z, string2, null, 0, z2, string3, string4, string5, string6, string7, string8, buttonType, string9, string10, jSONObject2.getString("iconSelectedAddress"), i.a(jSONObject2.getString("wishState"), "true"), jSONObject2);
    }

    public final z50.a X0(z50.a aVar) {
        JSONObject jSONObjectL;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717130802")) {
            return (z50.a) iSurgeon.surgeon$dispatch("-1717130802", new Object[]{this, aVar});
        }
        if (aVar == z50.e.a() || (jSONObjectL = aVar.l("inverseColorMap")) == null) {
            return null;
        }
        String string = jSONObjectL.getString("textColor");
        String string2 = jSONObjectL.getString("backgroundColor");
        String string3 = jSONObjectL.getString("bgStartColor");
        if (string3 == null) {
            string3 = aVar.h();
        }
        String str = string3;
        String string4 = jSONObjectL.getString("bgEndColor");
        if (string4 == null) {
            string4 = aVar.g();
        }
        return z50.a.a(aVar, null, string2, str, string4, string, false, null, 522871);
    }

    public final void Y0(boolean z) {
        z50.a aVarM;
        Map<String, Object> mapM;
        JSONObject jSONObjectL;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100659615")) {
            iSurgeon.surgeon$dispatch("-1100659615", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        e0<z50.d> e0Var = this.g;
        z50.d dVar = (z50.d) e0Var.d();
        if (dVar == null || (mapM = (aVarM = dVar.m()).m()) == null || (jSONObjectL = aVarM.l("remindMeInfo")) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putAll(jSONObjectL);
        jSONObject.put("remindMe", Boolean.valueOf(z));
        LinkedHashMap linkedHashMapS = i0.s(mapM);
        linkedHashMapS.put("remindMeInfo", jSONObject);
        e0Var.m(z50.d.a(dVar, null, null, null, null, z50.a.a(aVarM, null, null, null, null, null, false, linkedHashMapS, 262143), null, null, null, 131039));
    }

    public final void Z0(boolean z) {
        z50.a aVarH;
        boolean z2;
        boolean z3;
        z50.a aVarO;
        z50.a aVarR;
        boolean z4 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623372425")) {
            iSurgeon.surgeon$dispatch("-623372425", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        e0<z50.d> e0Var = this.g;
        z50.d dVar = (z50.d) e0Var.d();
        if (dVar == null) {
            return;
        }
        ButtonType buttonTypeI = dVar.h().i();
        ButtonType buttonType = ButtonType.WishList;
        if (buttonTypeI == buttonType) {
            aVarH = z50.a.a(dVar.h(), null, null, null, null, null, z, null, 393215);
            z2 = true;
        } else {
            aVarH = dVar.h();
            z2 = false;
        }
        if (dVar.o().i() == buttonType) {
            aVarO = z50.a.a(dVar.o(), null, null, null, null, null, z, null, 393215);
            z3 = true;
        } else {
            z3 = z2;
            aVarO = dVar.o();
        }
        if (dVar.r().i() == buttonType) {
            aVarR = z50.a.a(dVar.r(), null, null, null, null, null, z, null, 393215);
        } else {
            aVarR = dVar.r();
            z4 = z3;
        }
        z50.a aVar = aVarR;
        if (z4) {
            e0Var.m(z50.d.a(dVar, aVarH, aVarO, aVar, null, null, null, null, null, 131064));
        }
    }

    public final void a1(JSONArray jSONArray, l<? super JSONObject, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995411464")) {
            iSurgeon.surgeon$dispatch("-995411464", new Object[]{this, jSONArray, lVar});
            return;
        }
        if (jSONArray == null) {
            return;
        }
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                lVar.invoke(obj);
            }
        }
    }

    public final void b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514317205")) {
            iSurgeon.surgeon$dispatch("1514317205", new Object[]{this});
            return;
        }
        z50.d dVar = (z50.d) this.g.d();
        if (dVar == null) {
            return;
        }
        z50.a aVarX0 = X0(dVar.b());
        z50.a aVarX1 = X0(dVar.f());
        z50.a aVarX2 = X0(dVar.j());
        e0<z50.d> e0Var = this.j;
        if (aVarX0 == null && aVarX1 == null && aVarX2 == null) {
            e0Var.m((Object) null);
            return;
        }
        if (aVarX0 == null) {
            aVarX0 = z50.e.a();
        }
        z50.a aVar = aVarX0;
        if (aVarX1 == null) {
            aVarX1 = z50.e.a();
        }
        z50.a aVar2 = aVarX1;
        if (aVarX2 == null) {
            aVarX2 = z50.e.a();
        }
        e0Var.m(new z50.d((z50.a) null, (z50.a) null, (z50.a) null, aVar, aVar2, (z50.a) null, aVarX2, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.g) null, (z50.c) null, false, (String) null, 130983));
    }

    @NotNull
    public final LiveData<z50.d> c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1822256724") ? (LiveData) iSurgeon.surgeon$dispatch("-1822256724", new Object[]{this}) : this.h;
    }

    @NotNull
    public final LiveData<z50.d> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1405554640") ? (LiveData) iSurgeon.surgeon$dispatch("-1405554640", new Object[]{this}) : this.k;
    }

    @Nullable
    public final JSONObject e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1570761683") ? (JSONObject) iSurgeon.surgeon$dispatch("1570761683", new Object[]{this}) : this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.util.List] */
    public final void f1(@Nullable JSONObject jSONObject) {
        z50.b bVar;
        a aVar;
        ?? arrayList;
        char c;
        z50.g gVar;
        boolean z;
        boolean zBooleanValue;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "539636459")) {
            iSurgeon.surgeon$dispatch("539636459", new Object[]{this, jSONObject});
            return;
        }
        e0<z50.d> e0Var = this.g;
        if (jSONObject == null) {
            e0Var.m(new z50.d((z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.a) null, (z50.g) null, (z50.c) null, false, (String) null, 131071));
            this.i = null;
            return;
        }
        this.i = jSONObject.getJSONObject("floatingStrip");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1229857912")) {
            bVar = (z50.b) iSurgeon2.surgeon$dispatch("-1229857912", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("right");
            JSONObject jSONObject3 = jSONObject.getJSONObject("left");
            bVar = new z50.b(jSONObject2 != null ? jSONObject2.getJSONArray("buttons") : null, jSONObject3 != null ? jSONObject3.getJSONArray("buttons") : null, jSONObject.getJSONObject("footRibbonInfo"), jSONObject.getJSONObject("bottomBarExtraInfo"), jSONObject.get("showCoinPromotionMark"), jSONObject2 != null ? jSONObject2.getString("buttonArrangement") : null);
        }
        JSONArray jSONArrayE = bVar.e();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1012864611")) {
            aVar = (a) iSurgeon3.surgeon$dispatch("1012864611", new Object[]{this, jSONArrayE});
        } else {
            final JSONObject jSONObject4 = (JSONObject) N0().r2().d();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new a(i);
            a1(jSONArrayE, new l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BottomBarFloorViewModel$dispatchRightButtons$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((JSONObject) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject5) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1743511583")) {
                        iSurgeon4.surgeon$dispatch("1743511583", new Object[]{this, jSONObject5});
                        return;
                    }
                    i.f(jSONObject5, "btn");
                    String string = jSONObject5.getString("type");
                    if (string == null) {
                        string = jSONObject5.getString("buttonType");
                    }
                    z50.a aVarW0 = i.a(string, "remindMe") ? d.W0(this.this$0, jSONObject5) : d.V0(this.this$0, jSONObject5);
                    Ref.ObjectRef<d.a> objectRef2 = objectRef;
                    objectRef2.element = d.U0(this.this$0, (d.a) objectRef2.element, aVarW0, jSONObject4);
                }
            });
            aVar = (a) objectRef.element;
        }
        JSONArray jSONArrayD = bVar.d();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "66421364")) {
            arrayList = (List) iSurgeon4.surgeon$dispatch("66421364", new Object[]{this, jSONArrayD});
        } else {
            final ArrayList arrayList2 = new ArrayList();
            a1(jSONArrayD, new l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BottomBarFloorViewModel$collectLeftSlots$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((JSONObject) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject5) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-594681884")) {
                        iSurgeon5.surgeon$dispatch("-594681884", new Object[]{this, jSONObject5});
                        return;
                    }
                    i.f(jSONObject5, "btn");
                    if (arrayList2.size() < 3) {
                        arrayList2.add(d.V0(this, jSONObject5));
                    }
                }
            });
            arrayList = new ArrayList(3);
            int i2 = 0;
            while (i2 < 3) {
                arrayList.add((z50.a) ((i2 < 0 || i2 > r.f(arrayList2)) ? z50.e.a() : arrayList2.get(i2)));
                i2++;
            }
        }
        z50.a aVar2 = (z50.a) arrayList.get(0);
        z50.a aVar3 = (z50.a) arrayList.get(1);
        z50.a aVar4 = (z50.a) arrayList.get(2);
        z50.a aVarB = aVar.b();
        z50.a aVarC = aVar.c();
        z50.a aVarF = aVar.f();
        z50.a aVarE = aVar.e();
        z50.a aVarJ = aVar.j();
        z50.a aVarH = aVar.h();
        z50.a aVarI = aVar.i();
        z50.a aVarD = aVar.d();
        z50.a aVarG = aVar.g();
        JSONObject jSONObjectC = bVar.c();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "519700226")) {
            gVar = (z50.g) iSurgeon5.surgeon$dispatch("519700226", new Object[]{this, jSONObjectC});
            c = 0;
        } else if (jSONObjectC != null) {
            c = 0;
            gVar = new z50.g(jSONObjectC.getString(AEDetailRichTextBannerItem.TYPE_TEXT), jSONObjectC.getString(DialogData.ActionBtn.ACTION_URL), jSONObjectC.getString("textColor"), jSONObjectC.getString("bgColor"));
        } else {
            c = 0;
            gVar = null;
        }
        JSONObject jSONObjectA = bVar.a();
        z50.c cVar = jSONObjectA != null ? new z50.c(6, jSONObjectA) : null;
        Object objF = bVar.f();
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon6, "292953845")) {
            if (objF instanceof Boolean) {
                zBooleanValue = ((Boolean) objF).booleanValue();
            } else {
                z = !(objF instanceof Number) ? !((objF instanceof String) && (t.m((String) objF, "true", true) || i.a(objF, "1"))) : ((Number) objF).intValue() != 1;
            }
            e0Var.m(new z50.d(aVar2, aVar3, aVar4, aVarB, aVarC, aVarI, aVarF, aVarE, aVarJ, aVarG, aVarD, aVarH, gVar, cVar, z, bVar.b(), 4096));
            b1();
        }
        Object[] objArr = new Object[2];
        objArr[c] = this;
        objArr[1] = objF;
        zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("292953845", objArr)).booleanValue();
        z = zBooleanValue;
        e0Var.m(new z50.d(aVar2, aVar3, aVar4, aVarB, aVarC, aVarI, aVarF, aVarE, aVarJ, aVarG, aVarD, aVarH, gVar, cVar, z, bVar.b(), 4096));
        b1();
    }

    public final boolean g1(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289534043")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1289534043", new Object[]{this, jSONObject, str, Boolean.TRUE})).booleanValue();
        }
        Object obj = jSONObject.get(str);
        if (obj != null) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (!(obj instanceof Number) ? !(!(obj instanceof String) || ((String) obj).equalsIgnoreCase("true") || obj.equals("1")) : ((Number) obj).intValue() == 0) {
                return false;
            }
        }
        return true;
    }

    public final void h1(@Nullable String str) {
        z50.a aVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626926194")) {
            iSurgeon.surgeon$dispatch("1626926194", new Object[]{this, str, null});
            return;
        }
        e0<z50.d> e0Var = this.g;
        z50.d dVar = (z50.d) e0Var.d();
        if (dVar == null) {
            return;
        }
        z50.a aVarB = dVar.b();
        if (aVarB.k()) {
            Map<String, Object> mapM = aVarB.m();
            LinkedHashMap linkedHashMapS = mapM != null ? i0.s(mapM) : new LinkedHashMap();
            if (str != null) {
                linkedHashMapS.put("jointSellPrice", str);
            }
            aVarA = z50.a.a(aVarB, null, null, null, null, null, false, linkedHashMapS, 262143);
        } else {
            aVarA = z50.a.a(aVarB, str, null, null, null, null, false, null, 524286);
        }
        e0Var.m(z50.d.a(dVar, null, null, null, aVarA, null, null, null, null, 131063));
    }

    public final void i1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2143905999")) {
            iSurgeon.surgeon$dispatch("-2143905999", new Object[]{this, str, str2});
            return;
        }
        e0<z50.d> e0Var = this.g;
        z50.d dVar = (z50.d) e0Var.d();
        if (dVar == null) {
            return;
        }
        z50.a aVarL = dVar.l();
        Map<String, Object> mapM = aVarL.m();
        LinkedHashMap linkedHashMapS = mapM != null ? i0.s(mapM) : new LinkedHashMap();
        JSONObject jSONObjectL = aVarL.l("jointLadderPrice");
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectL != null) {
            jSONObject.putAll(jSONObjectL);
        }
        if (str != null) {
            jSONObject.put("bulkPrice", str);
        }
        linkedHashMapS.put("jointLadderPrice", jSONObject);
        if (str2 != null) {
            linkedHashMapS.put("jointUnitTextLabel", str2);
        }
        e0Var.m(z50.d.a(dVar, null, null, null, null, null, null, null, z50.a.a(aVarL, null, null, null, null, null, false, linkedHashMapS, 262143), 129023));
    }

    public final void j1(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155402130")) {
            iSurgeon.surgeon$dispatch("-1155402130", new Object[]{this, str, str2});
            return;
        }
        e0<z50.d> e0Var = this.g;
        z50.d dVar = (z50.d) e0Var.d();
        if (dVar == null) {
            return;
        }
        e0Var.m(z50.d.a(dVar, null, null, null, null, null, m1(dVar.j(), str), m1(dVar.i(), str2), null, 130879));
    }

    public final z50.a m1(z50.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1410507216")) {
            return (z50.a) iSurgeon.surgeon$dispatch("1410507216", new Object[]{this, aVar, str});
        }
        if (aVar == z50.e.a() || str == null || str.length() == 0) {
            return aVar;
        }
        Map<String, Object> mapM = aVar.m();
        if (mapM == null) {
            mapM = i0.e();
        }
        return z50.a.a(aVar, null, null, null, null, null, false, i0.n(mapM, new Pair("displayPrice", str)), 262143);
    }
}
