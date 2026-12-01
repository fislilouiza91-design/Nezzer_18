package id0;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.e;
import com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$1;
import com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$2;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import java.util.ArrayList;
import java.util.Set;
import od0.c;
import od0.g;
import td0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;

    public static void a(ArrayList<ImageItem> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147079518")) {
            iSurgeon.surgeon$dispatch("1147079518", new Object[]{arrayList});
            return;
        }
        Activity activityC = e.c();
        if (activityC == null || arrayList == null || arrayList.size() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("pickerResult", arrayList);
        activityC.setResult(1433, intent);
        activityC.finish();
        e.b();
    }

    public static int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592089408")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1592089408", new Object[0])).intValue();
        }
        return -65536;
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076439480")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1076439480", new Object[0])).booleanValue();
        }
        return false;
    }

    public static void d(MultiImagePreviewActivity multiImagePreviewActivity, ImageSet imageSet, Set set, MultiImagePreviewActivity multiImagePreviewActivity2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850013152")) {
            iSurgeon.surgeon$dispatch("-1850013152", new Object[]{multiImagePreviewActivity, imageSet, set, multiImagePreviewActivity2});
        } else if (i.e(multiImagePreviewActivity)) {
            c.i(multiImagePreviewActivity, imageSet).m(set).k(multiImagePreviewActivity2);
        }
    }

    public static void e(FragmentActivity fragmentActivity, ImageSet imageSet, Set set, com.aliexpress.component.photopickerv2.activity.multi.c.e eVar, com.aliexpress.component.photopickerv2.activity.multi.c.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760798342")) {
            iSurgeon.surgeon$dispatch("1760798342", new Object[]{fragmentActivity, imageSet, set, 40, eVar, fVar});
        } else if (i.e(fragmentActivity)) {
            c cVarL = c.i(fragmentActivity, imageSet).m(set).l();
            cVarL.n(eVar);
            cVarL.k(fVar);
        }
    }

    public static void f(FragmentActivity fragmentActivity, Set set, com.aliexpress.component.photopickerv2.activity.multi.c.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011394946")) {
            iSurgeon.surgeon$dispatch("2011394946", new Object[]{fragmentActivity, set, dVar});
        } else if (i.e(fragmentActivity)) {
            g.d(fragmentActivity).g(set).f(dVar);
        }
    }

    public static void g(FragmentActivity fragmentActivity, PBaseLoaderFragment$1 pBaseLoaderFragment$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993779390")) {
            iSurgeon.surgeon$dispatch("-1993779390", new Object[]{fragmentActivity, null, Boolean.TRUE, pBaseLoaderFragment$1});
            return;
        }
        qd0.c.a(fragmentActivity, "Img_" + System.currentTimeMillis(), pBaseLoaderFragment$1);
    }

    public static void h(FragmentActivity fragmentActivity, long j, PBaseLoaderFragment$2 pBaseLoaderFragment$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47420659")) {
            iSurgeon.surgeon$dispatch("47420659", new Object[]{fragmentActivity, null, Long.valueOf(j), Boolean.TRUE, pBaseLoaderFragment$2});
            return;
        }
        qd0.c.b(fragmentActivity, "Video_" + System.currentTimeMillis(), j, pBaseLoaderFragment$2);
    }

    public static nd0.a i(IPickerPresenter iPickerPresenter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983086240")) {
            return (nd0.a) iSurgeon.surgeon$dispatch("-1983086240", new Object[]{iPickerPresenter});
        }
        nd0.a aVar = new nd0.a();
        aVar.b = iPickerPresenter;
        aVar.a = new MultiSelectConfig();
        return aVar;
    }
}
