package com.alibaba.aliexpress.android.search.core.pop.couponfloor;

import android.taobao.windvane.webview.c;
import android.util.Log;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCouponFloorFatigueManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CouponFloorFatigueManager.kt\ncom/alibaba/aliexpress/android/search/core/pop/couponfloor/CouponFloorFatigueManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,189:1\n24#2,4:190\n24#2,4:194\n24#2,4:198\n24#2,4:202\n24#2,4:206\n24#2,4:210\n24#2,4:214\n24#2,4:218\n24#2,4:222\n24#2,4:226\n24#2,4:230\n24#2,4:234\n*S KotlinDebug\n*F\n+ 1 CouponFloorFatigueManager.kt\ncom/alibaba/aliexpress/android/search/core/pop/couponfloor/CouponFloorFatigueManager\n*L\n50#1:190,4\n58#1:194,4\n64#1:198,4\n79#1:202,4\n93#1:206,4\n98#1:210,4\n111#1:214,4\n117#1:218,4\n132#1:222,4\n136#1:226,4\n143#1:230,4\n150#1:234,4\n*E\n"})
public final class CouponFloorFatigueManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final CouponFloorFatigueManager f7081a = new CouponFloorFatigueManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e f7082b = f.b(new kv1.a<SimpleDateFormat>() { // from class: com.alibaba.aliexpress.android.search.core.pop.couponfloor.CouponFloorFatigueManager$dayFormatter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SimpleDateFormat invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1786175147") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("1786175147", new Object[]{this}) : new SimpleDateFormat("yyyyMMdd", Locale.US);
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final C0064a f7083d = new C0064a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f7085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7086c;

        /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.pop.couponfloor.CouponFloorFatigueManager$a$a, reason: collision with other inner class name */
        public static final class C0064a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final a a(@Nullable String str) {
                Object obj;
                String string;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-174708490")) {
                    return (a) iSurgeon.surgeon$dispatch("-174708490", new Object[]{this, str});
                }
                if (str == null || str.length() == 0) {
                    return null;
                }
                try {
                    JSONObject object = JSON.parseObject(str);
                    obj = Result.constructor-impl((object == null || (string = object.getString("dayKey")) == null) ? null : new a(object.getIntValue("total"), string, object.getIntValue("dayCount")));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(g.a(th2));
                }
                return (a) (Result.isFailure-impl(obj) ? null : obj);
            }
        }

        public a(int i10, @NotNull String str, int i11) {
            i.f(str, "dayKey");
            this.f7084a = i10;
            this.f7085b = str;
            this.f7086c = i11;
        }

        public static a a(a aVar, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon, "48904418");
            int i10 = aVar.f7084a;
            if (zSupport) {
                return (a) iSurgeon.surgeon$dispatch("48904418", new Object[]{aVar, Integer.valueOf(i10), str, 0});
            }
            i.f(str, "dayKey");
            return new a(i10, str, 0);
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-191226266") ? ((Integer) iSurgeon.surgeon$dispatch("-191226266", new Object[]{this})).intValue() : this.f7086c;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "91512989") ? (String) iSurgeon.surgeon$dispatch("91512989", new Object[]{this}) : this.f7085b;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1077778579") ? ((Integer) iSurgeon.surgeon$dispatch("1077778579", new Object[]{this})).intValue() : this.f7084a;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1178939932")) {
                return (String) iSurgeon.surgeon$dispatch("-1178939932", new Object[]{this});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total", (Object) Integer.valueOf(this.f7084a));
            jSONObject.put("dayKey", (Object) this.f7085b);
            jSONObject.put("dayCount", (Object) Integer.valueOf(this.f7086c));
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "JSONObject().apply {\n   …\n        }.toJSONString()");
            return jSONString;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "586814767")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("586814767", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7084a == aVar.f7084a && i.a(this.f7085b, aVar.f7085b) && this.f7086c == aVar.f7086c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1834764006") ? ((Integer) iSurgeon.surgeon$dispatch("1834764006", new Object[]{this})).intValue() : d1.a(this.f7084a * 31, 31, this.f7085b) + this.f7086c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2123064798")) {
                return (String) iSurgeon.surgeon$dispatch("2123064798", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("FatigueRecord(total=");
            sb2.append(this.f7084a);
            sb2.append(", dayKey=");
            sb2.append(this.f7085b);
            sb2.append(", dayCount=");
            return c.a(sb2, this.f7086c, ')');
        }
    }

    public final int a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2016567880")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2016567880", new Object[]{this, "image_search_marketing_floor_choice"})).intValue();
        }
        try {
            obj = Result.constructor-impl(Integer.valueOf(b().b()));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null && (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2))) {
            th3.getMessage();
        }
        if (Result.isFailure-impl(obj)) {
            obj = 0;
        }
        return ((Number) obj).intValue();
    }

    public final a b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390610524")) {
            return (a) iSurgeon.surgeon$dispatch("390610524", new Object[]{this, "image_search_marketing_floor_choice"});
        }
        String strD = d();
        try {
            a aVarA = a.f7083d.a(ib0.a.c().n("search_coupon_floor_fatigue_image_search_marketing_floor_choice", CodeInputView.EMPTY_TEXT));
            if (aVarA == null) {
                if (!tb.a.f16105a.a()) {
                    Log.isLoggable("SearchFlowLog", 2);
                }
                aVarA = new a(0, strD, 0);
            } else if (!i.a(aVarA.c(), strD)) {
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    aVarA.c();
                    aVarA.d();
                }
                aVarA = a.a(aVarA, strD);
            } else if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                aVarA.d();
                aVarA.b();
            }
            obj = Result.constructor-impl(aVarA);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null && (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2))) {
            th3.getMessage();
        }
        a aVar = new a(0, strD, 0);
        if (Result.isFailure-impl(obj)) {
            obj = aVar;
        }
        return (a) obj;
    }

    public final void c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145469644")) {
            iSurgeon.surgeon$dispatch("-145469644", new Object[]{this, "image_search_marketing_floor_choice"});
            return;
        }
        try {
            a aVarB = b();
            String strD = d();
            a aVar = new a(aVarB.d() + 1, strD, i.a(aVarB.c(), strD) ? aVarB.b() + 1 : 1);
            ib0.a.c().A("search_coupon_floor_fatigue_image_search_marketing_floor_choice", aVar.e());
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                aVarB.d();
                aVar.d();
                aVarB.b();
                aVar.b();
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                th3.getMessage();
            }
        }
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456591900")) {
            return (String) iSurgeon.surgeon$dispatch("1456591900", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str = (InstrumentAPI.support(iSurgeon2, "-1206103883") ? (SimpleDateFormat) iSurgeon2.surgeon$dispatch("-1206103883", new Object[]{this}) : (SimpleDateFormat) f7082b.getValue()).format(new Date());
        i.e(str, "dayFormatter.format(Date())");
        return str;
    }
}
