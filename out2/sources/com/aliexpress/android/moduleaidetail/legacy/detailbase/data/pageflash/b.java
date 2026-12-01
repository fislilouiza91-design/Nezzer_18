package com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.DefaultFloorTemplate;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenFloorHelper;
import com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.model.FirstScreenSavingFlashData;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("KR", "KR"), new Pair("JP", "KR"), new Pair("SA", "SA")});
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final boolean g;

    @Nullable
    public static final String h;

    @Nullable
    public static final String i;

    @NotNull
    public static final String j;

    @NotNull
    public static final List<String> k;

    @NotNull
    public static final List<String> l;

    @NotNull
    public static final List<String> m;

    @NotNull
    public static final List<String> n;

    @NotNull
    public static final List<String> o;
    public static boolean p;
    public static boolean q;

    @Nullable
    public static JSONObject r;

    @Nullable
    public static JSONObject s;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String a(String str, String str2, String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-310648882")) {
                return (String) iSurgeon.surgeon$dispatch("-310648882", new Object[]{this, str, str2, str3, Boolean.TRUE});
            }
            return "Galaxy_" + str + '_' + str2 + '_' + str3;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1985157139")) {
                return (String) iSurgeon.surgeon$dispatch("1985157139", new Object[]{this});
            }
            return "token_" + l();
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "551282167") ? ((Boolean) iSurgeon.surgeon$dispatch("551282167", new Object[]{this})).booleanValue() : b.e;
        }

        @Nullable
        public final List d(@NotNull ArrayList arrayList) {
            String strN;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "705071577")) {
                return (List) iSurgeon.surgeon$dispatch("705071577", new Object[]{this, arrayList});
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            z zVar = z.a;
            List<String> listR0 = zVar.r0();
            List<String> listS0 = zVar.s0();
            ArrayList arrayList2 = new ArrayList(s.m(arrayList));
            Iterator it = arrayList.iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                List listM = w.M((String) it.next(), new String[]{"_"}, 0, 6);
                if (listM.size() >= 3 && new Regex("\\d{4}").matches((CharSequence) androidx.appcompat.view.menu.a.a(2, listM)) && new Regex("\\d{6}").matches((CharSequence) androidx.appcompat.view.menu.a.a(1, listM))) {
                    strN = y.N(y.f0(listM, listM.size() - 2), "_", (String) null, (String) null, (l) null, 62);
                    if (!z && listR0.contains(strN)) {
                        z = true;
                    }
                    if (!z2 && listS0.contains(strN)) {
                        z2 = true;
                    }
                } else {
                    strN = InitSecurityBridge.BLANK_STRING;
                }
                arrayList2.add(strN);
            }
            List listM2 = w.M(androidx.recyclerview.widget.b.a("ae_detail_switches", "localPageFlashFloors", "galaxy_main_header_pic,ahe$galaxy_kr_interest_merge,galaxy_main_sku_nonselectable,galaxy_main_sku_pic,galaxy_main_sku_tile,galaxy_sku_clothes_kr,galaxy_sku_kr_revision_new,galaxy_main_title,ahe$galaxy_star_sold,ahe$galaxy_kr_rating,ahe$galaxy_main_rank,ahe$galaxy_rank_kr,galaxy_main_price_banner,galaxy_price_banner_kr_v2,ahe$galaxy_price_extend,ahe$galaxy_kr_coupon_merge,ahe$galaxy_coupon_block,ahe$galaxy_non_coupon_interest,ahe$galaxy_main_mind,galaxy_main_expression", ManifestProperty.FetchType.CONFIG), new String[]{","}, 0, 6);
            if (listM2.isEmpty()) {
                return null;
            }
            int iA0 = z.a.A0();
            if (!z || !z2 || arrayList2.size() < iA0) {
                return null;
            }
            Set<String> setK = y.K(y.m0(arrayList2), y.m0(listM2));
            if (setK.size() < iA0) {
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            for (String str : setK) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (w.u(str2, str, false)) {
                        arrayList3.add(str2);
                    }
                }
            }
            return arrayList3;
        }

        @Nullable
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "394241850") ? (String) iSurgeon.surgeon$dispatch("394241850", new Object[]{this}) : b.i;
        }

        public final boolean f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1622340019") ? ((Boolean) iSurgeon.surgeon$dispatch("-1622340019", new Object[]{this})).booleanValue() : b.f;
        }

        @Nullable
        public final String g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "953150206") ? (String) iSurgeon.surgeon$dispatch("953150206", new Object[]{this}) : b.h;
        }

        public final boolean h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1332781577") ? ((Boolean) iSurgeon.surgeon$dispatch("-1332781577", new Object[]{this})).booleanValue() : b.d;
        }

        public final boolean i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1692239867") ? ((Boolean) iSurgeon.surgeon$dispatch("1692239867", new Object[]{this})).booleanValue() : b.g;
        }

        @NotNull
        public final String j(boolean z, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-235343047")) {
                return (String) iSurgeon.surgeon$dispatch("-235343047", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.TRUE});
            }
            return a(l(), z ? "SkuPic" : "SkuTxt", z2 ? "Cloth" : "Others");
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0077  */
        @NotNull
        public final String k(@Nullable FirstScreenSavingFlashData firstScreenSavingFlashData) {
            String str;
            Set<String> skuImageSet;
            int i = 3;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-93207360")) {
                return (String) iSurgeon.surgeon$dispatch("-93207360", new Object[]{this, firstScreenSavingFlashData, Boolean.TRUE});
            }
            String strL = l();
            String categoryId = firstScreenSavingFlashData.getCategoryId();
            List listM = categoryId != null ? w.M(categoryId, new String[]{","}, 0, 6) : null;
            if (listM != null) {
                int size = listM.size();
                str = "Others";
                int i2 = 0;
                while (i2 < size) {
                    String str2 = (String) listM.get(i2);
                    if (i2 == 0) {
                        a aVar = b.a;
                        aVar.getClass();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon2, "318056720") ? (List) iSurgeon2.surgeon$dispatch("318056720", new Object[]{aVar}) : b.k).contains(str2)) {
                            str = "Cloth";
                        }
                    } else if (i2 == 1) {
                        a aVar2 = b.a;
                        aVar2.getClass();
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon3, "-723689390") ? (List) iSurgeon3.surgeon$dispatch("-723689390", new Object[]{aVar2}) : b.l).contains(str2)) {
                            str = "Cloth";
                        }
                    } else if (i2 == 2) {
                        a aVar3 = b.a;
                        aVar3.getClass();
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon4, "1533221617") ? (List) iSurgeon4.surgeon$dispatch("1533221617", new Object[]{aVar3}) : b.m).contains(str2)) {
                            str = "Cloth";
                        }
                    } else if (i2 != i) {
                        a aVar4 = b.a;
                        aVar4.getClass();
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon5, "-233433513") ? (List) iSurgeon5.surgeon$dispatch("-233433513", new Object[]{aVar4}) : b.o).contains(str2)) {
                            str = "Cloth";
                        }
                    } else {
                        a aVar5 = b.a;
                        aVar5.getClass();
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if ((InstrumentAPI.support(iSurgeon6, "-504834672") ? (List) iSurgeon6.surgeon$dispatch("-504834672", new Object[]{aVar5}) : b.n).contains(str2)) {
                            str = "Cloth";
                        }
                    }
                    if (str.equals("Cloth")) {
                        break;
                    }
                    i2++;
                    i = 3;
                }
            } else {
                str = "Others";
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon7, "278816917") ? ((Boolean) iSurgeon7.surgeon$dispatch("278816917", new Object[]{this})).booleanValue() : b.c) && (i.a(strL, "KR") || (skuImageSet = firstScreenSavingFlashData.getSkuImageSet()) == null || !str.equals("Others") || skuImageSet.size() >= 2)) {
                z = true;
            }
            return a(strL, z ? "SkuPic" : "SkuTxt", str);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
        @NotNull
        public final String l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1659556534")) {
                return (String) iSurgeon.surgeon$dispatch("-1659556534", new Object[]{this});
            }
            String str = (String) b.b.get(e.q().g());
            return str == null ? "GLOBAL" : str;
        }

        @Nullable
        public final JSONObject m() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1491725566")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("1491725566", new Object[]{this});
            }
            JSONObject fSLocalData = FirstScreenFloorHelper.INSTANCE.getFSLocalData();
            if (fSLocalData != null) {
                return fSLocalData.getJSONObject(FirstScreenFloorHelper.PRICE_CACHE_KEY);
            }
            return null;
        }

        @NotNull
        public final String n(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-122876669")) {
                return (String) iSurgeon.surgeon$dispatch("-122876669", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                str = "no-channel";
            }
            return "ChannelPrice_" + e.q().g() + '_' + str;
        }

        @Nullable
        public final JSONObject o(@NotNull String str, boolean z) {
            JSONObject uiToken;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "397521400")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("397521400", new Object[]{this, str, Boolean.valueOf(z), Boolean.TRUE});
            }
            i.f(str, "pageScene");
            if (z && h()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "612306967")) {
                    uiToken = (JSONObject) iSurgeon2.surgeon$dispatch("612306967", new Object[]{this, str, Boolean.TRUE});
                } else {
                    uiToken = h() ? DefaultFloorTemplate.INSTANCE.getUiToken(str, true) : null;
                }
                if (uiToken != null) {
                    return uiToken;
                }
            }
            return str.equals("KR") ? b.s : b.r;
        }

        @NotNull
        public final String p() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-450117219") ? (String) iSurgeon.surgeon$dispatch("-450117219", new Object[]{this}) : b.j;
        }

        public final void q(@Nullable JSONObject jSONObject, @NotNull String str, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1747233164")) {
                iSurgeon.surgeon$dispatch("-1747233164", new Object[]{this, jSONObject, str, Boolean.valueOf(z)});
                return;
            }
            i.f(str, "pageScene");
            if (str.equals("KR")) {
                b.s = jSONObject;
            } else {
                b.r = jSONObject;
            }
            if (z || !c()) {
                return;
            }
            if (str.equals("KR") && !b.q) {
                b.q = true;
            } else if (b.p) {
                return;
            } else {
                b.p = true;
            }
            if (jSONObject != null) {
                com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.a aVar = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.a.a;
                AEApp aEApp = com.aidc.immortal.a.a;
                i.e(aEApp, "getContext()");
                aVar.d(aEApp, b(), jSONObject, p());
            }
        }
    }

    static {
        z zVar = z.a;
        c = zVar.K();
        d = zVar.q0();
        e = zVar.x();
        f = zVar.W();
        g = zVar.G0();
        h = zVar.j0();
        i = zVar.V();
        j = "detail_local_perf_cache_uitoken";
        k = zVar.x0();
        l = zVar.t0();
        m = zVar.u0();
        n = zVar.v0();
        o = zVar.w0();
    }
}
