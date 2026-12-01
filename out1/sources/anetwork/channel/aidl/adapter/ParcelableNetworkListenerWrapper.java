package anetwork.channel.aidl.adapter;

import android.os.Handler;
import android.os.RemoteException;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.aidl.DefaultProgressEvent;
import anetwork.channel.aidl.ParcelableHeader;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.aidl.ParcelableNetworkListener;
import anetwork.channel.e;
import anetwork.channel.f;
import anetwork.channel.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ParcelableNetworkListenerWrapper extends ParcelableNetworkListener.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f4269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f4270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte f4272d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ byte f4273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f4274b;

        public a(byte b10, Object obj) {
            this.f4273a = b10;
            this.f4274b = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ParcelableNetworkListenerWrapper.this.b(this.f4274b, this.f4273a);
        }
    }

    public ParcelableNetworkListenerWrapper(i iVar, Handler handler, Object obj) {
        this.f4272d = (byte) 0;
        this.f4269a = iVar;
        if (iVar != null) {
            if (anetwork.channel.c.class.isAssignableFrom(iVar.getClass())) {
                this.f4272d = (byte) 1;
            }
            if (e.class.isAssignableFrom(iVar.getClass())) {
                this.f4272d = (byte) (this.f4272d | 2);
            }
            if (f.class.isAssignableFrom(iVar.getClass())) {
                this.f4272d = (byte) (this.f4272d | 4);
            }
            if (anetwork.channel.d.class.isAssignableFrom(iVar.getClass())) {
                this.f4272d = (byte) (this.f4272d | 8);
            }
        }
        this.f4270b = handler;
        this.f4271c = obj;
    }

    public final void a(Object obj, byte b10) {
        Handler handler = this.f4270b;
        if (handler == null) {
            b(obj, b10);
        } else {
            handler.post(new a(b10, obj));
        }
    }

    public final void b(Object obj, byte b10) {
        try {
            if (b10 == 4) {
                ParcelableHeader parcelableHeader = (ParcelableHeader) obj;
                ((f) this.f4269a).onResponseCode(parcelableHeader.getResponseCode(), parcelableHeader.getHeader(), this.f4271c);
                ALog.c("anet.ParcelableNetworkListenerWrapper", "[onResponseCode]" + parcelableHeader, null, new Object[0]);
                return;
            }
            if (b10 == 2) {
                DefaultProgressEvent defaultProgressEvent = (DefaultProgressEvent) obj;
                if (defaultProgressEvent != null) {
                    defaultProgressEvent.setContext(this.f4271c);
                }
                ((e) this.f4269a).onDataReceived(defaultProgressEvent, this.f4271c);
                ALog.c("anet.ParcelableNetworkListenerWrapper", "[onDataReceived]" + defaultProgressEvent, null, new Object[0]);
                return;
            }
            if (b10 != 1) {
                if (b10 == 8) {
                    ((anetwork.channel.d) this.f4269a).onInputStreamGet((ParcelableInputStream) obj, this.f4271c);
                    ALog.c("anet.ParcelableNetworkListenerWrapper", "[onInputStreamReceived]", null, new Object[0]);
                    return;
                }
                return;
            }
            DefaultFinishEvent defaultFinishEvent = (DefaultFinishEvent) obj;
            if (defaultFinishEvent != null) {
                defaultFinishEvent.setContext(this.f4271c);
            }
            ((anetwork.channel.c) this.f4269a).onFinished(defaultFinishEvent, this.f4271c);
            ALog.c("anet.ParcelableNetworkListenerWrapper", "[onFinished]" + defaultFinishEvent, null, new Object[0]);
        } catch (Exception unused) {
            ALog.e("anet.ParcelableNetworkListenerWrapper", "dispatchCallback error", null, new Object[0]);
        }
    }

    public i getListener() {
        return this.f4269a;
    }

    @Override // anetwork.channel.aidl.ParcelableNetworkListener
    public byte getListenerState() throws RemoteException {
        return this.f4272d;
    }

    @Override // anetwork.channel.aidl.ParcelableNetworkListener
    public void onDataReceived(DefaultProgressEvent defaultProgressEvent) throws RemoteException {
        if ((this.f4272d & 2) != 0) {
            a(defaultProgressEvent, (byte) 2);
        }
    }

    @Override // anetwork.channel.aidl.ParcelableNetworkListener
    public void onFinished(DefaultFinishEvent defaultFinishEvent) throws RemoteException {
        if ((this.f4272d & 1) != 0) {
            a(defaultFinishEvent, (byte) 1);
        }
        this.f4269a = null;
        this.f4271c = null;
        this.f4270b = null;
    }

    @Override // anetwork.channel.aidl.ParcelableNetworkListener
    public void onInputStreamGet(ParcelableInputStream parcelableInputStream) throws RemoteException {
        if ((this.f4272d & 8) != 0) {
            a(parcelableInputStream, (byte) 8);
        }
    }

    @Override // anetwork.channel.aidl.ParcelableNetworkListener
    public boolean onResponseCode(int i10, ParcelableHeader parcelableHeader) throws RemoteException {
        if ((this.f4272d & 4) == 0) {
            return false;
        }
        a(parcelableHeader, (byte) 4);
        return false;
    }
}
