package com.taobao.tao.remotebusiness.js;

import a8.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import com.taobao.orange.OConstant;
import com.taobao.tao.powermsg.common.Constant;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.InteractOption;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.instanceconfigs.MtopExternalInstanceConfigsData;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.b;
import mtopsdk.mtop.intf.e;
import mtopsdk.mtop.util.f;
import org.json.JSONArray;
import org.json.JSONObject;
import tx1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopJSBridge {
    private static final String AUTO_LOGIN_ONLY = "AutoLoginOnly";
    private static final String AUTO_LOGIN_WITH_MANUAL = "AutoLoginAndManualLogin";
    private static final String DATA_TYPE_JSON = "json";
    private static final String DATA_TYPE_ORIGINAL_JSON = "originaljson";
    static final String TAG = "mtopsdk.MtopJSBridge";
    private static ConcurrentHashMap<String, CopyOnWriteArrayList<JsParams>> sJsParamsMap = new ConcurrentHashMap<>();
    static volatile ScheduledExecutorService scheduledExecutorService;

    public static class DefaultThreadFactory implements ThreadFactory {
        private static final AtomicInteger poolNumber = new AtomicInteger(1);
        private final ThreadGroup group;
        private final String namePrefix;
        private final AtomicInteger threadNumber = new AtomicInteger(1);

        public DefaultThreadFactory() {
            SecurityManager securityManager = System.getSecurityManager();
            this.group = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.namePrefix = "mtop pool-" + poolNumber.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.group;
            StringBuilder sb = new StringBuilder();
            sb.append(this.namePrefix);
            Thread thread = new Thread(threadGroup, runnable, a.c(this.threadNumber, sb), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    public static class JsParams {
        Map<String, Object> mJsParamMap;
        IRemoteBaseListener mListener;
        int mTimeout;

        public JsParams(Map<String, Object> map, IRemoteBaseListener iRemoteBaseListener, int i) {
            this.mJsParamMap = map;
            this.mListener = iRemoteBaseListener;
            this.mTimeout = i;
        }
    }

    public interface MtopJSCustomParam {
        public static final String ACCOUNT_SITE = "accountSite";
        public static final String NEED_LOGIN = "needLogin";
        public static final String SESSION_OPTION = "sessionOption";

        public interface Value {
            public static final String NEED_LOGIN_NO = "false";
            public static final String NEED_LOGIN_YES = "true";
            public static final String SESSION_OPTION_AUTOLOGIN_AND_MANUAL = "AutoLoginAndManualLogin";
            public static final String SESSION_OPTION_AUTOLOGIN_ONLY = "AutoLoginOnly";
        }
    }

    public static class MtopJSListener implements IRemoteBaseListener, IRemoteCacheListener, IInteractingListener {
        private MtopResponse cachedResponse;
        final IRemoteBaseListener listener;
        private final MtopBusiness mtopBusiness;
        private long timeout;
        private AtomicBoolean isFinish = new AtomicBoolean(false);
        private AtomicBoolean ignoreTimeout = new AtomicBoolean(false);
        private AtomicLong loginDuration = new AtomicLong(0);

        public MtopJSListener(MtopBusiness mtopBusiness, IRemoteBaseListener iRemoteBaseListener, int i) {
            this.mtopBusiness = mtopBusiness;
            this.listener = iRemoteBaseListener;
            this.timeout = i;
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteCacheListener
        public void onCached(MtopCacheEvent mtopCacheEvent, BaseOutDo baseOutDo, Object obj) {
            if (mtopCacheEvent != null) {
                this.cachedResponse = mtopCacheEvent.getMtopResponse();
            }
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b(MtopJSBridge.TAG, null, "callback onCached");
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(final int i, final MtopResponse mtopResponse, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b(MtopJSBridge.TAG, null, "callback onError");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onError(i, mtopResponse, obj);
                        } catch (Exception e) {
                            TBSdkLog.e(MtopJSBridge.TAG, null, "do onError callback error.", e);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IInteractingListener
        public void onInteract(String str) {
            MtopNetworkProp mtopNetworkProp;
            TBSdkLog.d(MtopJSBridge.TAG, null, "onInteract action: " + str);
            if (this.isFinish.get()) {
                return;
            }
            c cVar = c.q;
            if (c.r.W) {
                if (TextUtils.equals(str, InteractOption.LOGIN)) {
                    this.ignoreTimeout.set(true);
                    this.loginDuration.set(System.currentTimeMillis());
                } else if (TextUtils.equals(str, InteractOption.INTERACT_FINISH)) {
                    this.loginDuration.set(System.currentTimeMillis() - this.loginDuration.get());
                    if (this.ignoreTimeout.compareAndSet(true, false)) {
                        MtopBusiness mtopBusiness = this.mtopBusiness;
                        if (mtopBusiness != null && (mtopNetworkProp = mtopBusiness.mtopProp) != null) {
                            mtopNetworkProp.loginTime = this.loginDuration.get();
                        }
                        MtopJSBridge.getScheduledExecutorService().schedule(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.4
                            @Override // java.lang.Runnable
                            public void run() {
                                MtopJSListener.this.onTimeOut();
                            }
                        }, this.timeout, TimeUnit.MILLISECONDS);
                    }
                }
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(final int i, final MtopResponse mtopResponse, final BaseOutDo baseOutDo, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b(MtopJSBridge.TAG, null, "callback onSuccess");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onSuccess(i, mtopResponse, baseOutDo, obj);
                        } catch (Exception e) {
                            TBSdkLog.e(MtopJSBridge.TAG, null, "do onSuccess callback error.", e);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(final int i, final MtopResponse mtopResponse, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.b(MtopJSBridge.TAG, null, "callback onSystemError");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onSystemError(i, mtopResponse, obj);
                        } catch (Exception e) {
                            TBSdkLog.e(MtopJSBridge.TAG, null, "do onSystemError callback error.", e);
                        }
                    }
                });
            }
        }

        public void onTimeOut() {
            MtopNetworkProp mtopNetworkProp;
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.d(MtopJSBridge.TAG, null, "callback onTimeOut");
            }
            if (this.ignoreTimeout.get()) {
                TBSdkLog.d(MtopJSBridge.TAG, null, "onInteracting callback ignoreTimeout");
                MtopBusiness mtopBusiness = this.mtopBusiness;
                if (mtopBusiness == null || (mtopNetworkProp = mtopBusiness.mtopProp) == null) {
                    return;
                }
                mtopNetworkProp.isLoginTimeout = true;
                return;
            }
            if (!this.isFinish.compareAndSet(false, true)) {
                TBSdkLog.d(MtopJSBridge.TAG, null, "onTimeOut task is finish");
                return;
            }
            this.mtopBusiness.cancelRequest();
            try {
                MtopResponse mtopResponse = this.cachedResponse;
                if (mtopResponse != null) {
                    this.listener.onSuccess(0, mtopResponse, null, null);
                } else {
                    this.listener.onSystemError(0, null, null);
                }
            } catch (Exception e) {
                TBSdkLog.e(MtopJSBridge.TAG, null, "do onTimeOut callback error.", e);
            }
        }
    }

    public interface MtopJSParam {
        public static final String ACCOUNT_SITE = "accountSite";
        public static final String ALLOW_SWITCH_TO_POST = "allowSwitchToPOST";
        public static final String API = "api";
        public static final String DATA = "data";
        public static final String DATA_TYPE = "dataType";
        public static final String EXT_HEADERS = "ext_headers";
        public static final String EXT_QUERYS = "ext_querys";
        public static final String IGNORE_PREFETCH = "ignorePrefetch";
        public static final String METHOD = "method";
        public static final String MP_HOST = "mpHost";
        public static final String NEED_LOGIN = "needLogin";
        public static final String PAGE_URL = "pageUrl";
        public static final String REFERER = "referer";
        public static final String RETRY_FORBIDDEN = "retryForbidden";
        public static final String SEC_TYPE = "secType";
        public static final String SESSION_OPTION = "sessionOption";
        public static final String TIMEOUT = "timeout";
        public static final String TTID = "ttid";

        @Deprecated
        public static final String USER_AGENT = "user-agent";
        public static final String USER_INFO = "userInfo";
        public static final String V = "v";
        public static final String X_UA = "x-ua";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public interface MtopSiteType {
        public static final String DEFAULT = "0";
        public static final String INJECT = "2";
        public static final String TRANSFER = "1";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021c A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0230 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:106:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x023c A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0247 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:111:0x024b A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0259 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0263 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:125:0x028a A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0293 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02a5 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ba A[Catch: Exception -> 0x0134, TRY_LEAVE, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02c3 A[Catch: Exception -> 0x02be, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x02be, blocks: (B:37:0x00de, B:39:0x00e4, B:41:0x00ea, B:138:0x02c3, B:36:0x00d6), top: B:150:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02db A[Catch: Exception -> 0x02f3, TRY_LEAVE, TryCatch #3 {Exception -> 0x02f3, blocks: (B:140:0x02d7, B:142:0x02db), top: B:155:0x00e2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4 A[Catch: Exception -> 0x02be, TryCatch #0 {Exception -> 0x02be, blocks: (B:37:0x00de, B:39:0x00e4, B:41:0x00ea, B:138:0x02c3, B:36:0x00d6), top: B:150:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea A[Catch: Exception -> 0x02be, TRY_LEAVE, TryCatch #0 {Exception -> 0x02be, blocks: (B:37:0x00de, B:39:0x00e4, B:41:0x00ea, B:138:0x02c3, B:36:0x00d6), top: B:150:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:60:0x016b A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:63:0x017a A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0186 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01c4 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01da A[Catch: Exception -> 0x0134, TRY_ENTER, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e9 A[Catch: Exception -> 0x0134, TryCatch #2 {Exception -> 0x0134, blocks: (B:42:0x00ee, B:44:0x00f4, B:46:0x00fa, B:48:0x0100, B:50:0x0127, B:52:0x012d, B:56:0x013a, B:58:0x014c, B:60:0x016b, B:61:0x016e, B:63:0x017a, B:64:0x017d, B:66:0x0186, B:67:0x0189, B:69:0x0195, B:71:0x019d, B:73:0x01a5, B:74:0x01b2, B:76:0x01c4, B:77:0x01c7, B:79:0x01cd, B:80:0x01d0, B:83:0x01da, B:84:0x01e3, B:86:0x01e9, B:88:0x01f9, B:91:0x0200, B:94:0x0207, B:97:0x0210, B:100:0x021c, B:101:0x0221, B:102:0x022a, B:104:0x0230, B:107:0x023c, B:108:0x0241, B:110:0x0247, B:111:0x024b, B:112:0x024e, B:114:0x0259, B:115:0x025d, B:117:0x0263, B:119:0x0273, B:122:0x027a, B:123:0x027e, B:125:0x028a, B:126:0x028d, B:128:0x0293, B:129:0x0296, B:131:0x02a5, B:132:0x02a8, B:134:0x02ba), top: B:153:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0206  */
    /* JADX WARN: Code duplicated, block: B:96:0x020e  */
    /* JADX WARN: Code duplicated, block: B:99:0x021a A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x02c3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x02db, please report this as an issue */
    private static MtopBusiness buildMtopBusiness(Map<String, Object> map) {
        MtopBusiness mtopBusinessBuild;
        HashMap map2;
        String str;
        String str2;
        String str3;
        String str4;
        Mtop mtopG;
        String strOptString;
        MethodEnum methodEnum;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONObject jSONObjectOptJSONObject;
        HashMap map3;
        String strOptString6;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString7;
        String strOptString8;
        Iterator<String> itKeys;
        String next;
        String string;
        String strOptString9;
        Iterator<String> itKeys2;
        String next2;
        String string2;
        Mtop mtopG2;
        String str5 = "";
        try {
            JSONObject jSONObject = new JSONObject(map);
            String string3 = jSONObject.getString("api");
            String strOptString10 = jSONObject.optString(MtopJSParam.V, "*");
            String string4 = "{}";
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject3 != null) {
                HashMap map4 = new HashMap();
                Iterator<String> itKeys3 = jSONObjectOptJSONObject3.keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    Iterator<String> it = itKeys3;
                    Object obj = jSONObjectOptJSONObject3.get(next3);
                    map4.put(next3, obj.toString());
                    if (!(obj instanceof JSONArray) && !(obj instanceof JSONObject)) {
                        jSONObjectOptJSONObject3.put(next3, obj.toString());
                    }
                    itKeys3 = it;
                }
                string4 = jSONObjectOptJSONObject3.toString();
                map2 = map4;
            } else {
                map2 = null;
            }
            boolean zOptBoolean = jSONObject.optBoolean("needLogin", false);
            String strOptString11 = jSONObject.optString("sessionOption", "AutoLoginAndManualLogin");
            MtopRequest mtopRequest = new MtopRequest();
            mtopRequest.setApiName(string3);
            mtopRequest.setVersion(strOptString10);
            mtopRequest.setNeedEcode(zOptBoolean);
            mtopRequest.setData(string4);
            mtopRequest.dataParams = map2;
            String strOptString12 = jSONObject.optString(MtopJSParam.PAGE_URL);
            String strOptString13 = jSONObject.optString("accountSite", "");
            try {
                try {
                    if (!TextUtils.isEmpty(strOptString13)) {
                        str = TextUtils.equals("taobao", strOptString13) ? "1" : "";
                        if (TextUtils.isEmpty(strOptString13)) {
                            str = "0";
                            strOptString13 = "taobao";
                        }
                        str2 = str;
                        ConcurrentHashMap concurrentHashMap = b.a;
                        if (TextUtils.isEmpty(strOptString13)) {
                            str3 = TAG;
                            str4 = null;
                        } else {
                            str3 = TAG;
                            try {
                                str4 = (String) b.a.get(strOptString13);
                            } catch (Exception e) {
                                e = e;
                                strOptString12 = str3;
                                mtopBusinessBuild = null;
                                TBSdkLog.e(strOptString12, null, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                                return mtopBusinessBuild;
                            }
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            TBSdkLog.d(str3, null, "accountSite not bind mtop instance id, site: " + strOptString13);
                            return null;
                        }
                        mtopG = Mtop.g(str4);
                        if (mtopG != null) {
                            TBSdkLog.d(str3, null, "get mtop instance by instanceId fail, instanceId is: " + str4);
                            return null;
                        }
                        mtopBusinessBuild = MtopBusiness.build(mtopG, mtopRequest);
                        try {
                            if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str4) && (mtopG2 = Mtop.g(str4)) != null) {
                                f fVar = new f(mtopG2.d.r);
                                HashSet hashSet = new HashSet();
                                hashSet.add("webUrl");
                                hashSet.add("api");
                                hashSet.add("version");
                                hashSet.add("type");
                                HashMap map5 = new HashMap();
                                map5.put("webUrl", (TextUtils.isEmpty(strOptString12) || !strOptString12.contains("?")) ? strOptString12 : c3.f(strOptString12, "?")[0]);
                                map5.put("api", string3);
                                map5.put("version", strOptString10);
                                map5.put("type", str2);
                                fVar.c(map5, hashSet);
                            }
                            mtopBusinessBuild.showLoginUI(!"AutoLoginOnly".equalsIgnoreCase(strOptString11));
                            strOptString = jSONObject.optString("method", "GET");
                            methodEnum = MethodEnum.POST;
                            if (methodEnum.getMethod().equalsIgnoreCase(strOptString)) {
                                mtopBusinessBuild.reqMethod(methodEnum);
                            }
                            strOptString2 = jSONObject.optString(MtopJSParam.MP_HOST, "");
                            if (c3.e(strOptString2)) {
                                mtopBusinessBuild.setCustomDomain(strOptString2);
                            }
                            if (jSONObject.optInt(MtopJSParam.SEC_TYPE, 0) > 0) {
                                mtopBusinessBuild.useWua();
                            }
                            strOptString3 = jSONObject.optString(MtopJSParam.DATA_TYPE, "");
                            if (!c3.c(strOptString3) && (DATA_TYPE_JSON.equals(strOptString3) || DATA_TYPE_ORIGINAL_JSON.equals(strOptString3))) {
                                mtopBusinessBuild.setJsonType(JsonTypeEnum.valueOf(strOptString3.toUpperCase(Locale.US)));
                            }
                            strOptString4 = jSONObject.optString("bizId", "");
                            strOptString5 = jSONObject.optString("bizTopic", "");
                            if (!c3.c(strOptString4)) {
                                mtopBusinessBuild.setBizId(strOptString4);
                            }
                            if (!c3.c(strOptString5)) {
                                mtopBusinessBuild.setBizTopic(strOptString5);
                            }
                            jSONObjectOptJSONObject = jSONObject.optJSONObject(MtopJSParam.EXT_HEADERS);
                            if (jSONObjectOptJSONObject != null) {
                                map3 = new HashMap();
                                itKeys2 = jSONObjectOptJSONObject.keys();
                                while (itKeys2.hasNext()) {
                                    next2 = itKeys2.next();
                                    string2 = jSONObjectOptJSONObject.getString(next2);
                                    if (!TextUtils.isEmpty(next2) && !TextUtils.isEmpty(string2)) {
                                        if (MtopJSParam.REFERER.equalsIgnoreCase(next2)) {
                                            str5 = next2;
                                        }
                                        map3.put(next2, string2);
                                    }
                                }
                            } else {
                                map3 = null;
                            }
                            strOptString6 = jSONObject.optString(MtopJSParam.X_UA);
                            if (!c3.c(strOptString6)) {
                                if (map3 == null) {
                                    map3 = new HashMap();
                                }
                                map3.put(MtopJSParam.X_UA, URLEncoder.encode(strOptString6, OConstant.UTF_8));
                            }
                            if (c.r.T) {
                                strOptString9 = jSONObject.optString(MtopJSParam.REFERER);
                                if (!c3.c(strOptString9)) {
                                    if (map3 == null) {
                                        map3 = new HashMap();
                                    }
                                    if (c3.c(str5)) {
                                        map3.put(MtopJSParam.REFERER, strOptString9);
                                    } else {
                                        map3.put(str5, strOptString9);
                                    }
                                }
                            }
                            mtopBusinessBuild.headers((Map<String, String>) map3);
                            jSONObjectOptJSONObject2 = jSONObject.optJSONObject(MtopJSParam.EXT_QUERYS);
                            if (jSONObjectOptJSONObject2 != null) {
                                itKeys = jSONObjectOptJSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    next = itKeys.next();
                                    string = jSONObjectOptJSONObject2.getString(next);
                                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                                        mtopBusinessBuild.addHttpQueryParameter(next, string);
                                    }
                                }
                            }
                            strOptString7 = jSONObject.optString(MtopJSParam.TTID);
                            if (!c3.c(strOptString7)) {
                                mtopBusinessBuild.ttid(strOptString7);
                            }
                            if (!c3.c(strOptString12)) {
                                mtopBusinessBuild.setPageUrl(strOptString12);
                            }
                            mtopBusinessBuild.setReqSource(1);
                            strOptString8 = jSONObject.optString(MtopJSParam.USER_INFO);
                            if (!c3.c(strOptString8)) {
                                mtopBusinessBuild.setUserInfo(strOptString8);
                            }
                            mtopBusinessBuild.allowSwitchToPOST(jSONObject.optBoolean(MtopJSParam.ALLOW_SWITCH_TO_POST, false));
                            if (jSONObject.optBoolean(MtopJSParam.RETRY_FORBIDDEN, false)) {
                                mtopBusinessBuild.retryTime(0);
                            }
                            return mtopBusinessBuild;
                        } catch (Exception e2) {
                            e = e2;
                            strOptString12 = str3;
                            TBSdkLog.e(strOptString12, null, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                            return mtopBusinessBuild;
                        }
                    }
                    HashMap map6 = e.a;
                    if (!TextUtils.isEmpty(str4)) {
                        TBSdkLog.d(str3, null, "accountSite not bind mtop instance id, site: " + strOptString13);
                        return null;
                    }
                    mtopG = Mtop.g(str4);
                    if (mtopG != null) {
                        TBSdkLog.d(str3, null, "get mtop instance by instanceId fail, instanceId is: " + str4);
                        return null;
                    }
                    mtopBusinessBuild = MtopBusiness.build(mtopG, mtopRequest);
                    if (TextUtils.isEmpty(str2)) {
                    }
                    mtopBusinessBuild.showLoginUI(!"AutoLoginOnly".equalsIgnoreCase(strOptString11));
                    strOptString = jSONObject.optString("method", "GET");
                    methodEnum = MethodEnum.POST;
                    if (methodEnum.getMethod().equalsIgnoreCase(strOptString)) {
                        mtopBusinessBuild.reqMethod(methodEnum);
                    }
                    strOptString2 = jSONObject.optString(MtopJSParam.MP_HOST, "");
                    if (c3.e(strOptString2)) {
                        mtopBusinessBuild.setCustomDomain(strOptString2);
                    }
                    if (jSONObject.optInt(MtopJSParam.SEC_TYPE, 0) > 0) {
                        mtopBusinessBuild.useWua();
                    }
                    strOptString3 = jSONObject.optString(MtopJSParam.DATA_TYPE, "");
                    if (!c3.c(strOptString3)) {
                        mtopBusinessBuild.setJsonType(JsonTypeEnum.valueOf(strOptString3.toUpperCase(Locale.US)));
                    }
                    strOptString4 = jSONObject.optString("bizId", "");
                    strOptString5 = jSONObject.optString("bizTopic", "");
                    if (!c3.c(strOptString4)) {
                        mtopBusinessBuild.setBizId(strOptString4);
                    }
                    if (!c3.c(strOptString5)) {
                        mtopBusinessBuild.setBizTopic(strOptString5);
                    }
                    jSONObjectOptJSONObject = jSONObject.optJSONObject(MtopJSParam.EXT_HEADERS);
                    if (jSONObjectOptJSONObject != null) {
                        map3 = new HashMap();
                        itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            next2 = itKeys2.next();
                            string2 = jSONObjectOptJSONObject.getString(next2);
                            if (!TextUtils.isEmpty(next2)) {
                                if (MtopJSParam.REFERER.equalsIgnoreCase(next2)) {
                                    str5 = next2;
                                }
                                map3.put(next2, string2);
                            }
                        }
                    } else {
                        map3 = null;
                    }
                    strOptString6 = jSONObject.optString(MtopJSParam.X_UA);
                    if (!c3.c(strOptString6)) {
                        if (map3 == null) {
                            map3 = new HashMap();
                        }
                        map3.put(MtopJSParam.X_UA, URLEncoder.encode(strOptString6, OConstant.UTF_8));
                    }
                    if (c.r.T) {
                        strOptString9 = jSONObject.optString(MtopJSParam.REFERER);
                        if (!c3.c(strOptString9)) {
                            if (map3 == null) {
                                map3 = new HashMap();
                            }
                            if (c3.c(str5)) {
                                map3.put(MtopJSParam.REFERER, strOptString9);
                            } else {
                                map3.put(str5, strOptString9);
                            }
                        }
                    }
                    mtopBusinessBuild.headers((Map<String, String>) map3);
                    jSONObjectOptJSONObject2 = jSONObject.optJSONObject(MtopJSParam.EXT_QUERYS);
                    if (jSONObjectOptJSONObject2 != null) {
                        itKeys = jSONObjectOptJSONObject2.keys();
                        while (itKeys.hasNext()) {
                            next = itKeys.next();
                            string = jSONObjectOptJSONObject2.getString(next);
                            if (!TextUtils.isEmpty(next)) {
                                mtopBusinessBuild.addHttpQueryParameter(next, string);
                            }
                        }
                    }
                    strOptString7 = jSONObject.optString(MtopJSParam.TTID);
                    if (!c3.c(strOptString7)) {
                        mtopBusinessBuild.ttid(strOptString7);
                    }
                    if (!c3.c(strOptString12)) {
                        mtopBusinessBuild.setPageUrl(strOptString12);
                    }
                    mtopBusinessBuild.setReqSource(1);
                    strOptString8 = jSONObject.optString(MtopJSParam.USER_INFO);
                    if (!c3.c(strOptString8)) {
                        mtopBusinessBuild.setUserInfo(strOptString8);
                    }
                    mtopBusinessBuild.allowSwitchToPOST(jSONObject.optBoolean(MtopJSParam.ALLOW_SWITCH_TO_POST, false));
                    if (jSONObject.optBoolean(MtopJSParam.RETRY_FORBIDDEN, false)) {
                        mtopBusinessBuild.retryTime(0);
                    }
                    return mtopBusinessBuild;
                } catch (Exception e3) {
                    e = e3;
                    mtopBusinessBuild = null;
                    TBSdkLog.e(strOptString12, null, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                    return mtopBusinessBuild;
                }
                ConcurrentHashMap concurrentHashMap2 = b.a;
                if (TextUtils.isEmpty(strOptString13)) {
                    str3 = TAG;
                    str4 = null;
                } else {
                    str3 = TAG;
                    str4 = (String) b.a.get(strOptString13);
                }
            } catch (Exception e4) {
                e = e4;
                strOptString12 = TAG;
                mtopBusinessBuild = null;
                TBSdkLog.e(strOptString12, null, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                return mtopBusinessBuild;
            }
            if (TextUtils.isEmpty(strOptString13)) {
                str = "0";
                strOptString13 = "taobao";
            }
            str2 = str;
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void executeRequest(Map<String, Object> map, @NonNull IRemoteBaseListener iRemoteBaseListener, int i) {
        MtopBusiness mtopBusinessBuildMtopBusiness = buildMtopBusiness(map);
        if (mtopBusinessBuildMtopBusiness == null) {
            iRemoteBaseListener.onSystemError(0, new MtopResponse("ANDROID_SYS_PARSE_JSPARAM_ERROR", "MTOP JSBridge 参数解析错误"), null);
            return;
        }
        TBSdkLog.d(TAG, mtopBusinessBuildMtopBusiness.getSeqNo(), "jsparam jsParamMap." + map);
        c cVar = c.q;
        final MtopJSListener mtopJSListener = new MtopJSListener(mtopBusinessBuildMtopBusiness, iRemoteBaseListener, i);
        mtopBusinessBuildMtopBusiness.registerListener((IRemoteListener) mtopJSListener);
        mtopBusinessBuildMtopBusiness.startRequest();
        getScheduledExecutorService().schedule(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.1
            @Override // java.lang.Runnable
            public void run() {
                mtopJSListener.onTimeOut();
            }
        }, i, TimeUnit.MILLISECONDS);
    }

    public static Mtop getMtopFromAccountSite(Mtop mtop, String str, long j, boolean z) {
        if (mtop != null && !c3.c(str)) {
            tx1.a aVar = mtop.d;
            if (z) {
                mtopsdk.instanceconfigs.a aVarA = mtopsdk.instanceconfigs.a.a();
                Context context = aVar.e;
                String str2 = aVar.h;
                aVarA.getClass();
                HashMap map = mtopsdk.instanceconfigs.a.a;
                if (((MtopExternalInstanceConfigsData.a) map.get(str)) == null && context != null) {
                    mtopsdk.common.util.b.b().getClass();
                    MtopExternalInstanceConfigsData.a aVarB = mtopsdk.instanceconfigs.a.b(mtopsdk.common.util.b.a(context, "MtopConfigStore", "MTOPSDK_INSTANCE_CONFIG_STORE" + str2, "instance_config"), str);
                    if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.g("mtopsdk.InstanceConfigsManager", null, "[getLocalInstanceConfig]get instanceId from store accountSite=" + str + "; instanceId=null");
                    }
                    if (aVarB != null) {
                        map.put(str, aVarB);
                        return null;
                    }
                }
            } else {
                mtopsdk.instanceconfigs.a.a().c(aVar.e, aVar.h, str, j);
            }
        }
        return null;
    }

    public static ScheduledExecutorService getScheduledExecutorService() {
        if (scheduledExecutorService == null) {
            synchronized (MtopJSBridge.class) {
                try {
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = new ScheduledThreadPoolExecutor(1, new DefaultThreadFactory());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return scheduledExecutorService;
    }

    private static boolean mtopInstanceNotExist(Map<String, Object> map, IRemoteBaseListener iRemoteBaseListener, final int i) {
        if (!c.r.F) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.getString("api");
            jSONObject.optString(MtopJSParam.V, "*");
            jSONObject.optString(MtopJSParam.PAGE_URL);
            final String strOptString = jSONObject.optString("accountSite", "");
            if (TextUtils.isEmpty(strOptString)) {
                HashMap map2 = e.a;
            }
            if (!c3.e(strOptString)) {
                return false;
            }
            ConcurrentHashMap concurrentHashMap = b.a;
            if (!c3.c(TextUtils.isEmpty(strOptString) ? null : (String) b.a.get(strOptString))) {
                return false;
            }
            final Mtop mtopG = Mtop.g("INNER");
            if (getMtopFromAccountSite(mtopG, strOptString, -1L, true) != null) {
                return false;
            }
            CopyOnWriteArrayList<JsParams> copyOnWriteArrayList = sJsParamsMap.get(strOptString);
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.add(new JsParams(map, iRemoteBaseListener, i));
                return true;
            }
            CopyOnWriteArrayList<JsParams> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList2.add(new JsParams(map, iRemoteBaseListener, i));
            sJsParamsMap.put(strOptString, copyOnWriteArrayList2);
            mtopsdk.mtop.util.e.h(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.2
                @Override // java.lang.Runnable
                public void run() {
                    MtopJSBridge.getMtopFromAccountSite(mtopG, strOptString, i, false);
                    CopyOnWriteArrayList<JsParams> copyOnWriteArrayList3 = (CopyOnWriteArrayList) MtopJSBridge.sJsParamsMap.get(strOptString);
                    for (JsParams jsParams : copyOnWriteArrayList3) {
                        MtopJSBridge.executeRequest(jsParams.mJsParamMap, jsParams.mListener, jsParams.mTimeout);
                    }
                    copyOnWriteArrayList3.clear();
                    MtopJSBridge.sJsParamsMap.remove(strOptString);
                }
            });
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void sendMtopRequest(Map<String, Object> map, @NonNull IRemoteBaseListener iRemoteBaseListener) {
        if (iRemoteBaseListener == null) {
            TBSdkLog.d(TAG, null, "illegal param listener.");
            return;
        }
        if (map == null || map.isEmpty()) {
            TBSdkLog.d(TAG, null, "illegal param jsParamMap.");
            iRemoteBaseListener.onSystemError(0, new MtopResponse("ANDROID_SYS_ILLEGAL_JSPARAM_ERROR", "MTOP JSBridge 参数错误"), null);
            return;
        }
        int i = Constant.SubscribeMode.MODE_NORMAL;
        try {
            int iIntValue = ((Integer) map.get("timeout")).intValue();
            if (iIntValue >= 0) {
                i = 60000;
                if (iIntValue <= 60000) {
                    i = iIntValue;
                }
            }
        } catch (Exception unused) {
            TBSdkLog.d(TAG, null, "parse timeout (jsParam field) error.");
        }
        if (mtopInstanceNotExist(map, iRemoteBaseListener, i)) {
            return;
        }
        executeRequest(map, iRemoteBaseListener, i);
    }
}
