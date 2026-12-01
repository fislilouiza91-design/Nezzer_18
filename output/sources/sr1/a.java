package sr1;

import com.taobao.android.tcrash.storage.TbFileManager;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return TbFileManager.lambda$clearOldestFiles$0((File) obj, (File) obj2);
    }
}
