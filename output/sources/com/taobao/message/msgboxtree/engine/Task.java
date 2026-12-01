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

    public static <T> Task<T> obtain(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1979486092") ? (Task) iSurgeon.surgeon$dispatch("-1979486092", new Object[]{Integer.valueOf(i12)}) : obtain(i12, null, null, null);
    }

    private Task setData(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895170426")) {
            return (Task) iSurgeon.surgeon$dispatch("-895170426", new Object[]{this, t7});
        }
        this.mData = t7;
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

    private Task setType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118708705")) {
            return (Task) iSurgeon.surgeon$dispatch("-118708705", new Object[]{this, Integer.valueOf(i12)});
        }
        this.mType = i12;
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
        StringBuilder sb2 = new StringBuilder("Task{mType=");
        sb2.append(this.mType);
        sb2.append(", mTarget=");
        sb2.append(this.mTarget);
        sb2.append(", mData=");
        sb2.append(this.mData);
        sb2.append(", taskId='");
        sb2.append(this.taskId);
        sb2.append("', mTaskName='");
        return a0.b(sb2, this.mTaskName, "'}");
    }

    public static <T> Task<T> obtain(int i12, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-395070019") ? (Task) iSurgeon.surgeon$dispatch("-395070019", new Object[]{Integer.valueOf(i12), code}) : obtain(i12, null, code, null);
    }

    public static <T> Task<T> obtain(int i12, Tree tree, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508738321") ? (Task) iSurgeon.surgeon$dispatch("1508738321", new Object[]{Integer.valueOf(i12), tree, code}) : obtain(i12, tree, code, null);
    }

    public static <T> Task<T> obtain(int i12, Code code, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-312597991") ? (Task) iSurgeon.surgeon$dispatch("-312597991", new Object[]{Integer.valueOf(i12), code, t7}) : obtain(i12, null, code, t7);
    }

    public static <T> Task<T> obtain(int i12, Tree tree, Code code, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819655059")) {
            return (Task) iSurgeon.surgeon$dispatch("-1819655059", new Object[]{Integer.valueOf(i12), tree, code, t7});
        }
        Task<T> task = new Task<>();
        task.setType(i12);
        task.setTree(tree);
        task.setTarget(code);
        task.setData(t7);
        task.setTaskName(TaskHelper.getTaskName(i12));
        return task;
    }

    public static Task obtain(int i12, Code code, Task task) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1527331796") ? (Task) iSurgeon.surgeon$dispatch("1527331796", new Object[]{Integer.valueOf(i12), code, task}) : obtain(i12, task.getTree(), code, task.getData());
    }
}
