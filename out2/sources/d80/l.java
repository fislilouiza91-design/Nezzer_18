package d80;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$1;
import com.aliexpress.android.placeorder.usecase.SubmitOrderUseCase$fillCardExecute$2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // d80.d
    public final void a(@NotNull SubmitOrderUseCase$fillCardExecute$1 submitOrderUseCase$fillCardExecute$1, @NotNull SubmitOrderUseCase$fillCardExecute$2 submitOrderUseCase$fillCardExecute$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036354830")) {
            iSurgeon.surgeon$dispatch("-1036354830", new Object[]{this, submitOrderUseCase$fillCardExecute$1, submitOrderUseCase$fillCardExecute$2});
        } else {
            submitOrderUseCase$fillCardExecute$1.invoke(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        }
    }
}
