package ep;

import android.text.TextUtils;
import com.alibaba.ut.abtest.internal.ABContext;
import com.alibaba.ut.abtest.internal.util.LogUtils;
import com.facebook.m;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.Downloader;
import com.taobao.downloader.request.DownloadRequest;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f52331b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f52332a;

    public static synchronized a c() {
        try {
            if (f52331b == null) {
                a aVar = new a();
                StringBuilder sb2 = new StringBuilder();
                String str = File.separator;
                sb2.append(str);
                sb2.append("UTABTest");
                sb2.append(str);
                sb2.append("Experiment");
                aVar.f52332a = sb2.toString();
                f52331b = aVar;
                Configuration.logDebugEnabled = ABContext.getInstance().isDebugMode();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f52331b;
    }

    public final int a(long j12, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        LogUtils.logDAndReport("Downloader", m.c("开始下载实验数据文件, URL=", str, "，MD5=", str2));
        String absolutePath = b().getAbsolutePath();
        b bVar = new b();
        bVar.f52333a = Charset.forName("UTF-8");
        bVar.f52334b = j12;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(absolutePath)) {
            return -1;
        }
        DownloadRequest downloadRequest = new DownloadRequest();
        downloadRequest.downloadList = new ArrayList();
        Item item = new Item();
        item.url = str;
        item.md5 = str2;
        item.name = null;
        downloadRequest.downloadList.add(item);
        Param param = new Param();
        param.fileStorePath = absolutePath;
        param.downloadStrategy = 0;
        param.network = 7;
        param.bizId = "UTABTest";
        downloadRequest.downloadParam = param;
        param.notificationUI = false;
        return Downloader.getInstance().download(downloadRequest, bVar);
    }

    public final File b() {
        return new File(ABContext.getInstance().getContext().getFilesDir() + this.f52332a);
    }
}
