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

    public ItemArray(int i) {
        super(i);
    }

    public int addAfterLast(int i, @NonNull TypeData typeData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280039743")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1280039743", new Object[]{this, Integer.valueOf(i), typeData})).intValue();
        }
        int iFindLastTypePosition = findLastTypePosition(i) + 1;
        add(iFindLastTypePosition, typeData);
        return iFindLastTypePosition;
    }

    public int addAllType(int i, @NonNull List<? extends TypeData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673648185")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1673648185", new Object[]{this, Integer.valueOf(i), list})).intValue();
        }
        addAll(findLastTypePosition(i), list);
        return 0;
    }

    public int addBeforFirst(int i, @NonNull TypeData typeData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902436479")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1902436479", new Object[]{this, Integer.valueOf(i), typeData})).intValue();
        }
        int iFindFirstTypePosition = findFirstTypePosition(i);
        add(iFindFirstTypePosition, typeData);
        return iFindFirstTypePosition;
    }

    public int findFirstNotTypePosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866063085")) {
            return ((Integer) iSurgeon.surgeon$dispatch("866063085", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        for (int i2 = 0; i2 < size(); i2++) {
            if (i != get(i2).getDataType()) {
                return i2;
            }
        }
        return -1;
    }

    public int findFirstTypePosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123646990")) {
            return ((Integer) iSurgeon.surgeon$dispatch("123646990", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        for (int i2 = 0; i2 < size(); i2++) {
            if (i == get(i2).getDataType()) {
                return i2;
            }
        }
        return -1;
    }

    public int findLastNotTypePosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36395323")) {
            return ((Integer) iSurgeon.surgeon$dispatch("36395323", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (i != get(size).getDataType()) {
                return size;
            }
        }
        return -1;
    }

    public int findLastTypePosition(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996832640")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1996832640", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (i == get(size).getDataType()) {
                return size;
            }
        }
        return -1;
    }

    public boolean isEmptyOfType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971854681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("971854681", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return findFirstTypePosition(i) == -1;
    }

    public int removeAllAtPosition(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847052644")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-847052644", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        if (i2 > 0) {
            removeRange(i, i + i2);
        }
        return i2;
    }

    public int removeAllType(int i) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065284427")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1065284427", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        Iterator<TypeData> it = iterator();
        while (it.hasNext()) {
            if (it.next().getDataType() == i) {
                it.remove();
                i2++;
            }
        }
        return i2;
    }

    public int removeFirstType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538719130")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1538719130", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        int iFindFirstTypePosition = findFirstTypePosition(i);
        if (iFindFirstTypePosition == -1) {
            return -1;
        }
        remove(iFindFirstTypePosition);
        return iFindFirstTypePosition;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400185193")) {
            iSurgeon.surgeon$dispatch("400185193", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.removeRange(i, i2);
        }
    }

    public ItemArray() {
    }

    @Nullable
    /* JADX INFO: renamed from: getFirst, reason: merged with bridge method [inline-methods] */
    public TypeData m84getFirst() {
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
    public TypeData m85getLast() {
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
