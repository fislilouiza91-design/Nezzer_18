package anet.channel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u implements ServiceConnection {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f4705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f4706b;

    public u(Context context, Intent intent) {
        this.f4705a = intent;
        this.f4706b = context;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Context context = this.f4706b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1568862805")) {
            iSurgeon.surgeon$dispatch("-1568862805", new Object[]{this, componentName, iBinder});
            return;
        }
        ALog.c("awcn.SessionRequest", "onServiceConnected", null, new Object[0]);
        try {
            Messenger messenger = new Messenger(iBinder);
            Message message = new Message();
            message.getData().putParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.f4705a);
            messenger.send(message);
        } catch (Exception e12) {
            ALog.d("awcn.SessionRequest", "onServiceConnected sendMessage error.", null, e12, new Object[0]);
        } finally {
            context.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642015764")) {
            iSurgeon.surgeon$dispatch("1642015764", new Object[]{this, componentName});
        } else {
            ALog.c("awcn.SessionRequest", "onServiceDisconnected", null, new Object[0]);
            this.f4706b.unbindService(this);
        }
    }
}
