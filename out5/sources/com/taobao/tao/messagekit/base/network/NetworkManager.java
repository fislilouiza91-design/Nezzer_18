package com.taobao.tao.messagekit.base.network;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.l;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import java.util.List;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkManager implements g<Package> {
    private static final String TAG = "NetworkManager";
    private static SparseArray<BaseConnection> connections = new SparseArray<>();

    public static void bind(@NonNull BaseConnection baseConnection) {
        connections.put(baseConnection.type(), baseConnection);
    }

    @Nullable
    public static BaseConnection getConnection(int i) {
        BaseConnection baseConnection = connections.get(i);
        if (MsgEnvironment.isDebug() && baseConnection == null) {
            throw new Error(l.c(i, "connection ", " not bind"));
        }
        return baseConnection;
    }

    public static <T> void setConverter2Data(int i, @NonNull BaseConnection.Converter2Data<List<Package>, T> converter2Data) {
        BaseConnection connection = getConnection(i);
        if (connection != null) {
            connection.setConverter2Data(converter2Data);
        }
    }

    public static <R> void setConverter2Msg(int i, @NonNull BaseConnection.Converter2Msg<BaseConnection.Received<R>, List<Package>> converter2Msg) {
        BaseConnection connection = getConnection(i);
        if (connection != null) {
            connection.setConverter2Msg(converter2Msg);
        }
    }

    @Override // yu1.g
    public void accept(Package r7) throws Exception {
        BaseConnection connection = getConnection(r7.connectionType);
        MsgLog.i(TAG, "UpStream >", Integer.valueOf(r7.connectionType));
        MsgLog.d(TAG, r7);
        if (connection != null) {
            connection.send(r7);
        } else {
            MsgLog.e(TAG, "Connection", Integer.valueOf(r7.connectionType), "not found");
        }
    }
}
