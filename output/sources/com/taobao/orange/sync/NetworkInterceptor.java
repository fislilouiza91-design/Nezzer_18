package com.taobao.orange.sync;

import a4.a;
import a4.b;
import android.text.TextUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.unified.k;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import l3.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkInterceptor implements b {
    private static final String ORANGE_LOCAL_ENV = "a-orange-env";
    static final String ORANGE_REQ_HEADER = "a-orange-q";
    private static final String ORANGE_REQ_HEADER_DIFF = "a-orange-dq";
    static final String ORANGE_RES_HEADER = "a-orange-p";
    private static final String ORANGE_RES_HEADER_DIFF = "a-orange-dp";
    static final String TAG = "NetworkInterceptor";

    private c.a addLocalEnvToBuilder(c.a aVar) {
        if (GlobalOrange.indexEnvCheck) {
            if (OConstant.ENV.ONLINE == GlobalOrange.env) {
                aVar.a(ORANGE_LOCAL_ENV, "prod");
                return aVar;
            }
            if (OConstant.ENV.PREPARE == GlobalOrange.env) {
                aVar.a(ORANGE_LOCAL_ENV, "pre");
                return aVar;
            }
            if (OConstant.ENV.TEST == GlobalOrange.env) {
                aVar.a(ORANGE_LOCAL_ENV, "daily");
            }
        }
        return aVar;
    }

    public static String getOrangeFromKey(Map<String, List<String>> map, String str) {
        List<String> value;
        Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            Map.Entry<String, List<String>> next = it.next();
            if (str.equalsIgnoreCase(next.getKey())) {
                value = next.getValue();
                break;
            }
        }
        if (value == null || value.isEmpty()) {
            OLog.w(TAG, "getOrangeFromKey fail", "not exist a-orange-p");
            return null;
        }
        for (String str2 : value) {
            if (str2 != null && str2.startsWith("resourceId")) {
                if (OLog.isPrintLog(1)) {
                    OLog.d(TAG, "getOrangeFromKey", "value", str2);
                }
                try {
                    return URLDecoder.decode(str2, OConstant.UTF_8);
                } catch (UnsupportedEncodingException e12) {
                    OLog.w(TAG, "getOrangeFromKey", e12, new Object[0]);
                    return null;
                }
            }
        }
        OLog.w(TAG, "getOrangeFromKey fail", "parseValue no resourceId");
        return null;
    }

    @Override // a4.b
    public Future intercept(b.a aVar) {
        boolean z12;
        c.a aVarF;
        final k.f fVar = (k.f) aVar;
        c cVarC = fVar.c();
        a aVarA = fVar.a();
        boolean z13 = false;
        if (GlobalOrange.indexUpdMode != OConstant.UPDMODE.O_EVENT && !TextUtils.isEmpty(cVarC.f60461b.f70283b) && !GlobalOrange.probeHosts.isEmpty()) {
            Iterator<String> it = GlobalOrange.probeHosts.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = false;
                    break;
                }
                if (cVarC.f60461b.f70283b.contains(it.next())) {
                    z12 = true;
                    break;
                }
            }
        } else {
            z12 = false;
            break;
        }
        if (GlobalOrange.processIsolated && GlobalOrange.isChannelProcess && OConstant.SUB_PROCESS_INDEX_QUERY_HOSTS[GlobalOrange.env.getEnvMode()].equals(cVarC.f60461b.f70283b)) {
            z12 = true;
            z13 = true;
        }
        if (z12) {
            if (GlobalOrange.indexDiff > 0) {
                if (z13) {
                    aVarF = fVar.c().f();
                    aVarF.f60495q = true;
                } else {
                    aVarF = fVar.c().f();
                }
                c.a aVarAddLocalEnvToBuilder = addLocalEnvToBuilder(aVarF);
                int i12 = GlobalOrange.indexDiff;
                if (i12 == 1) {
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                        aVarAddLocalEnvToBuilder.a(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                    }
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeaderDiff)) {
                        aVarAddLocalEnvToBuilder.a(ORANGE_REQ_HEADER_DIFF, GlobalOrange.reqOrangeHeaderDiff);
                    }
                    cVarC = aVarAddLocalEnvToBuilder.b();
                } else if (i12 != 2) {
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                        aVarAddLocalEnvToBuilder.a(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                    }
                    cVarC = aVarAddLocalEnvToBuilder.b();
                } else {
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeaderDiff)) {
                        aVarAddLocalEnvToBuilder.a(ORANGE_REQ_HEADER_DIFF, GlobalOrange.reqOrangeHeaderDiff);
                    }
                    if (GlobalOrange.indexExceptionCheck && !TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                        aVarAddLocalEnvToBuilder.a(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                    }
                    cVarC = aVarAddLocalEnvToBuilder.b();
                }
            } else if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                c.a aVarAddLocalEnvToBuilder2 = addLocalEnvToBuilder(fVar.c().f());
                if (z13) {
                    aVarAddLocalEnvToBuilder2.f60495q = true;
                    aVarAddLocalEnvToBuilder2.f60482d.put(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                    cVarC = aVarAddLocalEnvToBuilder2.b();
                } else {
                    aVarAddLocalEnvToBuilder2.f60482d.put(ORANGE_REQ_HEADER, GlobalOrange.reqOrangeHeader);
                    cVarC = aVarAddLocalEnvToBuilder2.b();
                }
            }
            aVarA = new a() { // from class: com.taobao.orange.sync.NetworkInterceptor.1
                @Override // a4.a
                public void onDataReceiveSize(int i13, int i14, a3.a aVar2) {
                    ((k.f) fVar).a().onDataReceiveSize(i13, i14, aVar2);
                }

                @Override // a4.a
                public void onFinish(DefaultFinishEvent defaultFinishEvent) {
                    ((k.f) fVar).a().onFinish(defaultFinishEvent);
                }

                @Override // a4.a
                public void onResponseCode(int i13, final Map<String, List<String>> map) {
                    if (map != null) {
                        if (GlobalOrange.indexDiff > 0) {
                            if (GlobalOrange.indexExceptionCheck && map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER)) {
                                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            AndroidUtil.setThreadPriority();
                                            String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER);
                                            GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER;
                                            IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                        } catch (Throwable th2) {
                                            OLog.e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                        }
                                    }
                                });
                            } else if (map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER_DIFF)) {
                                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            AndroidUtil.setThreadPriority();
                                            String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER_DIFF);
                                            GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER_DIFF;
                                            IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                        } catch (Throwable th2) {
                                            OLog.e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                        }
                                    }
                                });
                            } else if (map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER)) {
                                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            AndroidUtil.setThreadPriority();
                                            String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER);
                                            GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER;
                                            IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                        } catch (Throwable th2) {
                                            OLog.e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                        }
                                    }
                                });
                            }
                        } else if (map.containsKey(NetworkInterceptor.ORANGE_RES_HEADER)) {
                            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        AndroidUtil.setThreadPriority();
                                        String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, NetworkInterceptor.ORANGE_RES_HEADER);
                                        GlobalOrange.indexResponseHeader = NetworkInterceptor.ORANGE_RES_HEADER;
                                        IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                    } catch (Throwable th2) {
                                        OLog.e(NetworkInterceptor.TAG, "intercept", th2, new Object[0]);
                                    }
                                }
                            });
                        }
                    }
                    ((k.f) fVar).a().onResponseCode(i13, map);
                }
            };
        }
        return fVar.b(cVarC, aVarA);
    }
}
