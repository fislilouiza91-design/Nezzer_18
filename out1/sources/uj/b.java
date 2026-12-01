package uj;

import android.app.Activity;
import androidx.p002lifecycle.v0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.global.payment.ui.viewmodel.o0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nWalletSCAViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletSCAViewModel.kt\ncom/alibaba/global/payment/pad/WalletSCAViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f16532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public o0.c f16533b;

    public b(@NotNull Activity activity) {
        i.f(activity, "activity");
        this.f16532a = activity;
    }

    public final void N0(@NotNull String str, @NotNull JSONObject jSONObject, @NotNull o0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345862554")) {
            iSurgeon.surgeon$dispatch("345862554", new Object[]{this, str, jSONObject, cVar});
            return;
        }
        i.f(str, "sdkType");
        String string = jSONObject.getString("paymentsSdkParameters");
        Map map = string != null ? (Map) JSON.parseObject(string, new TypeReference<Map<String, ? extends String>>() { // from class: com.alibaba.global.payment.pad.WalletSCAViewModel$checkout$sdkParameters$1$1
        }, new Feature[0]) : null;
        if (map != null) {
            this.f16533b = cVar;
            we1.a.a.a(this.f16532a, map, new a(this));
        } else {
            cVar.b("paymentsSdkParameters " + str + " init error");
        }
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875339956")) {
            iSurgeon.surgeon$dispatch("875339956", new Object[]{this});
        } else {
            super.onCleared();
            this.f16533b = null;
        }
    }
}
