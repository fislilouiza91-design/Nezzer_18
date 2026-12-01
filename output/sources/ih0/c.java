package ih0;

import android.text.SpannableStringBuilder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public abstract List<e> a(@NotNull Map<String, String> map, @NotNull Map<String, String> map2, @NotNull SpannableStringBuilder spannableStringBuilder);

    public abstract void b(@NotNull SpannableStringBuilder spannableStringBuilder, @NotNull List<? extends e> list, int i12, int i13);

    public final void c(@NotNull SpannableStringBuilder spannableStringBuilder, int i12, int i13, @NotNull Object... objArr) {
        int i14 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257134181")) {
            iSurgeon.surgeon$dispatch("-1257134181", new Object[]{this, spannableStringBuilder, Integer.valueOf(i12), Integer.valueOf(i13), objArr});
            return;
        }
        if (i12 != spannableStringBuilder.length()) {
            int length = objArr.length;
            while (i14 < length) {
                Object obj = objArr[i14];
                i14++;
                spannableStringBuilder.setSpan(obj, i12, i13, 33);
            }
        }
    }
}
