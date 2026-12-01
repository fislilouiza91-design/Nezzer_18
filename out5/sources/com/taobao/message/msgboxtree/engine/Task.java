package com.taobao.message.msgboxtree.engine;

import aq0.a0;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.tree.Tree;
import com.taobao.message.msgboxtree.util.TaskHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Task<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private T mData;
    private Code mTarget;
    private String mTaskName;

    @JSONField(serialize = false)
    private transient Tree mTree;
    private int mType;
    private String taskId;

    public static <T> Task<T> obtain(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979486092") ? (Task) iSurgeon.surgeon$dispatch("-1979486092", new Object[]{Integer.valueOf(i)}) : obtain(i, null, null, null);
    }

    private Task setData(T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895170426")) {
            return (Task) iSurgeon.surgeon$dispatch("-895170426", new Object[]{this, t});
        }
        this.mData = t;
        return this;
    }

    private Task setTarget(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584010322")) {
            return (Task) iSurgeon.surgeon$dispatch("-584010322", new Object[]{this, code});
        }
        this.mTarget = code;
        return this;
    }

    private Task setTaskName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1044878290")) {
            return (Task) iSurgeon.surgeon$dispatch("-1044878290", new Object[]{this, str});
        }
        this.mTaskName = str;
        return this;
    }

    private Task setTree(Tree tree) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432779614")) {
            return (Task) iSurgeon.surgeon$dispatch("432779614", new Object[]{this, tree});
        }
        this.mTree = tree;
        return this;
    }

    private Task setType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118708705")) {
            return (Task) iSurgeon.surgeon$dispatch("-118708705", new Object[]{this, Integer.valueOf(i)});
        }
        this.mType = i;
        return this;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597155712")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1597155712", new Object[]{this, obj})).booleanValue();
        }
        return this == obj;
    }

    public T getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-346402745") ? (T) iSurgeon.surgeon$dispatch("-346402745", new Object[]{this}) : this.mData;
    }

    public Code getTarget() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "605041391") ? (Code) iSurgeon.surgeon$dispatch("605041391", new Object[]{this}) : this.mTarget;
    }

    public String getTaskId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-764700533") ? (String) iSurgeon.surgeon$dispatch("-764700533", new Object[]{this}) : this.taskId;
    }

    public String getTaskName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-366921541") ? (String) iSurgeon.surgeon$dispatch("-366921541", new Object[]{this}) : this.mTaskName;
    }

    public Tree getTree() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "898364709") ? (Tree) iSurgeon.surgeon$dispatch("898364709", new Object[]{this}) : this.mTree;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-643810130") ? ((Integer) iSurgeon.surgeon$dispatch("-643810130", new Object[]{this})).intValue() : this.mType;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2101452087") ? ((Integer) iSurgeon.surgeon$dispatch("2101452087", new Object[]{this})).intValue() : super.hashCode();
    }

    public void setTaskId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668995251")) {
            iSurgeon.surgeon$dispatch("668995251", new Object[]{this, str});
        } else {
            this.taskId = str;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916104275")) {
            return (String) iSurgeon.surgeon$dispatch("-916104275", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Task{mType=");
        sb.append(this.mType);
        sb.append(", mTarget=");
        sb.append(this.mTarget);
        sb.append(", mData=");
        sb.append(this.mData);
        sb.append(", taskId='");
        sb.append(this.taskId);
        sb.append("', mTaskName='");
        return a0.b(sb, this.mTaskName, "'}");
    }

    public static <T> Task<T> obtain(int i, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-395070019") ? (Task) iSurgeon.surgeon$dispatch("-395070019", new Object[]{Integer.valueOf(i), code}) : obtain(i, null, code, null);
    }

    public static <T> Task<T> obtain(int i, Tree tree, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508738321") ? (Task) iSurgeon.surgeon$dispatch("1508738321", new Object[]{Integer.valueOf(i), tree, code}) : obtain(i, tree, code, null);
    }

    public static <T> Task<T> obtain(int i, Code code, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-312597991") ? (Task) iSurgeon.surgeon$dispatch("-312597991", new Object[]{Integer.valueOf(i), code, t}) : obtain(i, null, code, t);
    }

    public static <T> Task<T> obtain(int i, Tree tree, Code code, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819655059")) {
            return (Task) iSurgeon.surgeon$dispatch("-1819655059", new Object[]{Integer.valueOf(i), tree, code, t});
        }
        Task<T> task = new Task<>();
        task.setType(i);
        task.setTree(tree);
        task.setTarget(code);
        task.setData(t);
        task.setTaskName(TaskHelper.getTaskName(i));
        return task;
    }

    public static Task obtain(int i, Code code, Task task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1527331796") ? (Task) iSurgeon.surgeon$dispatch("1527331796", new Object[]{Integer.valueOf(i), code, task}) : obtain(i, task.getTree(), code, task.getData());
    }
}
