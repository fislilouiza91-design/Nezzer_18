package od0;

import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements rd0.a.InterfaceC0889a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OnImagePickCompleteListener f64181a;

    public static j b(OnImagePickCompleteListener onImagePickCompleteListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132144286")) {
            return (j) iSurgeon.surgeon$dispatch("1132144286", new Object[]{onImagePickCompleteListener});
        }
        j jVar = new j();
        jVar.f64181a = onImagePickCompleteListener;
        return jVar;
    }

    @Override // rd0.a.InterfaceC0889a
    public final void a(int i12, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472470565")) {
            iSurgeon.surgeon$dispatch("-1472470565", new Object[]{this, Integer.valueOf(i12), intent});
            return;
        }
        OnImagePickCompleteListener onImagePickCompleteListener = this.f64181a;
        if (onImagePickCompleteListener != null && i12 == 1433 && intent.hasExtra("pickerResult")) {
            onImagePickCompleteListener.onImagePickComplete((ArrayList) intent.getSerializableExtra("pickerResult"));
        } else if (onImagePickCompleteListener instanceof OnImagePickCompleteListener2) {
            if (i12 == 0) {
                i12 = PickerError.CANCEL.getCode();
            }
            ((OnImagePickCompleteListener2) onImagePickCompleteListener).onPickFailed(PickerError.valueOf(i12));
        }
    }
}
