package od0;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements rd0.a.InterfaceC0194a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public OnImagePickCompleteListener a;

    public static j b(OnImagePickCompleteListener onImagePickCompleteListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132144286")) {
            return (j) iSurgeon.surgeon$dispatch("1132144286", new Object[]{onImagePickCompleteListener});
        }
        j jVar = new j();
        jVar.a = onImagePickCompleteListener;
        return jVar;
    }

    @Override // rd0.a.InterfaceC0194a
    public final void a(int i, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472470565")) {
            iSurgeon.surgeon$dispatch("-1472470565", new Object[]{this, Integer.valueOf(i), intent});
            return;
        }
        OnImagePickCompleteListener onImagePickCompleteListener = this.a;
        if (onImagePickCompleteListener != null && i == 1433 && intent.hasExtra("pickerResult")) {
            onImagePickCompleteListener.onImagePickComplete((ArrayList) intent.getSerializableExtra("pickerResult"));
        } else if (onImagePickCompleteListener instanceof OnImagePickCompleteListener2) {
            if (i == 0) {
                i = PickerError.CANCEL.getCode();
            }
            ((OnImagePickCompleteListener2) onImagePickCompleteListener).onPickFailed(PickerError.valueOf(i));
        }
    }
}
