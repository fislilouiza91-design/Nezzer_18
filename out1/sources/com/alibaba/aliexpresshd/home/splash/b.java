package com.alibaba.aliexpresshd.home.splash;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.alibaba.aliexpresshd.home.splash.a f8360c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f8358a = com.aidc.immortal.a.f6247a.getSharedPreferences("ae_splash_screen_frequency_records", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SimpleDateFormat f8359b = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8361a = new b();
    }

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1992412019") ? (b) iSurgeon.surgeon$dispatch("-1992412019", new Object[0]) : a.f8361a;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1231968407") ? ((Long) iSurgeon.surgeon$dispatch("1231968407", new Object[]{this})).longValue() : this.f8358a.getLong("lastOnBoardingSplashShowTime", 0L);
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248058139") ? ((Long) iSurgeon.surgeon$dispatch("-248058139", new Object[]{this})).longValue() : this.f8358a.getLong("lastSplashAnimationTime", 0L);
    }

    public final Map<String, Integer> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713117360")) {
            return (Map) iSurgeon.surgeon$dispatch("713117360", new Object[]{this});
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f8358a.getAll().entrySet()) {
            if (entry.getKey().startsWith("showHistoryToday_") && (entry.getValue() instanceof Integer)) {
                map.put(entry.getKey(), (Integer) entry.getValue());
            }
        }
        return map;
    }

    public final int e(long j10, Map<String, Integer> map) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71146384")) {
            return ((Integer) iSurgeon.surgeon$dispatch("71146384", new Object[]{this, Long.valueOf(j10), map})).intValue();
        }
        String strB = androidx.credentials.e.b(j10, "showHistoryToday_");
        if (map == null || map.isEmpty() || !map.containsKey(strB) || (num = map.get(strB)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int f(String str, Map<String, Integer> map) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049382766")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1049382766", new Object[]{this, str, map})).intValue();
        }
        if (map == null || map.isEmpty() || TextUtils.isEmpty(str) || !map.containsKey(str) || (num = map.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "194883036") ? ((Integer) iSurgeon.surgeon$dispatch("194883036", new Object[]{this})).intValue() : this.f8358a.getInt("totalShowTimesToday", 0);
    }

    public final void h(SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671129590")) {
            iSurgeon.surgeon$dispatch("-671129590", new Object[]{this, screen});
            return;
        }
        com.alibaba.aliexpresshd.home.splash.a aVar = this.f8360c;
        if (aVar == null) {
            return;
        }
        aVar.f(aVar.c() + 1);
        int iE = e(screen.id, aVar.b()) + 1;
        long j10 = screen.id;
        Map<String, Integer> mapB = aVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "763209713")) {
            iSurgeon2.surgeon$dispatch("763209713", new Object[]{this, Long.valueOf(j10), Integer.valueOf(iE), mapB});
        } else {
            String strB = androidx.credentials.e.b(j10, "showHistoryToday_");
            if (mapB != null) {
                mapB.put(strB, Integer.valueOf(iE));
            }
        }
        com.aliexpress.service.utils.l.e("AESplash.FrequencyMgr", "increase, after change, entity: " + aVar, new Object[0]);
        m(aVar);
    }

    public final void i(SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838591940")) {
            iSurgeon.surgeon$dispatch("-838591940", new Object[]{this, screen});
            return;
        }
        com.alibaba.aliexpresshd.home.splash.a aVar = this.f8360c;
        if (aVar == null || TextUtils.isEmpty(screen.splashBizCode)) {
            return;
        }
        aVar.f(aVar.c() + 1);
        int iF = f(screen.splashBizCode, aVar.b()) + 1;
        String str = screen.splashBizCode;
        Map<String, Integer> mapB = aVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1756628927")) {
            iSurgeon2.surgeon$dispatch("-1756628927", new Object[]{this, str, Integer.valueOf(iF), mapB});
        } else if (mapB != null && !TextUtils.isEmpty(str)) {
            mapB.put(str, Integer.valueOf(iF));
        }
        com.aliexpress.service.utils.l.e("AESplash.FrequencyMgr", "increase, after change, entity: " + aVar, new Object[0]);
        m(aVar);
    }

    public final Pair<Boolean, String> j(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779034576")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1779034576", new Object[]{this, Long.valueOf(j10)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String string = InstrumentAPI.support(iSurgeon2, "-1867498702") ? (String) iSurgeon2.surgeon$dispatch("-1867498702", new Object[]{this}) : this.f8358a.getString("lastShowDate", CodeInputView.EMPTY_TEXT);
        String str = this.f8359b.format(new Date(j10));
        return new Pair<>(Boolean.valueOf(string.equals(str)), str);
    }

    public final void k(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408774714")) {
            iSurgeon.surgeon$dispatch("1408774714", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.f8358a.edit().putLong("lastOnBoardingSplashShowTime", j10).apply();
        }
    }

    public final void l(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-793266534")) {
            iSurgeon.surgeon$dispatch("-793266534", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.f8358a.edit().putLong("lastSplashAnimationTime", j10).apply();
        }
    }

    public final void m(com.alibaba.aliexpresshd.home.splash.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096832550")) {
            iSurgeon.surgeon$dispatch("-1096832550", new Object[]{this, aVar});
            return;
        }
        SharedPreferences.Editor editorEdit = this.f8358a.edit();
        editorEdit.putString("lastShowDate", aVar.a());
        editorEdit.putInt("totalShowTimesToday", aVar.c());
        Map<String, Integer> mapB = aVar.b();
        if (mapB != null && !mapB.isEmpty()) {
            for (Map.Entry<String, Integer> entry : mapB.entrySet()) {
                editorEdit.putInt(entry.getKey(), entry.getValue().intValue());
            }
        }
        editorEdit.apply();
    }

    public final void n(com.alibaba.aliexpresshd.home.splash.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94191162")) {
            iSurgeon.surgeon$dispatch("94191162", new Object[]{this, aVar});
        } else {
            this.f8360c = aVar;
        }
    }
}
