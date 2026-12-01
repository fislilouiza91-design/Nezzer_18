package i8;

import com.alibaba.aliexpress.android.search.activate.bean.LocalSearchHistoryItem;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final String a(@Nullable String str) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "680116101")) {
            return (String) iSurgeon.surgeon$dispatch("680116101", new Object[]{10, str});
        }
        StringBuilder sb2 = new StringBuilder();
        List<LocalSearchHistoryItem> listH = d.h(str);
        List list = listH;
        if (list != null && !list.isEmpty()) {
            for (LocalSearchHistoryItem localSearchHistoryItem : listH) {
                int i11 = i10 + 1;
                String str2 = localSearchHistoryItem != null ? localSearchHistoryItem.keyWord : null;
                if (str2 == null) {
                    str2 = CodeInputView.EMPTY_TEXT;
                }
                sb2.append(str2);
                if (i10 != listH.size() - 1) {
                    sb2.append(",");
                }
                i10 = i11;
            }
        }
        String string = sb2.toString();
        i.e(string, "sb.toString()");
        return string;
    }
}
