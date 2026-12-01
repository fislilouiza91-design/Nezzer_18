package qd0;

import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$1;
import com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$2;
import com.aliexpress.component.photopickerv2.utils.PickerFileProvider;
import java.io.File;
import td0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(FragmentActivity fragmentActivity, String str, PBaseLoaderFragment$1 pBaseLoaderFragment$1) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1519271680")) {
            iSurgeon.surgeon$dispatch("-1519271680", new Object[]{fragmentActivity, str, Boolean.TRUE, pBaseLoaderFragment$1});
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(td0.e.j(fragmentActivity).getAbsolutePath());
        String strA = b.b.a(File.separator, str, ".jpg", sb);
        if (i.d(fragmentActivity)) {
            Uri uriForFile = PickerFileProvider.getUriForFile(fragmentActivity, new File(strA));
            rd0.a aVarA = rd0.a.a(fragmentActivity);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1860206340")) {
                intent = (Intent) iSurgeon2.surgeon$dispatch("-1860206340", new Object[]{fragmentActivity, uriForFile});
            } else {
                intent = new Intent("android.media.action.IMAGE_CAPTURE");
                if (Environment.getExternalStorageState().equals("mounted")) {
                    intent.putExtra("output", uriForFile);
                    intent.addFlags(2);
                }
            }
            aVarA.b(intent, new a(strA, pBaseLoaderFragment$1, fragmentActivity, str, uriForFile));
        }
    }

    public static void b(FragmentActivity fragmentActivity, String str, long j, PBaseLoaderFragment$2 pBaseLoaderFragment$2) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872257781")) {
            iSurgeon.surgeon$dispatch("1872257781", new Object[]{fragmentActivity, str, Long.valueOf(j), Boolean.TRUE, pBaseLoaderFragment$2});
            return;
        }
        if (i.d(fragmentActivity)) {
            StringBuilder sb = new StringBuilder();
            sb.append(td0.e.j(fragmentActivity).getAbsolutePath());
            String strA = b.b.a(File.separator, str, ".mp4", sb);
            Uri uriForFile = PickerFileProvider.getUriForFile(fragmentActivity, new File(strA));
            rd0.a aVarA = rd0.a.a(fragmentActivity);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-309176241")) {
                intent = (Intent) iSurgeon2.surgeon$dispatch("-309176241", new Object[]{fragmentActivity, uriForFile, Long.valueOf(j)});
            } else {
                intent = new Intent("android.media.action.VIDEO_CAPTURE");
                if (Environment.getExternalStorageState().equals("mounted")) {
                    intent.putExtra("output", uriForFile);
                    if (j > 1) {
                        intent.putExtra("android.intent.extra.durationLimit", j / 1000);
                    }
                    intent.addFlags(2);
                }
            }
            aVarA.b(intent, new b(strA, pBaseLoaderFragment$2, fragmentActivity, str, uriForFile));
        }
    }
}
