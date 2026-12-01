package anet.channel.statist;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Retention(RetentionPolicy.CLASS)
public @interface AmdcStrategyExpire {
    public static final int FILE_EXPIRE = 2;
    public static final int NOT_EXPIRE = 0;
    public static final int TTL_EXPIRE = 1;
}
