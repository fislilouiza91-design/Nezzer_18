package hu1;

import com.uploader.export.IUploaderEnvironment;
import com.uploader.export.UploaderGlobal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j implements IUploaderEnvironment {
    public a a() {
        int environment = getEnvironment();
        if (environment != 1) {
            return environment != 2 ? UploaderGlobal.f50330b.get(0) : UploaderGlobal.f50332d.get(0);
        }
        return UploaderGlobal.f50331c.get(0);
    }

    @Override // com.uploader.export.IUploaderEnvironment
    @Deprecated
    public final String getAppKey() {
        return a().f55300b;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    @Deprecated
    public final String getDomain() {
        return a().f55301c;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final int getInstanceType() {
        return 0;
    }
}
