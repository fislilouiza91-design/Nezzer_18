package com.taobao.message.opensdk.util;

import androidx.appcompat.view.menu.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ListUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface Comparator<E, T> {
        int compare(E e12, T t7);
    }

    public static <T> T getLast(List<T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1383186093")) {
            return (T) iSurgeon.surgeon$dispatch("-1383186093", new Object[]{list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (T) a.a(1, list);
    }

    public static <T> T getTop(List<T> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113465840")) {
            return (T) iSurgeon.surgeon$dispatch("-2113465840", new Object[]{list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <E, T> T linearFind(List<T> list, E e12, Comparator<E, T> comparator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-332299785")) {
            return (T) iSurgeon.surgeon$dispatch("-332299785", new Object[]{list, e12, comparator});
        }
        if (list == null || list.isEmpty() || e12 == null) {
            return null;
        }
        for (T t7 : list) {
            if (comparator.compare(e12, t7) == 0) {
                return t7;
            }
        }
        return null;
    }
}
