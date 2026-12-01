package com.taobao.message.msgboxtree.engine;

import aa0.z0;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.a;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FullExecuteInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean firstFlag;
    private TaskObserver firstObserver;

    @NonNull
    private IMSpan imSpan;
    private List<OperationRecorder> operationRecorderList;
    private BlockingQueue<Runnable> runnableQueue;
    private Stack<TraceItem> trace;
    private int traceId;

    public interface OperationFilter {
        boolean accept(OperationRecorder operationRecorder);
    }

    public static class OperationRecorder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        public static final String OP_COMPLETED = "completed";
        public static final String OP_ERROR = "error";
        public static final String OP_EXECUTE = "execute";
        public static final String OP_ON_DATA = "data";
        public static final String OP_ON_START = "onStart";
        public Object data;
        public String op;
        public long timeConsumes;

        @JSONField(serialize = false)
        public long timestamp = System.currentTimeMillis();
        public TraceItem traceItem;

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-503799971")) {
                return (String) iSurgeon.surgeon$dispatch("-503799971", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("OperationRecorder{traceItem=");
            sb.append(this.traceItem);
            sb.append(", op='");
            sb.append(this.op);
            sb.append("', timestamp=");
            sb.append(this.timestamp);
            sb.append(", timeConsumesMs=");
            return a.b(sb, this.timeConsumes / 1000, '}');
        }
    }

    public static class TraceItem {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String handleName;
        public Code target;
        public int taskHash;
        public String taskId;
        public String taskName;
        public int taskType;

        public TraceItem(String str, int i, String str2, Code code, int i2, String str3) {
            this.handleName = str;
            this.taskType = i;
            this.taskName = str2;
            this.target = code;
            this.taskHash = i2;
            this.taskId = str3;
        }

        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "172605136")) {
                return (String) iSurgeon.surgeon$dispatch("172605136", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TraceItem{handleName='");
            sb.append(this.handleName);
            sb.append("', taskType=");
            sb.append(this.taskType);
            sb.append(", taskName='");
            sb.append(this.taskName);
            sb.append("', target=");
            sb.append(this.target);
            sb.append(", taskHash=");
            sb.append(this.taskHash);
            sb.append(", taskId=");
            return z0.b(sb, this.taskId, '}');
        }
    }

    public FullExecuteInfo(boolean z, TaskObserver taskObserver, BlockingQueue<Runnable> blockingQueue, List<OperationRecorder> list, @NonNull IMSpan iMSpan) {
        this.firstFlag = true;
        this.trace = new Stack<>();
        this.operationRecorderList = d.b();
        this.firstFlag = z;
        this.firstObserver = taskObserver;
        this.runnableQueue = blockingQueue;
        this.traceId = hashCode();
        this.operationRecorderList = list;
        this.imSpan = iMSpan;
    }

    public List<OperationRecorder> getFilteredOperationRecordList(OperationFilter operationFilter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914875041")) {
            return (List) iSurgeon.surgeon$dispatch("-1914875041", new Object[]{this, operationFilter});
        }
        if (this.operationRecorderList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.operationRecorderList);
        if (operationFilter != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                OperationRecorder operationRecorder = (OperationRecorder) it.next();
                if (operationRecorder == null || !operationFilter.accept(operationRecorder)) {
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public TaskObserver getFirstObserver() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-338433099") ? (TaskObserver) iSurgeon.surgeon$dispatch("-338433099", new Object[]{this}) : this.firstObserver;
    }

    public IMSpan getImSpan() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1808306831") ? (IMSpan) iSurgeon.surgeon$dispatch("1808306831", new Object[]{this}) : this.imSpan;
    }

    public List<OperationRecorder> getOperationRecorderList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1189931420") ? (List) iSurgeon.surgeon$dispatch("-1189931420", new Object[]{this}) : this.operationRecorderList;
    }

    public BlockingQueue<Runnable> getRunnableQueue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2045562799") ? (BlockingQueue) iSurgeon.surgeon$dispatch("2045562799", new Object[]{this}) : this.runnableQueue;
    }

    public int getTraceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1020043865") ? ((Integer) iSurgeon.surgeon$dispatch("1020043865", new Object[]{this})).intValue() : this.traceId;
    }

    public Stack<TraceItem> getTraceStack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1451523702") ? (Stack) iSurgeon.surgeon$dispatch("-1451523702", new Object[]{this}) : this.trace;
    }

    public boolean isFirstFlag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "655563052") ? ((Boolean) iSurgeon.surgeon$dispatch("655563052", new Object[]{this})).booleanValue() : this.firstFlag;
    }

    public FullExecuteInfo(int i, boolean z, TaskObserver taskObserver, BlockingQueue<Runnable> blockingQueue, List<OperationRecorder> list, @NonNull IMSpan iMSpan) {
        this.firstFlag = true;
        this.trace = new Stack<>();
        Collections.synchronizedList(new ArrayList());
        this.firstFlag = z;
        this.firstObserver = taskObserver;
        this.runnableQueue = blockingQueue;
        this.traceId = i;
        this.operationRecorderList = list;
        this.imSpan = iMSpan;
    }
}
