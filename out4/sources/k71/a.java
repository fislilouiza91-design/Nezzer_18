package k71;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import o71.c;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@Nullable String str, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738343043")) {
            iSurgeon.surgeon$dispatch("738343043", new Object[]{str, map});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c.a("AEGTEventCenter", "logEvent: " + str + ",params: " + map);
        switch (str.hashCode()) {
            case -1326621389:
                if (!str.equals("AEGTEventAddToCart")) {
                    return;
                }
                break;
            case -735114763:
                str.equals("AEGTEventContentView");
                return;
            case -456669492:
                if (!str.equals("AEGTEventRegister")) {
                    return;
                }
                break;
            case 432638598:
                if (!str.equals("AEGTEventBeginCheckout")) {
                    return;
                }
                break;
            case 1348497376:
                if (!str.equals("AEGTEventLogin")) {
                    return;
                }
                break;
            case 1976868138:
                if (!str.equals("AEGTEventPurchase")) {
                    return;
                }
                break;
            case 1984387778:
                str.equals("AEGTEventAppOpen");
                return;
            default:
                return;
        }
        l71.a.c.a().f(str, map);
    }
}
