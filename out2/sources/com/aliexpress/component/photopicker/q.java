package com.aliexpress.component.photopicker;

import android.os.Handler;
import android.widget.RelativeLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.widget.CameraView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q implements CameraView.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TakePhotoFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1278338660")) {
                iSurgeon.surgeon$dispatch("1278338660", new Object[]{this});
                return;
            }
            q qVar = q.this;
            if (qVar.a.H.getVisibility() == 0) {
                qVar.a.H.setVisibility(8);
            }
        }
    }

    public q(TakePhotoFragment takePhotoFragment) {
        this.a = takePhotoFragment;
    }

    public final void a(int i, int i2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386400388")) {
            iSurgeon.surgeon$dispatch("-1386400388", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        TakePhotoFragment takePhotoFragment = this.a;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) takePhotoFragment.H.getLayoutParams();
        layoutParams.leftMargin = i - (takePhotoFragment.H.getWidth() / 2);
        layoutParams.topMargin = i2 - (takePhotoFragment.H.getHeight() / 2);
        takePhotoFragment.H.setLayoutParams(layoutParams);
        takePhotoFragment.H.setImageResource(2131231674);
        takePhotoFragment.D = false;
        new Handler().postDelayed(new a(), 2000L);
    }
}
