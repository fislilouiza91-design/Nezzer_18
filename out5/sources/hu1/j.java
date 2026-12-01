package hu1;

import com.uploader.export.IUploaderEnvironment;
import com.uploader.export.UploaderGlobal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j implements IUploaderEnvironment {
    public a a() {
        int environment = getEnvironment();
        if (environment != 1) {
            return environment != 2 ? UploaderGlobal.b.get(0) : UploaderGlobal.d.get(0);
        }
        return UploaderGlobal.c.get(0);
    }

    @Override // com.uploader.export.IUploaderEnvironment
    @Deprecated
    public final String getAppKey() {
        return a().b;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    @Deprecated
    public final String getDomain() {
        return a().c;
    }

    @Override // com.uploader.export.IUploaderEnvironment
    public final int getInstanceType() {
        return 0;
    }
}
