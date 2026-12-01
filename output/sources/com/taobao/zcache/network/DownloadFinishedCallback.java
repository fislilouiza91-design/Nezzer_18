package com.taobao.zcache.network;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.Error;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface DownloadFinishedCallback {
    void onDownloadFinished(int i12, long j12, Map<String, String> map, Error error, @Nullable byte[] bArr);
}
