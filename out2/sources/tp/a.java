package tp;

import android.taobao.windvane.extra.uc.t;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public bs.a g;

    public final boolean onConsoleMessage(@Nullable ConsoleMessage consoleMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656976097")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-656976097", new Object[]{this, consoleMessage})).booleanValue();
        }
        if (consoleMessage != null) {
            try {
                if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                    String str = consoleMessage.lineNumber() + ": " + consoleMessage.message();
                    String strMessage = consoleMessage.message();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1204709203")) {
                        iSurgeon2.surgeon$dispatch("1204709203", new Object[]{this, strMessage});
                    } else if (strMessage != null && !TextUtils.isEmpty(strMessage)) {
                        this.g.getPreRenderInfo().a(strMessage);
                    }
                    d.i("PreRenderWebChromeClient", str);
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        Result.constructor-impl(l.a);
        return super.onConsoleMessage(consoleMessage);
    }
}
