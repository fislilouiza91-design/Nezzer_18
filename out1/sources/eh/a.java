package eh;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import dh0.v;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import tg0.e;
import vg0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f13204a = new a();

    @JvmStatic
    @NotNull
    public static final HashMap<String, String> a() {
        String strG;
        String appLanguage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314377034")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1314377034", new Object[0]);
        }
        Pair pair = new Pair("OS", "Android");
        a aVar = f13204a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1973589828")) {
            strG = (String) iSurgeon2.surgeon$dispatch("-1973589828", new Object[]{aVar});
        } else {
            strG = e.q().g();
            i.e(strG, "getInstance().countryCode");
        }
        Pair pair2 = new Pair("shipTo", strG);
        ISurgeon iSurgeon3 = $surgeonFlag;
        Pair pair3 = new Pair("deviceLevel", String.valueOf(InstrumentAPI.support(iSurgeon3, "-631904396") ? ((Integer) iSurgeon3.surgeon$dispatch("-631904396", new Object[]{aVar})).intValue() : v.a.a()));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-496718531")) {
            appLanguage = (String) iSurgeon4.surgeon$dispatch("-496718531", new Object[]{aVar});
        } else {
            appLanguage = LanguageUtil.getAppLanguage(com.aidc.immortal.a.f6247a);
            i.e(appLanguage, "getAppLanguage(ApplicationContext.getContext())");
        }
        Pair pair4 = new Pair("language", appLanguage);
        ISurgeon iSurgeon5 = $surgeonFlag;
        return i0.g(new Pair[]{pair, pair2, pair3, pair4, new Pair("isEu", String.valueOf(InstrumentAPI.support(iSurgeon5, "962115224") ? ((Boolean) iSurgeon5.surgeon$dispatch("962115224", new Object[]{aVar})).booleanValue() : d.i().n()))});
    }

    @JvmStatic
    public static final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5719666")) {
            return ((Integer) iSurgeon.surgeon$dispatch("5719666", new Object[0])).intValue();
        }
        a aVar = f13204a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        int i10 = 15;
        int i11 = InstrumentAPI.support(iSurgeon2, "962115224") ? ((Boolean) iSurgeon2.surgeon$dispatch("962115224", new Object[]{aVar})).booleanValue() : d.i().n() ? 15 : 0;
        ISurgeon iSurgeon3 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon3, "-631904396") ? ((Integer) iSurgeon3.surgeon$dispatch("-631904396", new Object[]{aVar})).intValue() : v.a.a();
        if (iIntValue != 0) {
            i10 = iIntValue != 1 ? 5 : 10;
        }
        return i11 + i10;
    }
}
