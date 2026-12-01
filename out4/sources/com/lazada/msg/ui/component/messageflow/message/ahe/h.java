package com.lazada.msg.ui.component.messageflow.message.ahe;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface h {
    void downloadFailed(@NonNull List<AHETemplateItem> list);

    void downloadSuccess(@NonNull List<AHETemplateItem> list);

    boolean startDownloadForResult(@NonNull AHETemplateItem aHETemplateItem);
}
