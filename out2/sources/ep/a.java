package ep;

import android.text.TextUtils;
import com.alibaba.ut.abtest.internal.ABContext;
import com.alibaba.ut.abtest.internal.util.LogUtils;
import com.aliexpress.app.init.tasks.InitUTAB;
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
    public static a b;
    public String a;

    public static synchronized a c() {
        try {
            if (b == null) {
                a aVar = new a();
                StringBuilder sb = new StringBuilder();
                String str = File.separator;
                sb.append(str);
                sb.append(InitUTAB.TAG);
                sb.append(str);
                sb.append("Experiment");
                aVar.a = sb.toString();
                b = aVar;
                Configuration.logDebugEnabled = ABContext.getInstance().isDebugMode();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public final int a(long j, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        LogUtils.logDAndReport("Downloader", m.c("开始下载实验数据文件, URL=", str, "，MD5=", str2));
        String absolutePath = b().getAbsolutePath();
        b bVar = new b();
        bVar.a = Charset.forName("UTF-8");
        bVar.b = j;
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
        param.bizId = InitUTAB.TAG;
        downloadRequest.downloadParam = param;
        param.notificationUI = false;
        return Downloader.getInstance().download(downloadRequest, bVar);
    }

    public final File b() {
        return new File(ABContext.getInstance().getContext().getFilesDir() + this.a);
    }
}
