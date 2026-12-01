package com.lazada.msg.ui.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ItemArray extends ArrayList<TypeData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 2697325068339843291L;

    public ItemArray(int i12) {
        super(i12);
    }

    public int addAfterLast(int i12, @NonNull TypeData typeData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280039743")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1280039743", new Object[]{this, Integer.valueOf(i12), typeData})).intValue();
        }
        int iFindLastTypePosition = findLastTypePosition(i12) + 1;
        add(iFindLastTypePosition, typeData);
        return iFindLastTypePosition;
    }

    public int addAllType(int i12, @NonNull List<? extends TypeData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673648185")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1673648185", new Object[]{this, Integer.valueOf(i12), list})).intValue();
        }
        addAll(findLastTypePosition(i12), list);
        return 0;
    }

    public int addBeforFirst(int i12, @NonNull TypeData typeData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902436479")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1902436479", new Object[]{this, Integer.valueOf(i12), typeData})).intValue();
        }
        int iFindFirstTypePosition = findFirstTypePosition(i12);
        add(iFindFirstTypePosition, typeData);
        return iFindFirstTypePosition;
    }

    public int findFirstNotTypePosition(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866063085")) {
            return ((Integer) iSurgeon.surgeon$dispatch("866063085", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        for (int i13 = 0; i13 < size(); i13++) {
            if (i12 != get(i13).getDataType()) {
                return i13;
            }
        }
        return -1;
    }

    public int findFirstTypePosition(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123646990")) {
            return ((Integer) iSurgeon.surgeon$dispatch("123646990", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        for (int i13 = 0; i13 < size(); i13++) {
            if (i12 == get(i13).getDataType()) {
                return i13;
            }
        }
        return -1;
    }

    public int findLastNotTypePosition(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36395323")) {
            return ((Integer) iSurgeon.surgeon$dispatch("36395323", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (i12 != get(size).getDataType()) {
                return size;
            }
        }
        return -1;
    }

    public int findLastTypePosition(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996832640")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1996832640", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (i12 == get(size).getDataType()) {
                return size;
            }
        }
        return -1;
    }

    public boolean isEmptyOfType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971854681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("971854681", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        return findFirstTypePosition(i12) == -1;
    }

    public int removeAllAtPosition(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847052644")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-847052644", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        if (i13 > 0) {
            removeRange(i12, i12 + i13);
        }
        return i13;
    }

    public int removeAllType(int i12) {
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065284427")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1065284427", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        Iterator<TypeData> it = iterator();
        while (it.hasNext()) {
            if (it.next().getDataType() == i12) {
                it.remove();
                i13++;
            }
        }
        return i13;
    }

    public int removeFirstType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538719130")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1538719130", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        int iFindFirstTypePosition = findFirstTypePosition(i12);
        if (iFindFirstTypePosition == -1) {
            return -1;
        }
        remove(iFindFirstTypePosition);
        return iFindFirstTypePosition;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400185193")) {
            iSurgeon.surgeon$dispatch("400185193", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.removeRange(i12, i13);
        }
    }

    public ItemArray() {
    }

    @Nullable
    /* JADX INFO: renamed from: getFirst, reason: merged with bridge method [inline-methods] */
    public TypeData m165getFirst() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294130600")) {
            return (TypeData) iSurgeon.surgeon$dispatch("1294130600", new Object[]{this});
        }
        if (size() > 0) {
            return get(0);
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getLast, reason: merged with bridge method [inline-methods] */
    public TypeData m166getLast() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934427264")) {
            return (TypeData) iSurgeon.surgeon$dispatch("-1934427264", new Object[]{this});
        }
        int size = size();
        if (size > 0) {
            return get(size - 1);
        }
        return null;
    }

    public ItemArray(Collection<? extends TypeData> collection) {
        super(collection);
    }
}
