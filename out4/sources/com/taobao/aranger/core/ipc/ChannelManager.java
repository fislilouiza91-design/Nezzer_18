package com.taobao.aranger.core.ipc;

import android.net.Uri;
import android.os.IBinder;
import com.taobao.aranger.core.ipc.channel.BaseClientChannel;
import com.taobao.aranger.core.ipc.channel.BaseRemoteChannel;
import com.taobao.aranger.core.ipc.channel.DefaultClientChannel;
import com.taobao.aranger.core.ipc.channel.MixRemoteChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ChannelManager {
    private static final HashMap<Uri, BaseRemoteChannel> sRemoteChannelMap = new HashMap<>();
    private static final HashMap<IBinder, BaseClientChannel> sClientChannelMap = new HashMap<>();

    public static synchronized BaseClientChannel getClientChannel(IBinder iBinder) {
        BaseClientChannel defaultClientChannel;
        HashMap<IBinder, BaseClientChannel> map = sClientChannelMap;
        defaultClientChannel = map.get(iBinder);
        if (defaultClientChannel == null) {
            defaultClientChannel = new DefaultClientChannel(iBinder);
            map.put(iBinder, defaultClientChannel);
        }
        return defaultClientChannel;
    }

    public static synchronized BaseRemoteChannel getRemoteChannel(Uri uri) {
        BaseRemoteChannel mixRemoteChannel;
        HashMap<Uri, BaseRemoteChannel> map = sRemoteChannelMap;
        mixRemoteChannel = map.get(uri);
        if (mixRemoteChannel == null) {
            mixRemoteChannel = new MixRemoteChannel(uri);
            map.put(uri, mixRemoteChannel);
        }
        return mixRemoteChannel;
    }
}
