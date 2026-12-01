package com.taobao.zcache.core;

import androidx.annotation.NonNull;
import com.taobao.application.common.Apm;
import com.taobao.application.common.ApmManager;
import com.taobao.zcache.IZCacheClientListener;
import com.taobao.zcache.IZCacheClientService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class DefaultClientService implements IZCacheClientService {
    @Override // com.taobao.zcache.IZCacheClientService
    public void addClientEventListener(@NonNull final IZCacheClientListener iZCacheClientListener) {
        try {
            ApmManager.addApmEventListener(new Apm.OnApmEventListener() { // from class: com.taobao.zcache.core.DefaultClientService.1
                public void onEvent(int i) {
                    if (i != 1) {
                        if (i == 2) {
                            iZCacheClientListener.clientActivated();
                            return;
                        } else if (i != 50) {
                            return;
                        }
                    }
                    iZCacheClientListener.clientDeactivated();
                }
            });
        } catch (NoClassDefFoundError unused) {
        }
    }
}
