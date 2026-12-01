package lz;

import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull c cVar, @NotNull String str, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-303381029")) {
                iSurgeon.surgeon$dispatch("-303381029", new Object[]{cVar, str, Integer.valueOf(i)});
            } else {
                i.f(str, "productId");
            }
        }
    }

    void a(@NotNull List<? extends List<? extends IAncItemModel>> list, boolean z, boolean z2);

    @Nullable
    ViewGroup b(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar);

    void c(@NotNull Class<? extends IAncItemModel> cls, @NotNull st.a<?> aVar);

    void d(int i, @NotNull String str);

    void e(@NotNull d dVar);

    void f(@NotNull String str, boolean z);

    void g(@NotNull JSONObject jSONObject, @NotNull String str);
}
