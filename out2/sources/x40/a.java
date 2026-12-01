package x40;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @ColorInt
    public final int a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443699341")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1443699341", new Object[]{this, str})).intValue();
        }
        if (str != null) {
            try {
                if (!t.t(str, "#", false)) {
                    return Color.parseColor(i.l(str, "#"));
                }
            } catch (Exception e) {
                l.d("parseColor", e, new Object[0]);
            }
        }
        if (str != null) {
            return Color.parseColor(str);
        }
        return 0;
    }
}
