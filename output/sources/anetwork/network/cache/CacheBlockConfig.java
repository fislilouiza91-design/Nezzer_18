package anetwork.network.cache;

import aa0.z0;
import androidx.fragment.app.a;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CacheBlockConfig implements Serializable {
    private static final long serialVersionUID = -2567271693706129850L;
    public String blockName;
    public long blockSize;
    public boolean isCompress;
    public boolean isEncrypt;
    public boolean isRemovable;

    public CacheBlockConfig(String str, long j12, boolean z12, boolean z13, boolean z14) {
        this.blockName = str;
        this.blockSize = j12;
        this.isCompress = z12;
        this.isEncrypt = z13;
        this.isRemovable = z14;
    }

    public String toString() {
        StringBuilder sbA = a.a(128, "CacheBlockConfig [blockName=");
        sbA.append(this.blockName);
        sbA.append(", blockSize=");
        sbA.append(this.blockSize);
        sbA.append(", isCompress=");
        sbA.append(this.isCompress);
        sbA.append(", isEncrypt=");
        sbA.append(this.isEncrypt);
        sbA.append(", isRemovable=");
        return z0.c(sbA, "]", this.isRemovable);
    }

    public CacheBlockConfig() {
    }
}
