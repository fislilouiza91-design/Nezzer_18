package com.taobao.accs.utl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.asp.AThreadPool;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.init.Launcher_InitAccs;
import com.taobao.agoo.TaobaoRegister;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ForeBackManager implements Application.ActivityLifecycleCallbacks {
    static String ACTION_BACK = null;
    static String ACTION_FORE = null;
    public static final String ACTION_STATE_BACK = "ACTION_STATE_BACK";
    public static final String ACTION_STATE_FORE = "ACTION_STATE_FORE";
    private static final int FIRST = 1;
    private static final int LAUNCH = 2;
    public static final int STATE_BACK = 0;
    public static final int STATE_FORE = 1;
    private static final String TAG = "ForeBackManager";
    private static ArrayList<ClickMessageRunnable> clickMessageRunnableArrayList = null;
    private static Application context = null;
    private static volatile ForeBackManager foreBackManager = null;
    private static ArrayList<ForeBackStateListener> foreBackStateListenerArrayList = null;
    private static ForeBackRunner forebackRunner = null;
    private static boolean setFlag = false;
    private boolean isComeFromBg;
    private int flag = 0;
    private int count = 0;
    private int state = 1;

    public static class ClickMessageRunnable implements Runnable {
        private long lastActiveTime = OrangeAdapter.getLastActiveTime(ForeBackManager.context);
        private String msgId;
        private int startFlag;

        public ClickMessageRunnable(String str, int i) {
            this.msgId = str;
            this.startFlag = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ALog.e(ForeBackManager.TAG, "click report", "lastActiveTime", Long.valueOf(this.lastActiveTime), "currentActiveTime", Long.valueOf(jCurrentTimeMillis));
            long j = this.lastActiveTime;
            if (j == 0 || UtilityImpl.isSameDay(j, jCurrentTimeMillis)) {
                this.startFlag |= 8;
            }
            TaobaoRegister.clickMessage(ForeBackManager.context, this.msgId, null, this.startFlag, this.lastActiveTime);
        }
    }

    public interface ForeBackRunner {
        void submit(Runnable runnable);
    }

    public interface ForeBackStateListener {
        void onBackState(Context context);

        void onForeState(Context context);
    }

    private ForeBackManager() {
        clickMessageRunnableArrayList = new ArrayList<>();
        foreBackStateListenerArrayList = new ArrayList<>();
    }

    public static ForeBackManager getManager() {
        if (foreBackManager == null) {
            synchronized (ForeBackManager.class) {
                try {
                    if (foreBackManager == null) {
                        foreBackManager = new ForeBackManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return foreBackManager;
    }

    public int getState() {
        return this.state;
    }

    public void initialize(Application application) {
        if (context == null) {
            GlobalClientInfo.mContext = application;
            context = application;
            ACTION_FORE = context.getPackageName() + "_ACTION_STATE_FORE";
            ACTION_BACK = context.getPackageName() + "_ACTION_STATE_BACK";
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        int i = this.flag;
        if ((i & 1) != 1) {
            this.flag = i | 3;
        } else if ((i & 2) == 2) {
            this.flag = i & (-3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.isComeFromBg) {
            ForeBackRunner foreBackRunner = forebackRunner;
            if (foreBackRunner == null) {
                AThreadPool.submitSingleTask(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.6
                    @Override // java.lang.Runnable
                    public void run() {
                        OrangeAdapter.saveLastActiveTime(ForeBackManager.context, System.currentTimeMillis());
                        if (ForeBackManager.setFlag) {
                            return;
                        }
                        OrangeAdapter.setADaemonTriggerType(ForeBackManager.context);
                        OrangeAdapter.setDefaultVersion(ForeBackManager.context);
                        boolean unused = ForeBackManager.setFlag = true;
                    }
                });
            } else {
                foreBackRunner.submit(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.7
                    @Override // java.lang.Runnable
                    public void run() {
                        AThreadPool.submitSingleTask(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                OrangeAdapter.saveLastActiveTime(ForeBackManager.context, System.currentTimeMillis());
                                if (ForeBackManager.setFlag) {
                                    return;
                                }
                                OrangeAdapter.setADaemonTriggerType(ForeBackManager.context);
                                OrangeAdapter.setDefaultVersion(ForeBackManager.context);
                                boolean unused = ForeBackManager.setFlag = true;
                            }
                        });
                    }
                });
            }
        }
        this.isComeFromBg = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.count;
        this.count = i + 1;
        if (i == 0) {
            ALog.i(TAG, "onActivityStarted back to force", new Object[0]);
            this.isComeFromBg = true;
            this.state = 1;
            ForeBackRunner foreBackRunner = forebackRunner;
            if (foreBackRunner == null) {
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (ForeBackStateListener foreBackStateListener : ForeBackManager.foreBackStateListenerArrayList) {
                            if (foreBackStateListener != null) {
                                foreBackStateListener.onForeState(ForeBackManager.context);
                            }
                        }
                    }
                });
            } else {
                foreBackRunner.submit(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                for (ForeBackStateListener foreBackStateListener : ForeBackManager.foreBackStateListenerArrayList) {
                                    if (foreBackStateListener != null) {
                                        foreBackStateListener.onForeState(ForeBackManager.context);
                                    }
                                }
                            }
                        });
                    }
                });
            }
        }
        int i2 = (this.isComeFromBg ? 4 : 0) | ((this.flag & 2) == 2 ? 2 : 1);
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        try {
            Intent intent = activity.getIntent();
            String stringExtra = intent.getStringExtra("AliAgooMsgID");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            ALog.i(TAG, "onActivityStarted isFromAgoo", new Object[0]);
            intent.removeExtra("AliAgooMsgID");
            final ClickMessageRunnable clickMessageRunnable = new ClickMessageRunnable(stringExtra, i2);
            if (!Launcher_InitAccs.mIsInited) {
                if (foreBackManager == null) {
                    ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.4
                        @Override // java.lang.Runnable
                        public void run() {
                            ForeBackManager.clickMessageRunnableArrayList.add(clickMessageRunnable);
                        }
                    });
                    return;
                } else {
                    forebackRunner.submit(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.5
                        @Override // java.lang.Runnable
                        public void run() {
                            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ForeBackManager.clickMessageRunnableArrayList.add(clickMessageRunnable);
                                }
                            });
                        }
                    });
                    return;
                }
            }
            ForeBackRunner foreBackRunner2 = forebackRunner;
            if (foreBackRunner2 == null) {
                ThreadPoolExecutorFactory.execute(clickMessageRunnable);
            } else {
                foreBackRunner2.submit(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ThreadPoolExecutorFactory.execute(clickMessageRunnable);
                    }
                });
            }
        } catch (Exception e) {
            ALog.e(TAG, "onActivityStarted Error:", e, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int iMax = Math.max(0, this.count - 1);
        this.count = iMax;
        if (iMax == 0) {
            this.state = 0;
            ForeBackRunner foreBackRunner = forebackRunner;
            if (foreBackRunner == null) {
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.8
                    @Override // java.lang.Runnable
                    public void run() {
                        for (ForeBackStateListener foreBackStateListener : ForeBackManager.foreBackStateListenerArrayList) {
                            if (foreBackStateListener != null) {
                                foreBackStateListener.onBackState(ForeBackManager.context);
                            }
                        }
                    }
                });
            } else {
                foreBackRunner.submit(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.9
                    @Override // java.lang.Runnable
                    public void run() {
                        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                for (ForeBackStateListener foreBackStateListener : ForeBackManager.foreBackStateListenerArrayList) {
                                    if (foreBackStateListener != null) {
                                        foreBackStateListener.onBackState(ForeBackManager.context);
                                    }
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    public void registerForeBackStateListener(ForeBackStateListener foreBackStateListener) {
        if (foreBackStateListener != null) {
            foreBackStateListenerArrayList.add(foreBackStateListener);
        }
    }

    public void reportSaveClickMessage() {
        ArrayList<ClickMessageRunnable> arrayList = clickMessageRunnableArrayList;
        if (arrayList != null) {
            Iterator<ClickMessageRunnable> it = arrayList.iterator();
            while (it.hasNext()) {
                ThreadPoolExecutorFactory.getScheduledExecutor().execute(it.next());
            }
            clickMessageRunnableArrayList.clear();
        }
    }

    public void setForeBackRunner(ForeBackRunner foreBackRunner) {
        forebackRunner = foreBackRunner;
    }

    public void uninitialize(Application application) {
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void unregisterForeBackStateListener(ForeBackStateListener foreBackStateListener) {
        if (foreBackStateListener != null) {
            foreBackStateListenerArrayList.remove(foreBackStateListener);
        }
    }
}
