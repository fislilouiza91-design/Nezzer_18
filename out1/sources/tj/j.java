package tj;

import android.app.Application;
import android.content.Intent;
import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.global.payment.googlepay.GooglePayHelper;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import com.alibaba.global.payment.ui.pojo.GooglePayChannelData;
import com.alibaba.global.payment.ui.viewmodel.p0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends androidx.p002lifecycle.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final GooglePayHelper f16195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f16197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f16198e;

    public j(@NotNull Application application, @NotNull GooglePayHelper googlePayHelper) {
        super(application);
        this.f16195b = googlePayHelper;
        this.f16196c = j.class.getSimpleName();
        C0250e0 c0250e0 = new C0250e0();
        Boolean bool = Boolean.FALSE;
        c0250e0.m(bool);
        new C0250e0();
        C0250e0<Boolean> c0250e1 = new C0250e0<>();
        c0250e1.m(bool);
        this.f16197d = c0250e1;
        new C0250e0();
    }

    public final void N0(@Nullable GooglePayChannelData googlePayChannelData, @Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62334282")) {
            iSurgeon.surgeon$dispatch("62334282", new Object[]{this, googlePayChannelData, aVar});
            return;
        }
        String strBuildQueryAvailableJsonString = googlePayChannelData != null ? googlePayChannelData.buildQueryAvailableJsonString() : null;
        if (kotlin.jvm.internal.i.a(this.f16198e, strBuildQueryAvailableJsonString)) {
            return;
        }
        this.f16198e = strBuildQueryAvailableJsonString;
        aVar.b();
        this.f16197d.m(Boolean.FALSE);
        if (TextUtils.isEmpty(strBuildQueryAvailableJsonString)) {
            return;
        }
        kotlin.jvm.internal.i.c(strBuildQueryAvailableJsonString);
        this.f16195b.a(strBuildQueryAvailableJsonString, new h(aVar, this));
    }

    @NotNull
    public final LiveData<Boolean> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1446189255") ? (LiveData) iSurgeon.surgeon$dispatch("-1446189255", new Object[]{this}) : this.f16197d;
    }

    public final void P0(@Nullable GooglePayChannelData googlePayChannelData, @Nullable ExchangeTokenInfoV2 exchangeTokenInfoV2, @Nullable k kVar, @NotNull p0 p0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637301093")) {
            iSurgeon.surgeon$dispatch("-637301093", new Object[]{this, googlePayChannelData, 10086, exchangeTokenInfoV2, kVar, p0Var});
        } else if (googlePayChannelData != null) {
            this.f16195b.c(googlePayChannelData.buildQueryTokenJsonString(), new com.alibaba.global.payment.googlepay.a(kVar, exchangeTokenInfoV2, p0Var, this));
        }
    }

    public final void S0(int i10, int i11, @Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464123273")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-464123273", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), intent})).getClass();
        } else {
            this.f16195b.b(i10, i11, intent);
        }
    }
}
