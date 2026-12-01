package d20;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.log.TLog;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static String d;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final ConcurrentHashMap<String, String> b = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();

    @NotNull
    public static final io.reactivex.disposables.a e = new io.reactivex.disposables.a();

    public static void g(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495966522")) {
            iSurgeon.surgeon$dispatch("-495966522", new Object[]{th});
        } else {
            TLog.loge("ASAL", th.getMessage());
        }
    }

    public static void h(m mVar, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888886389")) {
            iSurgeon.surgeon$dispatch("1888886389", new Object[]{mVar, str, map});
        } else {
            mVar.onNext("saas_service_account_region");
            mVar.onComplete();
        }
    }

    public static void i(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812228881")) {
            iSurgeon.surgeon$dispatch("-812228881", new Object[]{strArr});
        } else {
            OrangeConfig.getInstance().registerListener(strArr, new e(), true);
        }
    }

    public static String[] j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195883915")) {
            return (String[]) iSurgeon.surgeon$dispatch("1195883915", new Object[]{str});
        }
        i.f(str, "it");
        return (String[]) JSON.parseArray(a.o("saas_service_account_region", "saas_service_account_region", true).get("DomainNamespaceList")).toArray(new String[]{"saas_service_account_domain"});
    }

    public static void k(final m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378989776")) {
            iSurgeon.surgeon$dispatch("1378989776", new Object[]{mVar});
        } else {
            OrangeConfig.getInstance().registerListener(new String[]{"saas_service_account_region"}, new OConfigListener() { // from class: d20.d
                public final void onConfigUpdate(String str, Map map) {
                    f.h(mVar, str, map);
                }
            }, true);
        }
    }

    public static void l(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1298417166")) {
            iSurgeon.surgeon$dispatch("-1298417166", new Object[]{str, map});
            return;
        }
        f fVar = a;
        i.e(str, "namespace");
        fVar.o(str, "saas_service_account_domain", false);
    }

    @Override // d20.h
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058269960")) {
            iSurgeon.surgeon$dispatch("1058269960", new Object[]{this});
        } else {
            e.b(new r(new ObservableCreate(new androidx.fragment.app.a()).g(cv1.a.a), new b()).i(new c(), new d1(), Functions.c));
        }
    }

    @Override // d20.h
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058240169")) {
            iSurgeon.surgeon$dispatch("1058240169", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1791302406");
        ConcurrentHashMap<String, String> concurrentHashMap = b;
        ConcurrentHashMap<String, String> concurrentHashMap2 = c;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1791302406", new Object[]{this});
        } else {
            a aVar = a.a;
            concurrentHashMap2.putAll(aVar.g());
            concurrentHashMap.putAll(aVar.h());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1184253631")) {
            iSurgeon3.surgeon$dispatch("-1184253631", new Object[]{this});
        } else {
            Map<String, ?> all = com.aidc.immortal.a.a.getSharedPreferences("saas_service_account_region", 0).getAll();
            i.e(all, "getContext().getSharedPr…Context.MODE_PRIVATE).all");
            LinkedHashMap linkedHashMap = new LinkedHashMap(h0.a(all.size()));
            Iterator<T> it = all.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            concurrentHashMap2.putAll(linkedHashMap);
            Map<String, ?> all2 = com.aidc.immortal.a.a.getSharedPreferences("saas_service_account_domain", 0).getAll();
            i.e(all2, "getContext().getSharedPr…Context.MODE_PRIVATE).all");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(all2.size()));
            Iterator<T> it2 = all2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            concurrentHashMap.putAll(linkedHashMap2);
        }
        com.alibaba.aliexpress.gundam.ocean.netscene.i.b().a(new g());
    }

    @Override // d20.h
    @Nullable
    public final a.b c(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        String[] strArrSplit;
        String strN;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962327172")) {
            return (a.b) iSurgeon.surgeon$dispatch("-962327172", new Object[]{this, str, str2, str3});
        }
        if (TextUtils.isEmpty(str)) {
            strArrSplit = null;
        } else {
            if (TextUtils.isEmpty(str3)) {
                strN = n();
            } else {
                i.c(str3);
                Locale locale = Locale.ENGLISH;
                i.e(locale, "ENGLISH");
                strN = str3.toLowerCase(locale);
                i.e(strN, "(this as java.lang.String).toLowerCase(locale)");
            }
            ConcurrentHashMap<String, String> concurrentHashMap = b;
            i.c(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1609122100")) {
                string = (String) iSurgeon2.surgeon$dispatch("-1609122100", new Object[]{this, str, str2, strN});
            } else {
                StringBuilder sb = new StringBuilder(InitSecurityBridge.BLANK_STRING);
                sb.append(strN);
                sb.append('$');
                Locale locale2 = Locale.ENGLISH;
                i.e(locale2, "ENGLISH");
                String lowerCase = str.toLowerCase(locale2);
                i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                sb.append(lowerCase);
                sb.append('$');
                if (TextUtils.isEmpty(str2)) {
                    str2 = InitSecurityBridge.BLANK_STRING;
                }
                sb.append((Object) str2);
                string = sb.toString();
            }
            try {
                strArrSplit = TextUtils.split(concurrentHashMap.get(string), "\\$");
            } catch (Exception unused) {
                strArrSplit = null;
            }
        }
        if (strArrSplit == null) {
            return null;
        }
        if (strArrSplit.length == 0) {
            return null;
        }
        "1".equals(strArrSplit.length > 3 ? strArrSplit[3] : null);
        return new a.b(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1] : null, strArrSplit.length > 2 ? strArrSplit[2] : null);
    }

    @Override // d20.h
    @Nullable
    public final String d() {
        a.C0096a c0096a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428072332")) {
            return (String) iSurgeon.surgeon$dispatch("-1428072332", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-303367753")) {
            c0096a = (a.C0096a) iSurgeon2.surgeon$dispatch("-303367753", new Object[]{this});
        } else {
            String strN = n();
            m();
            c0096a = new a.C0096a(strN, 4);
        }
        return c0096a.a();
    }

    @Override // d20.h
    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460434656")) {
            iSurgeon.surgeon$dispatch("-1460434656", new Object[]{this, str});
        }
    }

    @Override // d20.h
    public final void f(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486314773")) {
            iSurgeon.surgeon$dispatch("486314773", new Object[]{this, Boolean.valueOf(z), Boolean.TRUE});
        }
    }

    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2039635465")) {
            return (String) iSurgeon.surgeon$dispatch("-2039635465", new Object[]{this});
        }
        String strG = tg0.e.q().g();
        i.e(strG, "getInstance().countryCode");
        Locale locale = Locale.ENGLISH;
        i.e(locale, "ENGLISH");
        String lowerCase = strG.toLowerCase(locale);
        i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2047694103")) {
            return (String) iSurgeon.surgeon$dispatch("-2047694103", new Object[]{this});
        }
        if (TextUtils.isEmpty(m())) {
            return "aeg";
        }
        ConcurrentHashMap<String, String> concurrentHashMap = c;
        String strM = m();
        i.c(strM);
        String str = concurrentHashMap.get(strM);
        d = str;
        if (TextUtils.isEmpty(str)) {
            return "aeg";
        }
        String str2 = d;
        i.c(str2);
        return str2;
    }

    public final Map<String, String> o(String str, String str2, boolean z) {
        String lowerCase;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066960567")) {
            return (Map) iSurgeon.surgeon$dispatch("2066960567", new Object[]{this, str, str2, Boolean.valueOf(z)});
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        if (configs == null) {
            return i0.e();
        }
        SharedPreferences.Editor editorEdit = com.aidc.immortal.a.a.getSharedPreferences(str2, 0).edit();
        for (Map.Entry<String, String> entry : configs.entrySet()) {
            String key = entry.getKey();
            i.e(key, "it.key");
            Locale locale = Locale.ENGLISH;
            i.e(locale, "ENGLISH");
            String lowerCase2 = key.toLowerCase(locale);
            i.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
            String value = entry.getValue();
            if (z) {
                i.e(value, "it.value");
                lowerCase = value.toLowerCase(locale);
                i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = value;
            }
            editorEdit.putString(lowerCase2, lowerCase);
        }
        editorEdit.apply();
        return configs;
    }
}
