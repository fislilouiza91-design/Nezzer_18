package android.taobao.windvane.extra.uc;

import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.U4Engine;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        new AtomicBoolean(false);
    }

    public static String a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624416762")) {
            return (String) iSurgeon.surgeon$dispatch("624416762", new Object[]{context});
        }
        b0.a.a().getClass();
        return y.f.f16985a.f17006t == 0 ? U4Engine.getInnerCompressedFilePath(context.getApplicationInfo().nativeLibraryDir).getAbsolutePath() : CodeInputView.EMPTY_TEXT;
    }
}
