package com.taobao.tao.messagekit.base.network;

import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.core.Contants.ResultCode;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.Command;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.model.PausableBuffer;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import io.reactivex.internal.functions.Functions;
import io.reactivex.subjects.PublishSubject;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import uu1.l;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class AccsConnection extends BaseConnection<DataPackage, byte[]> {
    public static final int DATA_PACKAGE_MAX = 10240;
    protected static final String TAG = "AccsConnection";
    private PublishSubject<Package> subject = new PublishSubject<>();
    private PausableBuffer<Package> sender = new PausableBuffer<>();
    private g<List<Package>> mNext = new g<List<Package>>() { // from class: com.taobao.tao.messagekit.base.network.AccsConnection.1
        @Override // yu1.g
        public void accept(List<Package> list) throws Exception {
            if (list == null || list.size() <= 0 || AccsConnection.this.getConverter2Data() == null) {
                return;
            }
            l.f(list).b(AccsConnection.this.getConverter2Data()).i(new g<DataPackage>() { // from class: com.taobao.tao.messagekit.base.network.AccsConnection.1.1
                @Override // yu1.g
                public void accept(DataPackage dataPackage) throws Exception {
                    char c;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList<DataPackage> arrayList = new ArrayList(2);
                    char c2 = 0;
                    int i = 1;
                    MsgLog.d(AccsConnection.TAG, dataPackage.dataId, "send ALL msgs:", Integer.valueOf(dataPackage.getPackages().size()));
                    int size = 0;
                    int i2 = 0;
                    while (i2 < dataPackage.getPackages().size()) {
                        Package r13 = dataPackage.getPackages().get(i2);
                        r13.packTime = System.currentTimeMillis();
                        byte[] protocol = r13.msg.toProtocol();
                        try {
                            if (arrayList.size() > size) {
                                c = 4;
                                if (((DataPackage) arrayList.get(size)).getStream().size() + protocol.length >= 10240) {
                                }
                                int i3 = size;
                                ((DataPackage) arrayList.get(i3)).getStream().write(protocol);
                                r13.dataId = ((DataPackage) arrayList.get(i3)).dataId;
                                MsgRouter.getInstance().getResponseManager().record(r13.dataId, r13);
                                r13.packTime = System.currentTimeMillis() - r13.packTime;
                                r13.netTime = jCurrentTimeMillis;
                                i2++;
                                size = i3;
                                c2 = 0;
                                i = 1;
                            } else {
                                c = 4;
                            }
                            ((DataPackage) arrayList.get(i3)).getStream().write(protocol);
                        } catch (IOException e) {
                            Object[] objArr = new Object[i];
                            objArr[c2] = "protocol packet error";
                            MsgLog.e(AccsConnection.TAG, e, objArr);
                            MsgRouter.getInstance().getCallbackManager().invokeCallback(r13.msg.getID(), -3005, null);
                            e.printStackTrace();
                        }
                        arrayList.add(new DataPackage(dataPackage.ip, dataPackage.sys, dataPackage.topic));
                        size = arrayList.size() - i;
                        ((DataPackage) arrayList.get(size)).add(r13);
                        String str = dataPackage.dataId;
                        Integer numValueOf = Integer.valueOf(size);
                        String str2 = ((DataPackage) arrayList.get(size)).dataId;
                        Object[] objArr2 = new Object[5];
                        objArr2[c2] = str;
                        objArr2[i] = "package divided ";
                        objArr2[2] = numValueOf;
                        objArr2[3] = "to";
                        objArr2[c] = str2;
                        MsgLog.i(AccsConnection.TAG, objArr2);
                        int i4 = size;
                        r13.dataId = ((DataPackage) arrayList.get(i4)).dataId;
                        MsgRouter.getInstance().getResponseManager().record(r13.dataId, r13);
                        r13.packTime = System.currentTimeMillis() - r13.packTime;
                        r13.netTime = jCurrentTimeMillis;
                        i2++;
                        size = i4;
                        c2 = 0;
                        i = 1;
                    }
                    for (DataPackage dataPackage2 : arrayList) {
                        AccsConnection.this.sendData(dataPackage2);
                        MsgLog.i(AccsConnection.TAG, dataPackage2.dataId, "send data:", Integer.valueOf(dataPackage2.getStream().size()), "to:", dataPackage2.getTarget());
                    }
                }
            }, Functions.e, Functions.c);
        }
    };

    public static class DataPackage {
        public String host;
        public String ip;
        public String serviceId;
        public int sys;
        public String topic;
        public String dataId = "";
        List<Package> packages = new ArrayList();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();

        public DataPackage(@Nullable String str, int i, String str2) {
            this.ip = "";
            this.topic = "";
            this.serviceId = "";
            this.host = "";
            this.ip = str;
            this.sys = i;
            this.topic = str2;
            String str3 = MsgEnvironment.serviceMap.get(Integer.valueOf(i));
            if (str3 != null) {
                this.serviceId = str3;
            } else if (MsgEnvironment.isDebug()) {
                throw new Error(androidx.core.os.l.c(i, "serviceId ", " not set"));
            }
            this.host = MsgEnvironment.info.returnHost();
        }

        public void add(Package r3) {
            if (this.packages.size() < 1) {
                this.dataId = r3.msg.getID();
            }
            this.packages.add(r3);
        }

        public byte[] getBytes() {
            return this.stream.toByteArray();
        }

        public List<Package> getPackages() {
            return this.packages;
        }

        public ByteArrayOutputStream getStream() {
            return this.stream;
        }

        public String getTarget() {
            String str = "";
            if (!TextUtils.isEmpty(this.ip)) {
                str = "" + this.ip;
            }
            if (TextUtils.isEmpty(this.topic)) {
                return str;
            }
            StringBuilder sbB = v.b(str, ":T_");
            sbB.append(this.topic);
            return sbB.toString();
        }
    }

    public AccsConnection() {
        this.type = 0;
        this.sender.from(this.subject).buffer(100L).subscribe(this.mNext);
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection
    public void onConnectChanged(int i, @Nullable Map<String, String> map) {
        Command commandCreate = Command.create(1);
        HeaderV1.Header header = commandCreate.header;
        header.statusCode = i;
        header.subType = MsgSubType.connectState;
        commandCreate.body.ext = new HashMap();
        if (map != null) {
            commandCreate.body.ext.putAll(map);
        }
        commandCreate.body.ext.put(BaseConnection.CONNECTION_TYPE, "" + this.type);
        MsgLog.e(TAG, Integer.valueOf(this.type), Integer.valueOf(i), "code:", commandCreate.body.ext.get(BaseConnection.CONNECTION_CODE));
        l.f(new Package(commandCreate)).subscribe(MsgRouter.getInstance().getControlStream());
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection
    public void send(Package r2) {
        this.subject.onNext(r2);
    }

    public abstract void sendData(DataPackage dataPackage);

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection
    public int transCode(int i, String str) {
        if (i == -13 || i == -11) {
            return -3004;
        }
        if (i == -9) {
            return -3001;
        }
        if (i != 200) {
            return 2000;
        }
        return ResultCode.RESPONSE_SUCCESS;
    }
}
