package com.taobao.tao.powermsg.converters;

import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.b;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.base.network.AccsConnection;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.powermsg.model.Report;
import cv1.a;
import io.reactivex.internal.operators.observable.m;
import io.reactivex.internal.operators.observable.r;
import java.util.Collection;
import java.util.List;
import uu1.l;
import uu1.o;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SendConverter4ACCS implements BaseConnection.Converter2Data<List<Package>, AccsConnection.DataPackage> {
    private static final String TAG = "SendConverter4ACCS";

    /* JADX INFO: Access modifiers changed from: private */
    public boolean filterUpDataPackage(List<Package> list, Package<BaseMessage> r9) {
        if (((BaseMessage) r9.msg).type == 6) {
            for (Package r2 : list) {
                M m = r2.msg;
                if (((BaseMessage) m).type == 6 && r2.dataSourceType == r9.dataSourceType) {
                    int i = ((BaseMessage) m).header.subType;
                    M m2 = r9.msg;
                    if (i == ((BaseMessage) m2).header.subType && ((Report) m).body.bizTag.equals(((Report) m2).body.bizTag)) {
                        MsgLog.d(TAG, "drop report msg", ((BaseMessage) r9.msg).header.messageId);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static String key(BaseMessage baseMessage) {
        String strKey = key(baseMessage.routerId, baseMessage.sysCode, baseMessage.bizCode, baseMessage.header.topic);
        if (baseMessage.type != 7) {
            return strKey;
        }
        StringBuilder sbB = v.b(strKey, "id:");
        sbB.append(baseMessage.getID());
        return sbB.toString();
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Data, uu1.p
    public /* bridge */ /* synthetic */ o apply(l lVar) {
        return apply((l<List<Package>>) lVar);
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection.Converter2Data, uu1.p
    public l<AccsConnection.DataPackage> apply(l<List<Package>> lVar) {
        return new r(lVar.k(a.b), new h<List<Package>, Collection<AccsConnection.DataPackage>>() { // from class: com.taobao.tao.powermsg.converters.SendConverter4ACCS.2
            @Override // yu1.h
            public Collection<AccsConnection.DataPackage> apply(List<Package> list) throws Exception {
                MsgLog.i(SendConverter4ACCS.TAG, "con 0", "convert msgs to bytes:", Integer.valueOf(list.size()));
                androidx.collection.a aVar = new androidx.collection.a(5);
                for (Package r1 : list) {
                    String strKey = SendConverter4ACCS.key((BaseMessage) r1.msg);
                    AccsConnection.DataPackage dataPackage = (AccsConnection.DataPackage) aVar.get(strKey);
                    if (dataPackage == null) {
                        M m = r1.msg;
                        dataPackage = new AccsConnection.DataPackage(((BaseMessage) m).routerId, r1.sysCode, ((BaseMessage) m).header.topic);
                        aVar.put(strKey, dataPackage);
                    }
                    if (SendConverter4ACCS.this.filterUpDataPackage(dataPackage.getPackages(), r1)) {
                        dataPackage.add(r1);
                    } else {
                        MsgRouter.getInstance().getCallbackManager().invokeCallback(((BaseMessage) r1.msg).getID(), -3003, null);
                    }
                }
                return aVar.values();
            }
        }).e(new h<Collection<AccsConnection.DataPackage>, l<AccsConnection.DataPackage>>() { // from class: com.taobao.tao.powermsg.converters.SendConverter4ACCS.1
            @Override // yu1.h
            public l<AccsConnection.DataPackage> apply(Collection<AccsConnection.DataPackage> collection) throws Exception {
                Collection<AccsConnection.DataPackage> collection2 = collection;
                io.reactivex.internal.functions.a.b(collection2, "source is null");
                return new m(collection2);
            }
        });
    }

    public static String key(@Nullable String str, int i, int i2, String str2) {
        StringBuilder sbB = b.b(i, "sys:", i2, "biz:", "t:");
        sbB.append(str2);
        String string = sbB.toString();
        return !TextUtils.isEmpty(str) ? i.b("ip:", str, string) : string;
    }
}
