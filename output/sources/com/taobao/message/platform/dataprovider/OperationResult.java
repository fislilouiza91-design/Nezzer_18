package com.taobao.message.platform.dataprovider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OperationResult<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<Operation<T>> list;
    private int type;

    public OperationResult() {
        this.list = new ArrayList();
    }

    public void add(OperationResult<T> operationResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944799339")) {
            iSurgeon.surgeon$dispatch("-1944799339", new Object[]{this, operationResult});
        } else {
            if (operationResult.type != this.type) {
                throw new IllegalArgumentException("operationResult type != type");
            }
            this.list.addAll(operationResult.list);
        }
    }

    public List<Operation<T>> getList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1210039811") ? (List) iSurgeon.surgeon$dispatch("1210039811", new Object[]{this}) : this.list;
    }

    public int getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-144056421") ? ((Integer) iSurgeon.surgeon$dispatch("-144056421", new Object[]{this})).intValue() : this.type;
    }

    public OperationResult(Operation<T> operation) {
        this(-1, operation);
    }

    public OperationResult(int i12, Operation<T> operation) {
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        this.type = i12;
        arrayList.add(operation);
    }

    public OperationResult(int i12, List<Operation<T>> list) {
        new ArrayList();
        this.type = i12;
        this.list = list;
    }
}
