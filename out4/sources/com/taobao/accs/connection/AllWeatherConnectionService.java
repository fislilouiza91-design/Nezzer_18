package com.taobao.accs.connection;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.b;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsIPCProvider;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.InAppConnection;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.ForeBackManager;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.analysis.StageType;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.utils.IPCUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AllWeatherConnectionService extends ConnectionService {
    private static final String TAG = "AllWeatherConnectionService";
    protected static final ConnectionLock connLock = new ConnectionLock();
    private String mConfigTag;
    private Context mContext = GlobalClientInfo.getContext();
    private Boolean lastAllowed = null;
    private volatile boolean isDownGradle = false;
    private boolean isBackScheduled = false;

    public static class ConnectionLock {
        static final String LOCK_FILE_NAME = "aw_con.lock";
        private long lastModified = -1;
        private String lastValue;

        /* JADX WARN: Code duplicated, block: B:92:0x012f A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        private String getOrSetProcessByLock(int i, String str) throws IOException {
            RandomAccessFile randomAccessFile;
            FileLock fileLockLock;
            long j;
            try {
                File file = new File(GlobalClientInfo.getContext().getDir("accs", 0), LOCK_FILE_NAME);
                long jLastModified = file.lastModified();
                if (i == 0) {
                    j = 0;
                    if (jLastModified == this.lastModified) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(AllWeatherConnectionService.TAG, "use cache", "modified", Long.valueOf(jLastModified), "lastValue", this.lastValue);
                        }
                        return this.lastValue;
                    }
                    if (jLastModified != 0) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(AllWeatherConnectionService.TAG, "set modified: " + jLastModified, new Object[0]);
                        }
                        this.lastModified = jLastModified;
                    }
                } else {
                    j = 0;
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        fileLockLock = randomAccessFile.getChannel().lock();
                    } catch (OverlappingFileLockException e) {
                        ALog.e(AllWeatherConnectionService.TAG, "fileLock err", e, new Object[0]);
                        fileLockLock = null;
                    }
                    try {
                        if (i == 1) {
                            ALog.e(AllWeatherConnectionService.TAG, "getOrSetProcessByLock write", StageType.PROCESS, str);
                            randomAccessFile.setLength(j);
                            if (!TextUtils.isEmpty(str)) {
                                randomAccessFile.write(str.getBytes());
                            }
                            if (fileLockLock != null) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused) {
                                }
                            }
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused2) {
                            }
                            return str;
                        }
                        if (i != 0) {
                            if (fileLockLock != null) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused3) {
                                }
                            }
                            return null;
                        }
                        String line = randomAccessFile.readLine();
                        ALog.e(AllWeatherConnectionService.TAG, "getOrSetProcessByLock read&write", MonitorCacheEvent.OPERATION_READ, line, MonitorCacheEvent.OPERATION_WRITE, str);
                        if (!TextUtils.isEmpty(line) || TextUtils.isEmpty(str)) {
                            this.lastValue = line;
                            if (fileLockLock != null) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused4) {
                                }
                            }
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused5) {
                            }
                            return line;
                        }
                        randomAccessFile.write(str.getBytes());
                        this.lastValue = str;
                        if (fileLockLock != null) {
                            try {
                                fileLockLock.release();
                            } catch (IOException unused6) {
                            }
                        }
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused7) {
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            ALog.e(AllWeatherConnectionService.TAG, "getChannelEnabledImpl", th, "rw", Integer.valueOf(i));
                            return null;
                        } finally {
                            if (fileLockLock != null) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException unused8) {
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException unused9) {
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileLockLock = null;
                    ALog.e(AllWeatherConnectionService.TAG, "getChannelEnabledImpl", th, "rw", Integer.valueOf(i));
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
                fileLockLock = null;
            }
        }

        public void clear() throws IOException {
            getOrSetProcessByLock(1, null);
        }

        public String getProcessIfEmptyThenSet(String str) {
            return getOrSetProcessByLock(0, str);
        }

        public void setProcess(String str) throws IOException {
            getOrSetProcessByLock(1, str);
        }
    }

    public AllWeatherConnectionService() {
        schedule();
    }

    private void downGrade() throws IOException {
        ALog.e(TAG, "downGrade", new Object[0]);
        this.isDownGradle = true;
        connLock.setProcess(this.mContext.getPackageName());
        if (UtilityImpl.isMainProcess(this.mContext)) {
            reset();
            try {
                ConnectionServiceManager.getInstance().getConnectionWrapper().start();
            } catch (IPCException e) {
                ALog.e(TAG, "downGrade err", e, new Object[0]);
            }
        }
        if (UtilityImpl.isChannelProcessAlive(this.mContext)) {
            Intent intent = new Intent(Constants.ACTION_CLOSE_CONNECTION);
            intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
            intent.setClassName(this.mContext.getPackageName(), AdapterUtilityImpl.channelService);
            IntentDispatch.dispatchIntent(this.mContext, intent);
        }
    }

    private void schedule() {
        if (OrangeAdapter.isConnAutoSwitch2Channel() && UtilityImpl.isMainProcess(this.mContext)) {
            ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.connection.AllWeatherConnectionService.1
                @Override // java.lang.Runnable
                public void run() {
                    ALog.e(AllWeatherConnectionService.TAG, "onBackground() by schedule", new Object[0]);
                    if (ConnectionServiceManager.getInstance().isAllWeather()) {
                        AllWeatherConnectionService.this.onBackground();
                    }
                }
            }, 15L, TimeUnit.SECONDS);
        }
    }

    @Override // com.taobao.accs.connection.ConnectionService
    public IConnection getConnection(String str, AccsClientConfig accsClientConfig) throws IOException {
        if (this.conn == null) {
            this.mConfigTag = str;
            String processIfEmptyThenSet = connLock.getProcessIfEmptyThenSet(IPCUtils.getCurrentProcessName());
            boolean z = TextUtils.isEmpty(processIfEmptyThenSet) || processIfEmptyThenSet.equals(this.mContext.getPackageName());
            if (Utils.isMainProcess(this.mContext) && z) {
                this.conn = new ConnectionWrapper(str);
                this.isProxyConnection = false;
            } else {
                try {
                    if (UtilityImpl.isMainProcess(this.mContext)) {
                        GlobalClientInfo.getInstance(this.mContext).recoverListener("default");
                    }
                    this.conn = (IConnection) ARanger.create(new ComponentName(GlobalClientInfo.mContext, (Class<?>) AccsIPCProvider.class), IConnection.class, new Pair(AccsClientConfig.class, accsClientConfig), new Pair(Integer.class, Integer.valueOf((ForeBackManager.getManager().getState() == 1 && UtilityImpl.isForeground(GlobalClientInfo.mContext)) ? 1 : 0)));
                    this.isProxyConnection = true;
                } catch (IPCException unused) {
                    downGrade();
                }
            }
            ALog.e(TAG, "getConnection-aw", "isUsingARanger", Boolean.valueOf(this.isProxyConnection));
        }
        return this.conn;
    }

    public boolean isCurProcessAllow2Connect() {
        String currentProcessName = IPCUtils.getCurrentProcessName();
        String processIfEmptyThenSet = connLock.getProcessIfEmptyThenSet(currentProcessName);
        boolean z = TextUtils.isEmpty(processIfEmptyThenSet) || processIfEmptyThenSet.equals(currentProcessName);
        Boolean bool = this.lastAllowed;
        if (bool == null || bool.booleanValue() != z) {
            ALog.e(TAG, "isCurProcessAllow2Connect", StageType.PROCESS, processIfEmptyThenSet, "allowed", Boolean.valueOf(z));
        }
        this.lastAllowed = Boolean.valueOf(z);
        return z;
    }

    @Override // com.taobao.accs.connection.ConnectionService
    public boolean isProxyConnection() {
        return this.isProxyConnection;
    }

    @Override // com.taobao.accs.connection.ConnectionService
    public void onBackground() {
        if (this.isDownGradle) {
            ALog.e(TAG, "onBackground() but already downGrade", new Object[0]);
        } else {
            if (this.isBackScheduled) {
                return;
            }
            this.isBackScheduled = true;
            ALog.e(TAG, "onBackground schedule start", new Object[0]);
            ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.connection.AllWeatherConnectionService.2
                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb = new StringBuilder("onBackground scheduling, ctx==null? ");
                    sb.append(AllWeatherConnectionService.this.mContext == null);
                    ALog.e(AllWeatherConnectionService.TAG, sb.toString(), new Object[0]);
                    try {
                        ((IChannelConnection) ARanger.create(new ComponentName(AllWeatherConnectionService.this.mContext, (Class<?>) AccsIPCProvider.class), IChannelConnection.class, new Pair[0])).start(AllWeatherConnectionService.this.mConfigTag, ForeBackManager.getManager().getState(), new IChannelConnListener() { // from class: com.taobao.accs.connection.AllWeatherConnectionService.2.1
                            @Override // com.taobao.accs.connection.IChannelConnListener
                            public void onStart() throws IOException {
                                ALog.e(AllWeatherConnectionService.TAG, "onChannelStart()", new Object[0]);
                                AllWeatherConnectionService.connLock.setProcess(UtilityImpl.getChannelProcessName(AllWeatherConnectionService.this.mContext));
                            }
                        });
                    } catch (IPCException e) {
                        ALog.e(AllWeatherConnectionService.TAG, "IChannelConnection err", e, new Object[0]);
                    }
                }
            }, 5L, TimeUnit.SECONDS);
        }
    }

    @Override // com.taobao.accs.connection.ConnectionService
    public void onChannelConnectionChanged(boolean z) {
        ALog.e(TAG, "onConnectionStateChanged", "connected", Boolean.valueOf(z), "isUsingARanger", Boolean.valueOf(this.isProxyConnection));
        if (!z || this.isProxyConnection) {
            return;
        }
        try {
            BaseConnection connection = ((ConnectionWrapper) this.conn).getConnection();
            if (connection instanceof InAppConnection) {
                reset();
                if (OrangeAdapter.normalChangesEnabled()) {
                    b.d3(false);
                }
                ((InAppConnection) connection).unRegisterSessionInfo();
            }
            IConnection connectionWrapper = ConnectionServiceManager.getInstance().getConnectionWrapper();
            connectionWrapper.setForeBackState(ForeBackManager.getManager().getState());
            ArrayList<AccsConnectStateListener> accsConnectStateListenerArrayList = connection.getAccsConnectStateListenerArrayList();
            if (accsConnectStateListenerArrayList != null) {
                Iterator<AccsConnectStateListener> it = accsConnectStateListenerArrayList.iterator();
                while (it.hasNext()) {
                    connectionWrapper.registerConnectStateListener(it.next());
                }
            }
        } catch (Throwable th) {
            ALog.e(TAG, "channelConnListener err", th, new Object[0]);
        }
    }
}
