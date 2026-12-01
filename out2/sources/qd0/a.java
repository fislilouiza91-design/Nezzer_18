package qd0;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$1;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.bean.UriPathInfo;
import java.util.ArrayList;
import td0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements rd0.a.InterfaceC0194a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ PBaseLoaderFragment$1 b;
    public final /* synthetic */ FragmentActivity c;
    public final /* synthetic */ String d;

    public a(String str, PBaseLoaderFragment$1 pBaseLoaderFragment$1, FragmentActivity fragmentActivity, String str2, Uri uri) {
        this.a = str;
        this.b = pBaseLoaderFragment$1;
        this.c = fragmentActivity;
        this.d = str2;
    }

    @Override // rd0.a.InterfaceC0194a
    public final void a(int i, Intent intent) throws Throwable {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447667177")) {
            iSurgeon.surgeon$dispatch("447667177", new Object[]{this, Integer.valueOf(i), intent});
            return;
        }
        PBaseLoaderFragment$1 pBaseLoaderFragment$1 = this.b;
        if (i != -1 || (str = this.a) == null || str.trim().length() == 0) {
            e.b(pBaseLoaderFragment$1, PickerError.TAKE_PHOTO_FAILED.getCode());
            return;
        }
        MimeType mimeType = MimeType.JPEG;
        FragmentActivity fragmentActivity = this.c;
        UriPathInfo uriPathInfoA = td0.e.a(fragmentActivity, str, this.d, mimeType);
        j.a(fragmentActivity, uriPathInfoA.absolutePath);
        ImageItem imageItem = new ImageItem();
        imageItem.path = uriPathInfoA.absolutePath;
        imageItem.mimeType = mimeType.toString();
        imageItem.setUriPath(uriPathInfoA.uri.toString());
        imageItem.time = System.currentTimeMillis();
        int[] iArrF = td0.e.f(str);
        imageItem.width = iArrF[0];
        imageItem.height = iArrF[1];
        imageItem.mimeType = mimeType.toString();
        ArrayList<ImageItem> arrayList = new ArrayList<>();
        arrayList.add(imageItem);
        pBaseLoaderFragment$1.onImagePickComplete(arrayList);
    }
}
