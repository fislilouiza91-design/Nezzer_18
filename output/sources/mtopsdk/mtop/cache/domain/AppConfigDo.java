package mtopsdk.mtop.cache.domain;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AppConfigDo implements Serializable {
    public String appConf;
    public long appConfigVersion;

    public AppConfigDo(String str, long j12) {
        this.appConf = str;
        this.appConfigVersion = j12;
    }
}
