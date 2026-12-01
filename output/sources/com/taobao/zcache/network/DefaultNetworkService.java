package com.taobao.zcache.network;

import com.taobao.zcache.IZCacheNetworkService;
import com.taobao.zcache.NetworkAdaptor;
import com.taobao.zcache.NetworkRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class DefaultNetworkService implements IZCacheNetworkService {
    private static boolean supportNetworkSDK = true;

    @Override // com.taobao.zcache.IZCacheNetworkService
    public NetworkAdaptor sendRequest(NetworkRequest networkRequest) throws Exception {
        return supportNetworkSDK ? new ANetwork(networkRequest) : new StandardNetwork(networkRequest);
    }
}
