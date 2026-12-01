package p60;

import android.view.View;
import c60.e;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView;
import java.util.List;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static Map a(@NotNull BaseSkuProvider baseSkuProvider) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-661859926") ? (Map) iSurgeon.surgeon$dispatch("-661859926", new Object[]{baseSkuProvider}) : i0.e();
        }

        public static void b(@NotNull BaseSkuProvider baseSkuProvider, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "518083225")) {
                iSurgeon.surgeon$dispatch("518083225", new Object[]{baseSkuProvider, jSONObject});
            }
        }
    }

    void a();

    @NotNull
    Map<String, SkuPropertyRowView> c();

    void e(@Nullable JSONObject jSONObject);

    @NotNull
    List<e> h(@NotNull List<e> list);

    void i(@NotNull View view, @NotNull List<e> list);

    void j(@NotNull View view, @NotNull List<e> list);

    void n(@NotNull View view, @Nullable String str);
}
