package tr;

import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.List;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nImageUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageUtils.kt\ncom/aliexpress/adc/ssr/image/ImageUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean a(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682229848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1682229848", new Object[]{str, Boolean.valueOf(z)})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        if (c(str)) {
            if (!z || !AdcConfigManager.a.e("enable_image_cdn_for_channel", true)) {
                for (Object obj : AdcConfigManager.a.j("enable_image_cdn_white_list_v1", r.g(new String[]{"ae-pic-a1.aliexpress-media.com", "ae01.alicdn.com"}))) {
                    if (w.u(str, (String) obj, false)) {
                        if (obj != null) {
                        }
                    }
                }
                obj = null;
                if (obj != null) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public static final Triple<Integer, Integer, Integer> b(@NotNull String str) {
        Triple<Integer, Integer, Integer> triple;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441174306")) {
            return (Triple) iSurgeon.surgeon$dispatch("1441174306", new Object[]{str});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        Triple<Integer, Integer, Integer> triple2 = new Triple<>(0, 0, 0);
        try {
            List listM = w.M(str, new String[]{"_."}, 0, 6);
            if (!listM.isEmpty()) {
                List listM2 = w.M((CharSequence) listM.get(0), new String[]{"_"}, 0, 6);
                if (listM2.size() >= 2) {
                    List listM3 = w.M((CharSequence) listM2.get(listM2.size() - 1), new String[]{"."}, 0, 6);
                    if (listM3.size() == 2) {
                        if (w.u((CharSequence) listM3.get(0), "q", true)) {
                            List listM4 = w.M((CharSequence) listM3.get(0), new String[]{"q"}, 0, 4);
                            if (listM4.size() == 2) {
                                List listM5 = w.M((CharSequence) listM4.get(0), new String[]{"x"}, 0, 6);
                                if (listM5.size() == 2) {
                                    triple = new Triple<>(Integer.valueOf(Integer.parseInt((String) listM5.get(0))), Integer.valueOf(Integer.parseInt((String) listM5.get(1))), Integer.valueOf(listM2.size()));
                                    triple2 = triple;
                                }
                            }
                        } else {
                            List listM6 = w.M((CharSequence) listM3.get(0), new String[]{"x"}, 0, 6);
                            if (listM6.size() == 2) {
                                triple = new Triple<>(Integer.valueOf(Integer.parseInt((String) listM6.get(0))), Integer.valueOf(Integer.parseInt((String) listM6.get(1))), Integer.valueOf(listM2.size()));
                                triple2 = triple;
                            }
                        }
                    }
                }
            }
            Result.constructor-impl(l.a);
            return triple2;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return triple2;
        }
    }

    public static final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129376745")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1129376745", new Object[]{str})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return t.l(str, ".jpg", false) || t.l(str, ".jpeg", false) || t.l(str, ".png", false) || t.l(str, ".webp", false) || t.l(str, ".avif", false);
    }

    public static final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142513822")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2142513822", new Object[0])).booleanValue();
        }
        AdcConfigManager adcConfigManager = AdcConfigManager.a;
        if (adcConfigManager.e("enable_image_cost_switch_new", true)) {
            return ImageRateUtil.a(adcConfigManager.f(10, "enable_image_cost_sample"));
        }
        return false;
    }
}
