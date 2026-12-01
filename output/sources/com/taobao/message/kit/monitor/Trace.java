package com.taobao.message.kit.monitor;

import androidx.annotation.Keep;
import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Keep
public class Trace implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String KEY_START_NODE = "#";
    private static final long serialVersionUID = 1;
    public String id;
    public TraceListener listener;
    public boolean isFinish = false;
    public List<TraceNode> traceNodes = new ArrayList();
    public Set<String> successTriggers = new HashSet();
    public Set<String> failTriggers = new HashSet();

    public interface TraceError {
        String getCode();

        String getMsg();

        String getSubCode();
    }

    public interface TraceListener {
        void fail(Trace trace, String str, String str2, String str3);

        void success(Trace trace);
    }

    public Trace(TraceListener traceListener) {
        this.traceNodes.add(new TraceNode("#"));
        this.listener = traceListener;
    }

    public void fail(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101473307")) {
            iSurgeon.surgeon$dispatch("-101473307", new Object[]{this, str, str2, str3});
            return;
        }
        if (this.isFinish) {
            return;
        }
        this.isFinish = true;
        TraceListener traceListener = this.listener;
        if (traceListener != null) {
            traceListener.fail(this, str, str2, str3);
        }
    }

    public String formatTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24705153")) {
            return (String) iSurgeon.surgeon$dispatch("-24705153", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 1; i12 < this.traceNodes.size(); i12++) {
            sb2.append('[');
            int i13 = i12 - 1;
            sb2.append(this.traceNodes.get(i13).code);
            sb2.append('-');
            sb2.append(this.traceNodes.get(i12).code);
            sb2.append(']');
            sb2.append(String.valueOf(this.traceNodes.get(i12).startTime - this.traceNodes.get(i13).startTime));
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public void record(List<TraceNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893044187")) {
            iSurgeon.surgeon$dispatch("-1893044187", new Object[]{this, list});
        } else if (list != null) {
            this.traceNodes.addAll(list);
        }
    }

    public long relativeTime(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104653739")) {
            return ((Long) iSurgeon.surgeon$dispatch("1104653739", new Object[]{this, Integer.valueOf(i12)})).longValue();
        }
        if (this.traceNodes.isEmpty()) {
            return -1L;
        }
        return this.traceNodes.get(i12).startTime - this.traceNodes.get(0).startTime;
    }

    public void success() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341433058")) {
            iSurgeon.surgeon$dispatch("1341433058", new Object[]{this});
            return;
        }
        if (this.isFinish) {
            return;
        }
        this.isFinish = true;
        TraceListener traceListener = this.listener;
        if (traceListener != null) {
            traceListener.success(this);
        }
    }

    public long totalTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573151720")) {
            return ((Long) iSurgeon.surgeon$dispatch("573151720", new Object[]{this})).longValue();
        }
        if (this.traceNodes.isEmpty()) {
            return -1L;
        }
        return ((TraceNode) a.a(1, this.traceNodes)).startTime - this.traceNodes.get(0).startTime;
    }

    public void record(TraceNode traceNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501442917")) {
            iSurgeon.surgeon$dispatch("501442917", new Object[]{this, traceNode});
        } else {
            if (traceNode == null) {
                return;
            }
            this.traceNodes.add(traceNode);
        }
    }

    public void record(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200951294")) {
            iSurgeon.surgeon$dispatch("1200951294", new Object[]{this, str});
        } else {
            record(new TraceNode(str));
        }
    }

    public <T> void record(String str, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402979238")) {
            iSurgeon.surgeon$dispatch("-1402979238", new Object[]{this, str, t7});
        } else {
            record(new TraceNode(str, t7));
        }
    }
}
