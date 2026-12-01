package com.taobao.tao.log.task;

import android.content.Context;
import android.os.Build;
import com.alibaba.aliexpress.android.search.core.ahe.holder.b;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.StartupRequest;
import com.taobao.android.tlog.protocol.model.request.base.LogRequestBase;
import com.taobao.metrickit.model.IDomainStorage;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.upload.UploaderInfo;
import com.taobao.tao.log.utils.TLogThreadPool;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StartUpRequestTask {
    private static String TAG = "TLOG.StartUpRequestTask";
    private static String dirName = "logStartUp";
    private static String fileName = "adapter.config";
    private static Integer min = 0;
    private static Integer max = 10000;
    private static Integer localSampling = 10000;

    private static Boolean defaultConfig() {
        int iIntValue = getRandom().intValue();
        return (iIntValue <= 0 || iIntValue > localSampling.intValue()) ? Boolean.FALSE : Boolean.TRUE;
    }

    public static void execute() {
        try {
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (isSendStartUp(TLogInitializer.getInstance().getContext(), TLogInitializer.getInstance().getAppVersion()).booleanValue()) {
                TLogThreadPool.getInstance().schedule(new b(lValueOf, 3), 5000L, TimeUnit.MILLISECONDS);
            } else {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：不发送启动事件");
            }
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e);
        }
    }

    private static String getLocalConfig(Context context) {
        StringBuilder sbA = m0.b.a(getStorePath(context));
        sbA.append(File.separator);
        sbA.append(fileName);
        String str = TLogUtils.read(sbA.toString());
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    private static String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return "-";
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_SEND, TAG, "启动事件：getLocalIpAddress 异常:" + e.getMessage());
            return "-";
        }
    }

    private static Integer getRandom() {
        return Integer.valueOf(min.intValue() + (new Random().nextInt(max.intValue()) % ((max.intValue() - min.intValue()) + 1)));
    }

    private static String getStorePath(Context context) {
        StringBuilder sbA = m0.b.a(context.getDir("tombstone", 0).getAbsolutePath());
        sbA.append(File.separator);
        sbA.append(dirName);
        String string = sbA.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdir();
        }
        return string;
    }

    private static Boolean isSendStartUp(Context context, String str) {
        String localConfig = getLocalConfig(context);
        if (localConfig == null) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：文件内容不存在，执行随机采样");
            return updateConfig(str, context, defaultConfig());
        }
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：采样内容存在：".concat(localConfig));
        String[] strArrSplit = localConfig.split(IDomainStorage.UNESCAPED_SEPARATOR);
        if (strArrSplit.length <= 1) {
            return Boolean.FALSE;
        }
        String str2 = strArrSplit[0];
        try {
            Boolean boolValueOf = Boolean.valueOf(strArrSplit[1]);
            if (str2.equals(str)) {
                return boolValueOf;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：版本号变更了，更新采样：".concat(localConfig));
            return updateConfig(str, context, defaultConfig());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$execute$0(Long l) {
        try {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：发送启动事件");
            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
            StartupRequest startupRequest = new StartupRequest();
            ((LogRequestBase) startupRequest).user = TLogInitializer.getInstance().getUserNick();
            ((LogRequestBase) startupRequest).appVersion = TLogInitializer.getInstance().getAppVersion();
            ((LogRequestBase) startupRequest).appKey = TLogInitializer.getInstance().getAppkey();
            ((LogRequestBase) startupRequest).appId = TLogInitializer.getInstance().getAppId();
            ((LogRequestBase) startupRequest).utdid = TLogInitializer.getUTDID();
            ((LogRequestBase) startupRequest).opCode = "RDWP_STARTUP";
            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
            String str = uploadInfo.type;
            ((LogRequestBase) startupRequest).tokenType = str;
            if (str.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
            }
            ((LogRequestBase) startupRequest).tokenInfo = uploadTokenInfo;
            startupRequest.osPlatform = "android";
            startupRequest.osVersion = Build.VERSION.RELEASE;
            startupRequest.brand = Build.BRAND;
            startupRequest.deviceModel = Build.MODEL;
            startupRequest.ip = getLocalIpAddress();
            startupRequest.clientTime = l;
            RequestResult requestResultBuild = startupRequest.build();
            if (requestResultBuild != null) {
                SendMessage.send(TLogInitializer.getInstance().getContext(), requestResultBuild, Boolean.TRUE);
            }
        } catch (Exception e) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e);
        }
    }

    private static Boolean serverConfig(Integer num) {
        Integer random = getRandom();
        if (num == null) {
            return defaultConfig();
        }
        if (num.equals(0)) {
            return Boolean.FALSE;
        }
        return (random.intValue() <= 0 || random.intValue() > num.intValue()) ? Boolean.FALSE : Boolean.TRUE;
    }

    private static synchronized Boolean updateConfig(String str, Context context, Boolean bool) {
        writeToLocalConfig(context, str + IDomainStorage.SEPARATOR + bool);
        return bool;
    }

    public static void updateSample(Integer num) {
        if (num == null) {
            return;
        }
        localSampling = num;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：收到服务端采样配置,更新采样：" + num);
        updateConfig(TLogInitializer.getInstance().getAppVersion(), TLogInitializer.getInstance().getContext(), serverConfig(num));
    }

    private static void writeToLocalConfig(Context context, String str) {
        StringBuilder sbA = m0.b.a(getStorePath(context));
        sbA.append(File.separator);
        sbA.append(fileName);
        TLogUtils.write(sbA.toString(), str);
    }
}
