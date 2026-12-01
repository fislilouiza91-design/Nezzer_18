package qd0;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.multi.PBaseLoaderFragment$2;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.bean.UriPathInfo;
import java.util.ArrayList;
import td0.g;
import td0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements rd0.a.InterfaceC0194a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ PBaseLoaderFragment$2 b;
    public final /* synthetic */ FragmentActivity c;
    public final /* synthetic */ String d;

    public b(String str, PBaseLoaderFragment$2 pBaseLoaderFragment$2, FragmentActivity fragmentActivity, String str2, Uri uri) {
        this.a = str;
        this.b = pBaseLoaderFragment$2;
        this.c = fragmentActivity;
        this.d = str2;
    }

    @Override // rd0.a.InterfaceC0194a
    public final void a(int i, Intent intent) throws Throwable {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876360662")) {
            iSurgeon.surgeon$dispatch("-1876360662", new Object[]{this, Integer.valueOf(i), intent});
            return;
        }
        PBaseLoaderFragment$2 pBaseLoaderFragment$2 = this.b;
        if (i != -1 || (str = this.a) == null || str.trim().length() == 0) {
            e.b(pBaseLoaderFragment$2, PickerError.TAKE_PHOTO_FAILED.getCode());
            return;
        }
        MimeType mimeType = MimeType.MP4;
        FragmentActivity fragmentActivity = this.c;
        UriPathInfo uriPathInfoA = td0.e.a(fragmentActivity, str, this.d, mimeType);
        j.a(fragmentActivity, uriPathInfoA.absolutePath);
        ImageItem imageItem = new ImageItem();
        imageItem.path = uriPathInfoA.absolutePath;
        imageItem.setUriPath(uriPathInfoA.uri.toString());
        imageItem.time = System.currentTimeMillis();
        imageItem.mimeType = mimeType.toString();
        imageItem.setVideo(true);
        long jG = td0.e.g(str);
        imageItem.duration = jG;
        imageItem.setDurationFormat(g.c(jG));
        ArrayList<ImageItem> arrayList = new ArrayList<>();
        arrayList.add(imageItem);
        pBaseLoaderFragment$2.onImagePickComplete(arrayList);
    }
}
