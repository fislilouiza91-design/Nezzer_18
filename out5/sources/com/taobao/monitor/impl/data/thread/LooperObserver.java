package com.taobao.monitor.impl.data.thread;

import android.annotation.TargetApi;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.c;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@TargetApi(29)
public class LooperObserver implements Looper.Observer {
    private static final int MAX_RECORD_SIZE = 200;
    public static final int NANOS_PER_MS = 1000000;
    private static boolean PRINT_EVERY_MSG_NODE = false;
    private static boolean REMOVE_LOOPER_OBSERVER_CLUSTER = false;
    private static final String TAG = "LooperObserver";
    static LooperObserver sLooperObserver;
    private MsgRecordNode currMsgNode;
    private MsgRecordNode recordHead;
    private MsgRecordNode recordTail;
    private final Object wrappedObserver;
    private final Thread mainThread = Looper.getMainLooper().getThread();
    private int recordSize = 0;

    public static class MsgRecordNode {
        static final int ASYNC = 6;
        static final int FREEZE = 5;
        static final int HUGE = 2;
        static final int HUGE_THRESHOLD = 100000000;
        static final int IDLE = 3;
        static final int KEY = 4;
        private static final int MAX_POOL_SIZE = 100;
        static final int NORMAL = 1;
        private static MsgRecordNode sPool;
        private static int sPoolSize;
        private static final Object sPoolSync = new Object();
        String callback;
        Exception exception;
        public MsgRecordNode next;
        public MsgRecordNode pre;
        String target;
        long startNanoTime = -1;
        long endNanoTime = -1;
        long wallDuration = 0;
        long startThreadTime = -1;
        long endThreadTime = -1;
        long cpuDuration = 0;
        int type = 1;
        int what = -1;
        long when = -1;
        int count = 0;
        boolean background = false;
        boolean asynchronous = false;

        private MsgRecordNode() {
        }

        public static MsgRecordNode obtain() {
            synchronized (sPoolSync) {
                try {
                    MsgRecordNode msgRecordNode = sPool;
                    if (msgRecordNode == null) {
                        return new MsgRecordNode();
                    }
                    sPool = msgRecordNode.next;
                    msgRecordNode.next = null;
                    msgRecordNode.pre = null;
                    sPoolSize--;
                    return msgRecordNode;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void recycle() {
            this.startNanoTime = 0L;
            this.endNanoTime = 0L;
            this.wallDuration = 0L;
            this.startThreadTime = 0L;
            this.endThreadTime = 0L;
            this.cpuDuration = 0L;
            this.type = 1;
            this.what = 0;
            this.when = 0L;
            this.target = null;
            this.callback = null;
            this.exception = null;
            this.count = 0;
            this.background = false;
            this.asynchronous = false;
            synchronized (sPoolSync) {
                try {
                    int i = sPoolSize;
                    if (i < 100) {
                        this.next = sPool;
                        sPool = this;
                        sPoolSize = i + 1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public MsgRecordNode shadowClone() {
            MsgRecordNode msgRecordNodeObtain = obtain();
            msgRecordNodeObtain.startNanoTime = this.startNanoTime;
            msgRecordNodeObtain.endNanoTime = this.endNanoTime;
            msgRecordNodeObtain.wallDuration = this.wallDuration;
            msgRecordNodeObtain.startThreadTime = this.startThreadTime;
            msgRecordNodeObtain.endThreadTime = this.endThreadTime;
            msgRecordNodeObtain.cpuDuration = this.cpuDuration;
            msgRecordNodeObtain.type = this.type;
            msgRecordNodeObtain.what = this.what;
            msgRecordNodeObtain.when = this.when;
            msgRecordNodeObtain.target = this.target;
            msgRecordNodeObtain.callback = this.callback;
            msgRecordNodeObtain.exception = this.exception;
            msgRecordNodeObtain.count = this.count;
            msgRecordNodeObtain.background = this.background;
            msgRecordNodeObtain.asynchronous = this.asynchronous;
            return msgRecordNodeObtain;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MsgRecordNode{startNanoTime=");
            sb.append(this.startNanoTime / 1000000);
            sb.append(", endNanoTime=");
            sb.append(this.endNanoTime / 1000000);
            sb.append(", wallDuration=");
            sb.append(this.wallDuration / 1000000);
            sb.append(", startThreadTime=");
            sb.append(this.startThreadTime);
            sb.append(", endThreadTime=");
            sb.append(this.endThreadTime);
            sb.append(", cpuDuration=");
            sb.append(this.cpuDuration);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", what=");
            sb.append(this.what);
            sb.append(", when=");
            sb.append(this.when);
            sb.append(", target='");
            sb.append(this.target);
            sb.append("', callback='");
            sb.append(this.callback);
            sb.append("', exception=");
            sb.append(this.exception);
            sb.append(", count=");
            sb.append(this.count);
            sb.append(", background=");
            sb.append(this.background);
            sb.append(", asynchronous=");
            return c.c(sb, this.asynchronous, '}');
        }
    }

    static {
        try {
            REMOVE_LOOPER_OBSERVER_CLUSTER = new File("/data/local/tmp/.apm/.removeLooperObserverCluster").exists();
            PRINT_EVERY_MSG_NODE = new File("/data/local/tmp/.apm/.printEveryMsgNode").exists();
        } catch (Exception e) {
            e.printStackTrace();
            REMOVE_LOOPER_OBSERVER_CLUSTER = false;
            PRINT_EVERY_MSG_NODE = false;
        }
    }

    public LooperObserver(Object obj) {
        this.wrappedObserver = obj;
    }

    private void addRecordNode2Head(@NonNull MsgRecordNode msgRecordNode) {
        if (PRINT_EVERY_MSG_NODE) {
            msgRecordNode.toString();
        }
        MsgRecordNode msgRecordNode2 = this.recordHead;
        msgRecordNode.next = msgRecordNode2;
        if (msgRecordNode2 != null) {
            msgRecordNode2.pre = msgRecordNode;
        }
        this.recordHead = msgRecordNode;
        if (this.recordTail == null) {
            this.recordTail = msgRecordNode;
        }
        int i = this.recordSize;
        int i2 = i + 1;
        this.recordSize = i2;
        if (i2 > 200) {
            MsgRecordNode msgRecordNode3 = this.recordTail;
            MsgRecordNode msgRecordNode4 = msgRecordNode3.pre;
            this.recordTail = msgRecordNode4;
            msgRecordNode3.pre = null;
            msgRecordNode4.next = null;
            this.recordSize = i;
            msgRecordNode3.recycle();
        }
    }

    private void fillEndInfo(MsgRecordNode msgRecordNode, Message message, Exception exc) {
        if (msgRecordNode == null) {
            return;
        }
        long jNanoTime = System.nanoTime();
        msgRecordNode.endNanoTime = jNanoTime;
        msgRecordNode.wallDuration = jNanoTime - msgRecordNode.startNanoTime;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        msgRecordNode.endThreadTime = jCurrentThreadTimeMillis;
        msgRecordNode.cpuDuration = jCurrentThreadTimeMillis - msgRecordNode.startThreadTime;
        if (msgRecordNode.wallDuration >= 100000000 || REMOVE_LOOPER_OBSERVER_CLUSTER) {
            msgRecordNode.type = 2;
        }
        if (message.isAsynchronous()) {
            msgRecordNode.type = 6;
            msgRecordNode.asynchronous = message.isAsynchronous();
        }
        if (msgRecordNode.type != 1) {
            msgRecordNode.what = message.what;
            msgRecordNode.when = message.getWhen();
            msgRecordNode.target = message.getTarget() == null ? null : message.getTarget().getClass().getName();
            Runnable callback = message.getCallback();
            msgRecordNode.callback = callback != null ? callback.getClass().getName() : null;
        }
        msgRecordNode.exception = exc;
        msgRecordNode.count++;
    }

    public static MsgRecordNode find(long j, long j2) {
        LooperObserver looperObserver = sLooperObserver;
        if (looperObserver == null || !DynamicConstants.needLooperObserver) {
            return null;
        }
        MsgRecordNode msgRecordNode = looperObserver.recordHead;
        if (REMOVE_LOOPER_OBSERVER_CLUSTER) {
            logRecord(msgRecordNode);
        }
        MsgRecordNode msgRecordNode2 = null;
        MsgRecordNode msgRecordNode3 = null;
        while (msgRecordNode != null) {
            long j3 = msgRecordNode.startNanoTime;
            if ((j3 <= j && j < msgRecordNode.endNanoTime) || ((j3 < j2 && j2 <= msgRecordNode.endNanoTime) || (j < j3 && msgRecordNode.endNanoTime < j2))) {
                MsgRecordNode msgRecordNodeShadowClone = msgRecordNode.shadowClone();
                msgRecordNodeShadowClone.next = null;
                msgRecordNodeShadowClone.pre = null;
                if (msgRecordNode3 == null) {
                    msgRecordNode2 = msgRecordNodeShadowClone;
                    msgRecordNode3 = msgRecordNode2;
                } else {
                    msgRecordNode3.next = msgRecordNodeShadowClone;
                    msgRecordNode3 = msgRecordNodeShadowClone;
                }
            }
            msgRecordNode = msgRecordNode.next;
        }
        return msgRecordNode2;
    }

    @Keep
    public static void init() {
        try {
            for (Field field : (Field[]) Class.class.getDeclaredMethod("getDeclaredFields", new Class[0]).invoke(Looper.class, new Object[0])) {
                if ("sObserver".equals(field.getName())) {
                    field.setAccessible(true);
                    LooperObserver looperObserver = (LooperObserver) Class.forName(LooperObserver.class.getName()).getConstructor(Object.class).newInstance(field.get(null));
                    field.set(null, looperObserver);
                    sLooperObserver = looperObserver;
                }
            }
            field = null;
            field.setAccessible(true);
            LooperObserver looperObserver2 = (LooperObserver) Class.forName(LooperObserver.class.getName()).getConstructor(Object.class).newInstance(field.get(null));
            field.set(null, looperObserver2);
            sLooperObserver = looperObserver2;
        } catch (Exception e) {
            DataLoggerUtils.log(TAG, e);
        }
    }

    private static void logRecord(MsgRecordNode msgRecordNode) {
        StringBuilder sb = new StringBuilder();
        while (msgRecordNode != null) {
            sb.append(msgRecordNode);
            sb.append("\n");
            msgRecordNode = msgRecordNode.next;
        }
        DataLoggerUtils.log(TAG, sb);
    }

    private void record(MsgRecordNode msgRecordNode) {
        if (msgRecordNode == null) {
            return;
        }
        int i = msgRecordNode.type;
        if (i == 2) {
            addRecordNode2Head(msgRecordNode);
            return;
        }
        MsgRecordNode msgRecordNode2 = this.recordHead;
        if (msgRecordNode2 != null && msgRecordNode2.type == 1 && i == 1) {
            long j = msgRecordNode2.wallDuration;
            if (j <= 100000000 && msgRecordNode2.background == msgRecordNode.background) {
                msgRecordNode2.endNanoTime = msgRecordNode.endNanoTime;
                msgRecordNode2.endThreadTime = msgRecordNode.endThreadTime;
                msgRecordNode2.what = -1;
                msgRecordNode2.when = -1L;
                msgRecordNode2.target = null;
                msgRecordNode2.callback = null;
                msgRecordNode2.exception = null;
                msgRecordNode2.wallDuration = j + msgRecordNode.wallDuration;
                msgRecordNode2.cpuDuration += msgRecordNode.cpuDuration;
                msgRecordNode2.count++;
                msgRecordNode.recycle();
                return;
            }
        }
        addRecordNode2Head(msgRecordNode);
    }

    private void wrappedDispatchingThrewException(Object obj, Message message, Exception exc) {
        Object obj2 = this.wrappedObserver;
        if (obj2 == null) {
            return;
        }
        try {
            for (Method method : (Method[]) Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]).invoke(Class.forName("android.os.Looper$Observer"), new Object[0])) {
                if ("dispatchingThrewException".equals(method.getName())) {
                    method.setAccessible(true);
                    method.invoke(obj2, obj, message, exc);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Object wrappedMessageDispatchStarting() {
        Object obj = this.wrappedObserver;
        if (obj == null) {
            return null;
        }
        try {
            for (Method method : (Method[]) Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]).invoke(Class.forName("android.os.Looper$Observer"), new Object[0])) {
                if ("messageDispatchStarting".equals(method.getName())) {
                    method.setAccessible(true);
                    return method.invoke(obj, new Object[0]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void wrappedMessageDispatched(Object obj, Message message) {
        Object obj2 = this.wrappedObserver;
        if (obj2 == null) {
            return;
        }
        try {
            for (Method method : (Method[]) Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]).invoke(Class.forName("android.os.Looper$Observer"), new Object[0])) {
                if ("messageDispatched".equals(method.getName())) {
                    method.setAccessible(true);
                    method.invoke(obj2, obj, message);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Keep
    public void dispatchingThrewException(Object obj, Message message, Exception exc) {
        if (DynamicConstants.needLooperObserver && Thread.currentThread() == this.mainThread) {
            fillEndInfo(this.currMsgNode, message, exc);
            record(this.currMsgNode);
            this.currMsgNode = null;
        }
        wrappedDispatchingThrewException(obj, message, exc);
    }

    @Keep
    public Object messageDispatchStarting() {
        if (DynamicConstants.needLooperObserver && Thread.currentThread() == this.mainThread) {
            MsgRecordNode msgRecordNodeObtain = MsgRecordNode.obtain();
            this.currMsgNode = msgRecordNodeObtain;
            msgRecordNodeObtain.startNanoTime = System.nanoTime();
            this.currMsgNode.startThreadTime = SystemClock.currentThreadTimeMillis();
            this.currMsgNode.background = GlobalStats.isBackground;
        }
        return wrappedMessageDispatchStarting();
    }

    @Keep
    public void messageDispatched(Object obj, Message message) {
        if (DynamicConstants.needLooperObserver && Thread.currentThread() == this.mainThread) {
            fillEndInfo(this.currMsgNode, message, null);
            record(this.currMsgNode);
            this.currMsgNode = null;
        }
        wrappedMessageDispatched(obj, message);
    }
}
