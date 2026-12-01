package t70;

import aa0.z0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.findsimilar.DailyPopupRateLimiter$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final kv1.a<Calendar> b;

    /* JADX INFO: renamed from: t70.a$a, reason: collision with other inner class name */
    public static final class C0207a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final String b;

        public C0207a(int i, @NotNull String str) {
            this.a = i;
            this.b = str;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1286053967") ? ((Integer) iSurgeon.surgeon$dispatch("-1286053967", new Object[]{this})).intValue() : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1482763727") ? (String) iSurgeon.surgeon$dispatch("-1482763727", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-162498568")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-162498568", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0207a)) {
                return false;
            }
            C0207a c0207a = (C0207a) obj;
            return this.a == c0207a.a && i.a(this.b, c0207a.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1006937169") ? ((Integer) iSurgeon.surgeon$dispatch("-1006937169", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "369187893")) {
                return (String) iSurgeon.surgeon$dispatch("369187893", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("State(count=");
            sb.append(this.a);
            sb.append(", date=");
            return z0.b(sb, this.b, ')');
        }
    }

    public a(Object obj) {
        DailyPopupRateLimiter$1 dailyPopupRateLimiter$1 = new kv1.a<Calendar>() { // from class: com.aliexpress.android.moduleaisku.util.findsimilar.DailyPopupRateLimiter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final Calendar invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-313303224")) {
                    return (Calendar) iSurgeon.surgeon$dispatch("-313303224", new Object[]{this});
                }
                Calendar calendar = Calendar.getInstance();
                i.e(calendar, "getInstance()");
                return calendar;
            }
        };
        i.f(dailyPopupRateLimiter$1, "calendarProvider");
        this.a = "sku_unavailable_popup_v1";
        this.b = dailyPopupRateLimiter$1;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403540893")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("403540893", new Object[]{this})).booleanValue();
        }
        String strD = d();
        C0207a c0207aB = b();
        int iA = i.a(c0207aB.b(), strD) ? c0207aB.a() : 0;
        if (!i.a(c0207aB.b(), strD)) {
            e(0, strD);
        }
        return iA < 3;
    }

    public final C0207a b() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089851633")) {
            return (C0207a) iSurgeon.surgeon$dispatch("-2089851633", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl(ib0.a.c().n(this.a, InitSecurityBridge.BLANK_STRING));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = InitSecurityBridge.BLANK_STRING;
        }
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            return new C0207a(0, InitSecurityBridge.BLANK_STRING);
        }
        try {
            JSONObject object = JSON.parseObject(str);
            if (object == null) {
                return new C0207a(0, InitSecurityBridge.BLANK_STRING);
            }
            int intValue = object.getIntValue("count");
            String string = object.getString("last_reset_date");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            return new C0207a(intValue, string);
        } catch (JSONException unused) {
            return new C0207a(0, InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "644970982")) {
            iSurgeon.surgeon$dispatch("644970982", new Object[]{this});
            return;
        }
        String strD = d();
        C0207a c0207aB = b();
        e(i.a(c0207aB.b(), strD) ? 1 + c0207aB.a() : 1, strD);
    }

    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195880468")) {
            return (String) iSurgeon.surgeon$dispatch("-195880468", new Object[]{this});
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(((Calendar) this.b.invoke()).getTime());
        i.e(str, "fmt.format(calendarProvider().time)");
        return str;
    }

    public final void e(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1275125339")) {
            iSurgeon.surgeon$dispatch("1275125339", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", Integer.valueOf(i));
        jSONObject.put("last_reset_date", str);
        try {
            ib0.a.c().A(this.a, jSONObject.toJSONString());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
