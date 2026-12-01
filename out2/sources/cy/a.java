package cy;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.repo.CardModalFeedbackRepoImpl;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CardModalFeedbackRepoImpl a;

    public a(@NotNull CardModalFeedbackRepoImpl cardModalFeedbackRepoImpl) {
        this.a = cardModalFeedbackRepoImpl;
    }

    public final void a(@NotNull JSONObject jSONObject, @Nullable String str, @NotNull kv1.a aVar, @NotNull l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267779129")) {
            iSurgeon.surgeon$dispatch("-1267779129", new Object[]{this, str, jSONObject, lVar, aVar});
            return;
        }
        i.f(jSONObject, "extInfo");
        i.f(lVar, "onSuccess");
        i.f(aVar, "onError");
        this.a.b(jSONObject, str, aVar, lVar);
    }
}
