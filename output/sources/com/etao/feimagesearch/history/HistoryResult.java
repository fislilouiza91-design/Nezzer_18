package com.etao.feimagesearch.history;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HistoryResult implements sx1.a, Serializable {
    public boolean networkAvailable = true;
    public Map<Long, AuctionItemVO> resultData;

    public class a implements Comparator<Long> {
        @Override // java.util.Comparator
        public final int compare(Long l12, Long l13) {
            return l12.compareTo(l13);
        }
    }

    public class b implements Comparator<Long> {
        @Override // java.util.Comparator
        public final int compare(Long l12, Long l13) {
            return l13.compareTo(l12);
        }
    }

    public void removeItemByPosition(int i12) {
        Map<Long, AuctionItemVO> map = this.resultData;
        if (map == null || map.isEmpty()) {
            return;
        }
        int i13 = 0;
        for (Map.Entry<Long, AuctionItemVO> entry : sortMapByKeyAsc(this.resultData).entrySet()) {
            if (i13 == i12) {
                this.resultData.remove(entry.getKey());
            }
            i13++;
        }
    }

    public Map<Long, AuctionItemVO> sortMapByKeyAsc(Map<Long, AuctionItemVO> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(new a());
        treeMap.putAll(map);
        return treeMap;
    }

    public Map<Long, AuctionItemVO> sortMapByKeyDesc(Map<Long, AuctionItemVO> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        TreeMap treeMap = new TreeMap(new b());
        treeMap.putAll(map);
        return treeMap;
    }
}
