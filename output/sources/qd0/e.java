package qd0;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(int i12, Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223657921")) {
            iSurgeon.surgeon$dispatch("-223657921", new Object[]{activity, Integer.valueOf(i12)});
        } else {
            activity.setResult(i12);
            activity.finish();
        }
    }

    public static void b(OnImagePickCompleteListener onImagePickCompleteListener, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994949363")) {
            iSurgeon.surgeon$dispatch("-994949363", new Object[]{onImagePickCompleteListener, Integer.valueOf(i12)});
        } else if (onImagePickCompleteListener instanceof OnImagePickCompleteListener2) {
            ((OnImagePickCompleteListener2) onImagePickCompleteListener).onPickFailed(PickerError.valueOf(i12));
        }
    }
}
