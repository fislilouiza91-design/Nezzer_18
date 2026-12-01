package od0;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.component.photopickerv2.bean.MimeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends k2.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Uri f64168t = MediaStore.Files.getContentUri("external");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f64169u = {"_id", "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};

    public static k2.b o(Context context, ImageSet imageSet, Set<MimeType> set) {
        String[] strArr;
        String str;
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1799259388")) {
            return (k2.b) iSurgeon.surgeon$dispatch("-1799259388", new Object[]{context, imageSet, set});
        }
        ArrayList<String> mimeTypeList = MimeType.getMimeTypeList(set);
        String strB = "";
        if (imageSet.isAllMedia() || imageSet.isAllVideo()) {
            strArr = new String[mimeTypeList.size()];
            str = "";
            i12 = 0;
        } else {
            String[] strArr2 = new String[mimeTypeList.size() + 1];
            strArr2[0] = imageSet.id;
            str = " bucket_id=? AND ";
            strArr = strArr2;
            i12 = 1;
        }
        Iterator<String> it = mimeTypeList.iterator();
        while (it.hasNext()) {
            strArr[i12] = it.next();
            strB = "mime_type =? OR ".concat(strB);
            i12++;
        }
        if (strB.endsWith(" OR ")) {
            strB = anet.channel.session.h.b(4, 0, strB);
        }
        return new f(context, f64168t, f64169u, str + "(media_type=1 OR media_type=3) AND _size>0 AND (" + strB + ")", strArr, "date_modified DESC");
    }

    @Override // k2.c
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480454569")) {
            iSurgeon.surgeon$dispatch("1480454569", new Object[]{this});
        }
    }
}
