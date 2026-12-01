package com.taobao.tao.messagekit.core.utils;

import android.taobao.windvane.embed.a;
import android.util.Log;
import androidx.annotation.NonNull;
import com.taobao.tao.messagekit.core.model.Package;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MsgLog {
    private static final String PREFIX = "MESSAGES_";
    private static ILog log;

    public interface ILog {
        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void v(String str, String str2);

        void w(String str, String str2);
    }

    private static String assembleThrowableMessage(Throwable th2, Object... objArr) {
        return buildString(objArr) + '\n' + Log.getStackTraceString(th2);
    }

    private static String buildString(Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        if (objArr != null) {
            for (Object obj : objArr) {
                sb2.append("|");
                sb2.append(obj);
            }
        }
        return sb2.toString();
    }

    public static void d(String str, @NonNull Package r18) {
        d(str, null, "msg:", Integer.valueOf(r18.sysCode), "biz:", Integer.valueOf(r18.msg.bizCode()), "topic:", r18.msg.topic(), "mqtt:", Integer.valueOf(r18.msg.msgType()), "type:", Integer.valueOf(r18.msg.type()), "subType:", Integer.valueOf(r18.msg.subType()), "ack:", Boolean.valueOf(r18.msg.needACK()), "router:", r18.msg.routerId(), "usr", r18.msg.userId(), "qos", Byte.valueOf(r18.msg.qosLevel()), "tag", r18.tag, "mid:", r18.msg.getID(), "dataid", r18.dataId, "source", Integer.valueOf(r18.dataSourceType));
    }

    public static void e(String str, Object... objArr) {
        e(str, null, objArr);
    }

    public static void i(String str, Object... objArr) {
        i(str, null, objArr);
    }

    public static boolean isDebug() {
        return true;
    }

    public static void setLog(ILog iLog) {
        log = iLog;
    }

    public static void v(String str, Object... objArr) {
        v(str, null, objArr);
    }

    public static void w(String str, Object... objArr) {
        w(str, null, objArr);
    }

    public static void e(String str, Throwable th2, Object... objArr) {
        ILog iLog = log;
        if (iLog != null) {
            iLog.e(a.c(PREFIX, str), assembleThrowableMessage(th2, objArr));
        }
    }

    public static void i(String str, Throwable th2, Object... objArr) {
        ILog iLog = log;
        if (iLog != null) {
            iLog.i(a.c(PREFIX, str), assembleThrowableMessage(th2, objArr));
        }
    }

    public static void v(String str, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!isDebug() || (iLog = log) == null) {
            return;
        }
        iLog.v(a.c(PREFIX, str), assembleThrowableMessage(th2, objArr));
    }

    public static void w(String str, Throwable th2, Object... objArr) {
        ILog iLog = log;
        if (iLog != null) {
            iLog.w(a.c(PREFIX, str), assembleThrowableMessage(th2, objArr));
        }
    }

    public static void d(String str, Object... objArr) {
        d(str, null, objArr);
    }

    public static void d(String str, Throwable th2, Object... objArr) {
        ILog iLog;
        if (!isDebug() || (iLog = log) == null) {
            return;
        }
        iLog.d(a.c(PREFIX, str), assembleThrowableMessage(th2, objArr));
    }
}
