package com.aliexpress.component.photopickerv2.activity;

import android.os.Bundle;
import android.taobao.windvane.extra.uc.v;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import com.aliexpress.framework.base.AEBasicActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhotoPickerHomeActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onAttachFragment(Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140776505")) {
            iSurgeon.surgeon$dispatch("-2140776505", new Object[]{this, fragment});
        } else if (fragment instanceof PhotoPickerHomeFragment) {
            ((PhotoPickerHomeFragment) fragment).G2(new OnImagePickCompleteListener2() { // from class: com.aliexpress.component.photopickerv2.activity.PhotoPickerHomeActivity.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
                public void onImagePickComplete(ArrayList<ImageItem> arrayList) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "762872524")) {
                        iSurgeon2.surgeon$dispatch("762872524", new Object[]{this, arrayList});
                        return;
                    }
                    String string = InitSecurityBridge.BLANK_STRING;
                    for (ImageItem imageItem : arrayList) {
                        StringBuilder sbB = v.b(string, "   ");
                        sbB.append(imageItem.path);
                        string = sbB.toString();
                    }
                    Toast.makeText(PhotoPickerHomeActivity.this.getHostActivity(), string, 0).show();
                }

                @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2
                public void onPickFailed(PickerError pickerError) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2112373671")) {
                        iSurgeon2.surgeon$dispatch("-2112373671", new Object[]{this, pickerError});
                    }
                }
            });
        }
    }

    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567365292")) {
            iSurgeon.surgeon$dispatch("1567365292", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131560465);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "884084573")) {
            iSurgeon2.surgeon$dispatch("884084573", new Object[]{this});
            return;
        }
        PhotoPickerHomeFragment photoPickerHomeFragmentB = getSupportFragmentManager().B("PhotoPickerHomeFragment");
        if (photoPickerHomeFragmentB == null) {
            photoPickerHomeFragmentB = new PhotoPickerHomeFragment();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
        bVar.j(2131365415, photoPickerHomeFragmentB, "PhotoPickerHomeFragment");
        bVar.o(false);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
