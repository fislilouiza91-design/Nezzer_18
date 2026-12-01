package com.taobao.message.ripple.channel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.ripple.constant.ChannelConstants;
import com.taobao.message.sync.MessageSyncFacade;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-865959295")) {
            iSurgeon.surgeon$dispatch("-865959295", new Object[]{this, context, intent});
        } else if (ChannelConstants.MESSAGE_SYNC_RECEIVER_ACTION.equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra(ChannelConstants.SYNC_DATA_INTENT_KEY);
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            MessageSyncFacade.getInstance().sync(stringExtra);
        }
    }
}
