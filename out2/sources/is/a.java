package is;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.GregorianCalendar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final boolean a;
    public static final boolean b;
    public static final boolean c;
    public static final int d;
    public static final int e;
    public static final boolean f;
    public static final boolean g;

    @NotNull
    public static final String h;
    public static final boolean i;
    public static volatile Boolean j;
    public static final LinkedHashSet k;

    @Nullable
    public static Boolean l;

    @NotNull
    public static final a m = new a();

    /* JADX INFO: renamed from: is.a$a, reason: collision with other inner class name */
    public static final class C0144a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final C0144a a = new C0144a();

        public final void onConfigUpdate(String str, Map<String, String> map) {
            Map configs;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "187720931")) {
                iSurgeon.surgeon$dispatch("187720931", new Object[]{this, str, map});
                return;
            }
            if (!"page_flash_switchs".equals(str) || (configs = OrangeConfig.getInstance().getConfigs(str)) == null || configs.isEmpty()) {
                return;
            }
            if (configs.get("enable_save_by_net") != null) {
                ib0.a.c().u("page_flash_enable_save_by_net", "true".equals((String) configs.get("enable_save_by_net")));
            }
            Object obj = configs.get("save_by_net_api_names");
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (obj != null) {
                String str3 = (String) configs.get("save_by_net_api_names");
                if (str3 == null) {
                    str3 = InitSecurityBridge.BLANK_STRING;
                }
                ib0.a.c().A("page_flash_save_by_net_api_names", str3);
            }
            if (configs.get("save_by_net_biz_code") != null) {
                String str4 = (String) configs.get("save_by_net_biz_code");
                if (str4 != null) {
                    str2 = str4;
                }
                ib0.a.c().A("page_flash_save_by_net_biz_code", str2);
            }
        }
    }

    static {
        String string;
        Integer numH;
        Integer numH2;
        OrangeConfig.getInstance().registerListener(new String[]{"page_flash_switchs"}, C0144a.a, true);
        String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "asyncWriteCache", "true");
        a = config != null ? Boolean.parseBoolean(config) : true;
        String config2 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enable_page_flash", "true");
        b = config2 != null ? Boolean.parseBoolean(config2) : true;
        String config3 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enable_not_wifi", "true");
        c = config3 != null ? Boolean.parseBoolean(config3) : true;
        String config4 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "mem_max", "50");
        d = (config4 == null || (numH2 = s.h(config4)) == null) ? 50 : numH2.intValue();
        String config5 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "exact_minutes", "1");
        e = (config5 == null || (numH = s.h(config5)) == null) ? 1 : numH.intValue();
        String config6 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enable_async_save_cache", "true");
        f = config6 != null ? Boolean.parseBoolean(config6) : true;
        String config7 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enable_async_write_cache", "true");
        g = config7 != null ? Boolean.parseBoolean(config7) : true;
        String str = "C-Detail-local";
        String config8 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enable_save_by_web_biz_code", "C-Detail-local");
        if (config8 != null && (string = config8.toString()) != null) {
            str = string;
        }
        h = str;
        String config9 = OrangeConfig.getInstance().getConfig("page_flash_switchs", "batchSingleThread", "true");
        i = config9 != null ? Boolean.parseBoolean(config9) : true;
        k = new LinkedHashSet();
        l = Boolean.FALSE;
    }

    public final void a(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079770279")) {
            iSurgeon.surgeon$dispatch("-1079770279", new Object[]{this, list});
            return;
        }
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        k.addAll(list2);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "235379452")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("235379452", new Object[]{this})).booleanValue();
        }
        Boolean bool = l;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean c() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680817706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1680817706", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enableProcessLocalDataPlusExtParam", "true");
        if (config == null || (string = config.toString()) == null) {
            string = "true";
        }
        return string.equals("true");
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582544015")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1582544015", new Object[]{this})).getClass();
            return;
        }
        try {
            if (j == null) {
                String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "enable_save_by_net", "true");
                j = config != null ? Boolean.valueOf(Boolean.parseBoolean(config)) : null;
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final void e() {
        LinkedHashSet linkedHashSet = k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1263329807")) {
            return;
        }
        try {
            linkedHashSet.clear();
            String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "save_by_net_api_names", "mtop.aliexpress.fc.gateway.campaign.data");
            i.e(config, "apis");
            Result.constructor-impl(Boolean.valueOf(linkedHashSet.addAll(y.m0(w.M(config, new String[]{","}, 0, 6)))));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-522720196") ? ((Boolean) iSurgeon.surgeon$dispatch("-522720196", new Object[]{this})).booleanValue() : a;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1704858033") ? ((Boolean) iSurgeon.surgeon$dispatch("-1704858033", new Object[]{this})).booleanValue() : i;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-379839413") ? ((Boolean) iSurgeon.surgeon$dispatch("-379839413", new Object[]{this})).booleanValue() : f;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1381290399") ? ((Boolean) iSurgeon.surgeon$dispatch("1381290399", new Object[]{this})).booleanValue() : g;
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064681482") ? ((Boolean) iSurgeon.surgeon$dispatch("-1064681482", new Object[]{this})).booleanValue() : c;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712406013") ? ((Boolean) iSurgeon.surgeon$dispatch("1712406013", new Object[]{this})).booleanValue() : b;
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1920704141")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1920704141", new Object[]{this})).booleanValue();
        }
        Boolean bool = j;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1608441365") ? ((Integer) iSurgeon.surgeon$dispatch("1608441365", new Object[]{this})).intValue() : d;
    }

    @NotNull
    public final Set<String> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "317671155") ? (Set) iSurgeon.surgeon$dispatch("317671155", new Object[]{this}) : k;
    }

    @NotNull
    public final String o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1916831729") ? (String) iSurgeon.surgeon$dispatch("1916831729", new Object[]{this}) : h;
    }

    public final boolean p(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878235736")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1878235736", new Object[]{this, num})).booleanValue();
        }
        int iIntValue = num != null ? num.intValue() : e;
        long jC = b.c();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(jC);
        return gregorianCalendar.get(12) >= 60 - iIntValue || gregorianCalendar.get(12) <= iIntValue;
    }

    public final boolean q() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-494141539")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-494141539", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "pageFlashAsyncTrack", "true");
        if (config == null || (string = config.toString()) == null) {
            string = "true";
        }
        return string.equals("true");
    }

    public final void r(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1230019134")) {
            iSurgeon.surgeon$dispatch("-1230019134", new Object[]{this, Boolean.valueOf(z)});
        } else {
            l = Boolean.valueOf(z);
        }
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798812126")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-798812126", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("page_flash_switchs", "setTotalSize", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }
}
