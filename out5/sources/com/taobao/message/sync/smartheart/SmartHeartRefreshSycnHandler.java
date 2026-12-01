package com.taobao.message.sync.smartheart;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.EnvParamsProvider;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.NetworkUtil;
import com.taobao.message.sync.MessageSyncFacade;
import java.util.Timer;
import java.util.TimerTask;
import l2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SmartHeartRefreshSycnHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SmartHeartRefreshSycnHandler";
    private String identifier;
    private TimerTask mTimeTask;
    private Timer mTimer;
    private BroadcastReceiver receiver;
    private final String APP_FROM_BACKGROUND_TO_FOREGROUND = "APP_FROM_BACKGROUND_TO_FOREGROUND";
    private final String APP_FROM_FOREGROUND_TO_BACKGROUND = "APP_FROM_FOREGROUND_TO_BACKGROUND";
    private boolean isAppForeground = true;
    private boolean isNetWorkError = false;

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onlyCancelSyncTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "146323211")) {
            iSurgeon.surgeon$dispatch("146323211", new Object[]{this});
            return;
        }
        MessageLog.i(TAG, "cancel sync task");
        TimerTask timerTask = this.mTimeTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
        SmartHeartManager.getInstance().clearTag();
    }

    private synchronized void openSmartHeartController() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294994478")) {
            iSurgeon.surgeon$dispatch("294994478", new Object[]{this});
        } else {
            SmartHeartManager.getInstance().setOpenSmartHeart(true);
        }
    }

    private synchronized void realStartSyncTask(final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864172607")) {
            iSurgeon.surgeon$dispatch("1864172607", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            MessageLog.e(TAG, "identifier is null");
            return;
        }
        MessageLog.i(TAG, "start sync task");
        if (this.mTimer == null) {
            unRegisterReceiver();
            registerReceiver();
            this.mTimer = new Timer(true);
            TimerTask timerTask = new TimerTask() { // from class: com.taobao.message.sync.smartheart.SmartHeartRefreshSycnHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                boolean isCancel = false;

                @Override // java.util.TimerTask
                public boolean cancel() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-772187570")) {
                        return ((Boolean) iSurgeon2.surgeon$dispatch("-772187570", new Object[]{this})).booleanValue();
                    }
                    boolean zCancel = super.cancel();
                    this.isCancel = zCancel;
                    return zCancel;
                }

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1514906661")) {
                        iSurgeon2.surgeon$dispatch("-1514906661", new Object[]{this});
                    } else {
                        if (this.isCancel || !ConfigManager.getInstance().getLoginAdapter().isLogin(str)) {
                            return;
                        }
                        MessageSyncFacade.getInstance().syncByIdentifier(str, 2);
                    }
                }
            };
            this.mTimeTask = timerTask;
            this.mTimer.schedule(timerTask, 90000L, 90000L);
        }
    }

    private synchronized void registerReceiver() {
        Application application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998475519")) {
            iSurgeon.surgeon$dispatch("998475519", new Object[]{this});
            return;
        }
        if (this.receiver != null) {
            return;
        }
        this.receiver = new BroadcastReceiver() { // from class: com.taobao.message.sync.smartheart.SmartHeartRefreshSycnHandler.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            private boolean screenOn = false;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-879489919")) {
                    iSurgeon2.surgeon$dispatch("-879489919", new Object[]{this, context, intent});
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    this.screenOn = false;
                    SmartHeartRefreshSycnHandler.this.onlyCancelSyncTask();
                } else if ("android.intent.action.SCREEN_ON".equals(action)) {
                    this.screenOn = true;
                    SmartHeartRefreshSycnHandler.this.startSyncTask();
                } else if ("APP_FROM_BACKGROUND_TO_FOREGROUND".equals(action)) {
                    SmartHeartRefreshSycnHandler.this.isAppForeground = true;
                    SmartHeartRefreshSycnHandler.this.startSyncTask();
                } else if ("APP_FROM_FOREGROUND_TO_BACKGROUND".equals(action)) {
                    SmartHeartRefreshSycnHandler.this.isAppForeground = false;
                    SmartHeartRefreshSycnHandler.this.scheduleSmartHeartBeatFrequency(270000L, 270000L);
                } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    if (!NetworkUtil.isNetworkAvailable(context)) {
                        SmartHeartRefreshSycnHandler.this.isNetWorkError = true;
                    } else if (SmartHeartRefreshSycnHandler.this.isNetWorkError) {
                        SmartHeartRefreshSycnHandler.this.startSyncTask();
                    }
                }
                MessageLog.d(SmartHeartRefreshSycnHandler.TAG, new Object[]{"onReceive | screenOn:", Boolean.valueOf(this.screenOn)});
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("APP_FROM_BACKGROUND_TO_FOREGROUND");
        intentFilter.addAction("APP_FROM_FOREGROUND_TO_BACKGROUND");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        EnvParamsProvider envParamsProvider = ConfigManager.getInstance().getEnvParamsProvider();
        if (envParamsProvider != null && (application = envParamsProvider.getApplication()) != null) {
            application.registerReceiver(this.receiver, intentFilter);
            a.b(application).c(this.receiver, intentFilter);
        }
    }

    public synchronized void cancelSyncTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936122537")) {
            iSurgeon.surgeon$dispatch("-936122537", new Object[]{this});
            return;
        }
        this.identifier = null;
        onlyCancelSyncTask();
        unRegisterReceiver();
    }

    public synchronized void scheduleSmartHeartBeatFrequency(long j, long j2) {
        long j3;
        long j4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293505977")) {
            iSurgeon.surgeon$dispatch("-1293505977", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
            return;
        }
        if (!SmartHeartManager.getInstance().isOpenSmartHeart()) {
            MessageLog.i(TAG, "智能心跳任务开关没有打开");
            return;
        }
        if (this.isAppForeground) {
            j3 = j;
            j4 = j2;
        } else {
            j3 = 270000;
            j4 = 270000;
        }
        TimerTask timerTask = this.mTimeTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        TimerTask timerTask2 = new TimerTask() { // from class: com.taobao.message.sync.smartheart.SmartHeartRefreshSycnHandler.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            boolean isCancel = false;

            @Override // java.util.TimerTask
            public boolean cancel() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-643104851")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("-643104851", new Object[]{this})).booleanValue();
                }
                boolean zCancel = super.cancel();
                this.isCancel = zCancel;
                return zCancel;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "972606172")) {
                    iSurgeon2.surgeon$dispatch("972606172", new Object[]{this});
                    return;
                }
                if (this.isCancel) {
                    return;
                }
                Application application = Env.getApplication();
                if (application != null) {
                    try {
                        if (!NetworkUtil.isNetworkAvailable(application)) {
                            return;
                        }
                    } catch (Exception unused) {
                    }
                }
                MessageSyncFacade.getInstance().syncByIdentifier(SmartHeartRefreshSycnHandler.this.identifier, 2);
            }
        };
        this.mTimeTask = timerTask2;
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.schedule(timerTask2, j3, j4);
        }
    }

    public synchronized void startSyncTask(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1352747007")) {
            iSurgeon.surgeon$dispatch("-1352747007", new Object[]{this, str});
            return;
        }
        this.identifier = str;
        openSmartHeartController();
        realStartSyncTask(str);
    }

    public synchronized void unRegisterReceiver() {
        Application application;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453264730")) {
            iSurgeon.surgeon$dispatch("-1453264730", new Object[]{this});
            return;
        }
        try {
            if (this.receiver == null) {
                return;
            }
            EnvParamsProvider envParamsProvider = ConfigManager.getInstance().getEnvParamsProvider();
            if (envParamsProvider != null && (application = envParamsProvider.getApplication()) != null) {
                application.unregisterReceiver(this.receiver);
            }
            this.receiver = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startSyncTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442479607")) {
            iSurgeon.surgeon$dispatch("1442479607", new Object[]{this});
        } else if (!SmartHeartManager.getInstance().isOpenSmartHeart()) {
            MessageLog.i(TAG, "智能心跳任务开关没有打开");
        } else {
            MessageSyncFacade.getInstance().syncByIdentifier(this.identifier, 2);
            SmartHeartManager.getInstance().clearTag();
        }
    }
}
