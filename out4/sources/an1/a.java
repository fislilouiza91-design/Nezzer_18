package an1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.lazada.msg.ui.data.model.ActionResult;
import com.lazada.msg.ui.data.model.ActionResultMsg;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e<ActionResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // an1.e
    public final void a(@NonNull Exception exc, @Nullable oo1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761051801")) {
            iSurgeon.surgeon$dispatch("761051801", new Object[]{this, exc, bVar});
            return;
        }
        String message = exc.getMessage();
        if (TextUtils.isEmpty(message)) {
            return;
        }
        ToastUtil.b(Env.getApplication(), 0, message);
    }

    @Override // an1.e
    public final void b(@Nullable Object obj, @Nullable oo1.b bVar) {
        ActionResultMsg actionResultMsg;
        ActionResult actionResult = (ActionResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285249866")) {
            iSurgeon.surgeon$dispatch("-285249866", new Object[]{this, actionResult, bVar});
        } else {
            if (actionResult == null || (actionResultMsg = actionResult.result) == null || TextUtils.isEmpty(actionResultMsg.toastMsg)) {
                return;
            }
            ToastUtil.b(Env.getApplication(), 0, actionResultMsg.toastMsg);
        }
    }
}
