package tu;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.ChoiceBarBaseView;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final Map<String, String> b;

    public f(@NotNull Context context, @NotNull Map<String, String> map) {
        this.a = context;
        this.b = map;
    }

    @NotNull
    public final ChoiceBarBaseView a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1983837294") ? (ChoiceBarBaseView) iSurgeon.surgeon$dispatch("1983837294", new Object[]{this, str, str2}) : new UniCartChoiceBarView(this.a, this.b);
    }
}
