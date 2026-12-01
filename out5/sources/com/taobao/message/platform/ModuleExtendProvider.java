package com.taobao.message.platform;

import com.taobao.message.msgboxtree.repository.TreeExternalProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ModuleExtendProvider {
    PlatformExternalProvider getPlatformExternalProvider();

    TreeExternalProvider getTreeExternalProvider();
}
