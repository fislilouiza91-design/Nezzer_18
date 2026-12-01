package od0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final k b = new k();

    @NotNull
    public static final ArrayList<ImageItem> a = new ArrayList<>();

    @NotNull
    public final ArrayList<ImageItem> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "650856414") ? (ArrayList) iSurgeon.surgeon$dispatch("650856414", new Object[]{this}) : a;
    }
}
