package anetwork.channel.unified;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.util.ALog;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.NetworkResponse;
import anetwork.channel.aidl.ParcelableFuture;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.aidl.ParcelableNetworkListener;
import anetwork.channel.aidl.ParcelableRequest;
import anetwork.channel.aidl.RemoteNetwork;
import anetwork.channel.aidl.adapter.ConnectionDelegate;
import anetwork.channel.aidl.adapter.ParcelableFutureResponse;
import anetwork.channel.aidl.adapter.ParcelableNetworkListenerWrapper;
import anetwork.channel.http.NetworkSdkSetting;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class UnifiedNetworkDelegate extends RemoteNetwork.Stub {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int DEGRADABLE = 1;
    public static final int HTTP = 0;
    protected int type = 1;

    public UnifiedNetworkDelegate(Context context) {
        NetworkSdkSetting.init(context);
    }

    public final ParcelableFuture a(anetwork.channel.entity.i iVar, ParcelableNetworkListener parcelableNetworkListener) throws RemoteException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520103234")) {
            return (ParcelableFuture) iSurgeon.surgeon$dispatch("-520103234", new Object[]{this, iVar, parcelableNetworkListener});
        }
        anetwork.channel.entity.g gVar = new anetwork.channel.entity.g();
        gVar.f4312c = null;
        gVar.f4313d = false;
        gVar.f4310a = parcelableNetworkListener;
        gVar.f4314e = iVar;
        gVar.f4315f = new HashSet<>();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = anet.channel.b.f3771i1;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            gVar.f4315f.add("acs.aliexpress.com");
            gVar.f4315f.add("recom-acs.aliexpress.com");
            gVar.f4315f.add("www.aliexpress.com/ssr");
        } else {
            gVar.f4315f.addAll(anet.channel.b.f3771i1);
        }
        gVar.f4316g = new HashSet<>();
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = anet.channel.b.f3774j1;
        if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
            gVar.f4316g.add(-202);
            gVar.f4316g.add(-5004);
            gVar.f4316g.add(-305);
            gVar.f4316g.add(-2003);
            gVar.f4316g.add(-2004);
        } else {
            for (String str : anet.channel.b.f3774j1) {
                try {
                    gVar.f4316g.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException e10) {
                    ALog.d("anet.Repeater", android.taobao.windvane.embed.a.c("Invalid error code in config: ", str), null, e10, new Object[0]);
                }
            }
        }
        ALog.e("anet.Repeater", "initProbeConfig - coreHostList: " + gVar.f4315f + ", nwProbeErrorCode: " + gVar.f4316g, null, new Object[0]);
        if (parcelableNetworkListener != null) {
            try {
                if ((parcelableNetworkListener.getListenerState() & 8) != 0) {
                    gVar.f4313d = true;
                }
            } catch (RemoteException unused) {
            }
        }
        k kVar = new k();
        gVar.f4311b = iVar.f4342m;
        kVar.f4439a = new g(iVar, gVar);
        return new ParcelableFutureResponse(kVar.e());
    }

    @Override // anetwork.channel.aidl.RemoteNetwork
    public ParcelableFuture asyncSend(ParcelableRequest parcelableRequest, ParcelableNetworkListener parcelableNetworkListener) throws RemoteException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894859958")) {
            return (ParcelableFuture) iSurgeon.surgeon$dispatch("1894859958", new Object[]{this, parcelableRequest, parcelableNetworkListener});
        }
        try {
            return a(new anetwork.channel.entity.i(parcelableRequest, this.type, false), parcelableNetworkListener);
        } catch (Exception e10) {
            ALog.d("anet.UnifiedNetworkDelegate", "asyncSend failed", parcelableRequest.seqNo, e10, new Object[0]);
            throw new RemoteException(e10.getMessage());
        }
    }

    @Override // anetwork.channel.aidl.RemoteNetwork
    public Connection getConnection(ParcelableRequest parcelableRequest) throws RemoteException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965245845")) {
            return (Connection) iSurgeon.surgeon$dispatch("-965245845", new Object[]{this, parcelableRequest});
        }
        try {
            anetwork.channel.entity.i iVar = new anetwork.channel.entity.i(parcelableRequest, this.type, true);
            ConnectionDelegate connectionDelegate = new ConnectionDelegate(iVar);
            connectionDelegate.setFuture(a(iVar, new ParcelableNetworkListenerWrapper(connectionDelegate, null, null)));
            return connectionDelegate;
        } catch (Exception e10) {
            ALog.d("anet.UnifiedNetworkDelegate", "asyncSend failed", parcelableRequest.seqNo, e10, new Object[0]);
            throw new RemoteException(e10.getMessage());
        }
    }

    @Override // anetwork.channel.aidl.RemoteNetwork
    public NetworkResponse syncSend(ParcelableRequest parcelableRequest) throws RemoteException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148201441")) {
            return (NetworkResponse) iSurgeon.surgeon$dispatch("1148201441", new Object[]{this, parcelableRequest});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "789705779")) {
            return (NetworkResponse) iSurgeon2.surgeon$dispatch("789705779", new Object[]{this, parcelableRequest});
        }
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            ConnectionDelegate connectionDelegate = (ConnectionDelegate) getConnection(parcelableRequest);
            ParcelableInputStream inputStream = connectionDelegate.getInputStream();
            if (inputStream != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(inputStream.length() > 0 ? inputStream.length() : 1024);
                byte[] bArr = a3.b.a.f21a.a(2048).f14a;
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
                networkResponse.setBytedata(byteArrayOutputStream.toByteArray());
            }
            int statusCode = connectionDelegate.getStatusCode();
            int netErrorCode = connectionDelegate.getNetErrorCode();
            if (statusCode < 0) {
                networkResponse.setBytedata(null);
            } else {
                networkResponse.setConnHeadFields(connectionDelegate.getConnHeadFields());
            }
            networkResponse.setStatusCode(statusCode);
            networkResponse.setNetErrorCode(netErrorCode);
            networkResponse.setStatisticData(connectionDelegate.getStatisticData());
            return networkResponse;
        } catch (RemoteException e10) {
            networkResponse.setStatusCode(-103);
            networkResponse.setNetErrorCode(-103);
            String message = e10.getMessage();
            if (!TextUtils.isEmpty(message)) {
                networkResponse.setDesc(q.b(networkResponse.getDesc(), "|", message));
            }
            return networkResponse;
        } catch (Exception unused) {
            networkResponse.setStatusCode(-201);
            networkResponse.setNetErrorCode(-201);
            return networkResponse;
        }
    }
}
