package rr1;

import com.taobao.android.tcrash.launch.UcOtherFileFilter;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return UcOtherFileFilter.lambda$filter$0(file);
    }
}
