package com.taobao.message.ripple.manager;

import androidx.annotation.Nullable;
import com.taobao.message.ripple.segment.MixInbox;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface MixInboxManager {
    @Nullable
    MixInbox getMixInbox(String str);

    @Nullable
    void save(List<MixInbox> list);
}
