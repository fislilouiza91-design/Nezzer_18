package com.taobao.message.ripple.segment;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.type.FetchType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInbox {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final boolean CHECK_SINGLE = false;
    public static final int DEFAULT_TYPE = 0;
    private String mKey;
    private ReadWriteLock mReadWriteLock;
    private Map<Integer, List<Segment>> mType2SegmentListMap;
    private String mVersion;

    public static class Info {
        public String key;
        public Map<Integer, List<Segment>> type2SegmentListMap;
        public String version;

        private Info() {
        }
    }

    public MixInbox() {
        this.mReadWriteLock = new ReentrantReadWriteLock();
        this.mKey = "";
        this.mType2SegmentListMap = new HashMap();
    }

    private boolean addSegmentImpl(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578737400")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1578737400", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        if (this.mType2SegmentListMap.get(Integer.valueOf(i12)) == null) {
            this.mType2SegmentListMap.put(Integer.valueOf(i12), new ArrayList());
        }
        addSegment(this.mType2SegmentListMap.get(Integer.valueOf(i12)), segment);
        return true;
    }

    private boolean appendSegmentImpl(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575133093")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1575133093", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        List<Segment> list = this.mType2SegmentListMap.get(Integer.valueOf(i12));
        if (list == null) {
            this.mType2SegmentListMap.put(Integer.valueOf(i12), new ArrayList());
        } else if (!list.isEmpty()) {
            Segment segment2 = (Segment) a.a(1, list);
            segment = segment.m190clone();
            segment.setStartTime(Math.min(segment2.getStartTime(), segment.getStartTime()));
        }
        addSegment(this.mType2SegmentListMap.get(Integer.valueOf(i12)), segment);
        return true;
    }

    public static MixInbox create(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1265099400") ? (MixInbox) iSurgeon.surgeon$dispatch("1265099400", new Object[]{str, str2}) : new MixInbox(str, str2, new HashMap(8));
    }

    public static MixInbox createWithJSON(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550455520")) {
            return (MixInbox) iSurgeon.surgeon$dispatch("-550455520", new Object[]{str});
        }
        Info info = (Info) JSON.parseObject(str, Info.class);
        return new MixInbox(info.version, info.key, info.type2SegmentListMap);
    }

    private boolean isContainSegment(long j12, long j13, long j14, long j15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096714806")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2096714806", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14), Long.valueOf(j15)})).booleanValue();
        }
        return j12 <= j14 && j13 >= j15;
    }

    private boolean isContainSegmentImpl(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156896993")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1156896993", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        return (segment == null || findSegment(i12, segment.getStartTime(), segment.getEndTime()) == null) ? false : true;
    }

    private boolean isSegmentCross(long j12, long j13, long j14, long j15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089264536")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2089264536", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14), Long.valueOf(j15)})).booleanValue();
        }
        return j13 >= j14 && j12 <= j15;
    }

    private void lockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2013741402")) {
            iSurgeon.surgeon$dispatch("2013741402", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().lock();
        }
    }

    private void lockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1318828891")) {
            iSurgeon.surgeon$dispatch("1318828891", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().lock();
        }
    }

    private Segment mergeSegment(Segment segment, @Nullable Segment segment2, @Nullable Segment segment3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722069076")) {
            return (Segment) iSurgeon.surgeon$dispatch("-1722069076", new Object[]{this, segment, segment2, segment3});
        }
        long startTime = segment.getStartTime();
        long endTime = segment.getEndTime();
        if (segment2 != null) {
            startTime = segment.getStartTime() < segment2.getStartTime() ? segment.getStartTime() : segment2.getStartTime();
        }
        if (segment3 != null) {
            endTime = segment.getEndTime() > segment3.getEndTime() ? segment.getEndTime() : segment3.getEndTime();
        }
        Segment segment4 = new Segment();
        segment4.setStartTime(startTime);
        segment4.setEndTime(endTime);
        segment4.getIdSet().addAll(segment.getIdSet());
        if (segment2 != null) {
            segment4.getIdSet().addAll(segment2.getIdSet());
        }
        if (segment3 != null) {
            segment4.getIdSet().addAll(segment3.getIdSet());
        }
        return segment4;
    }

    private void unlockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782051233")) {
            iSurgeon.surgeon$dispatch("782051233", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    private void unlockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791139316")) {
            iSurgeon.surgeon$dispatch("1791139316", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    public boolean addSegment(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300959544")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("300959544", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        lockWrite();
        try {
            return addSegmentImpl(i12, segment);
        } finally {
            unlockWrite();
        }
    }

    public boolean appendSegment(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1887000987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1887000987", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        lockWrite();
        try {
            return appendSegmentImpl(i12, segment);
        } finally {
            unlockWrite();
        }
    }

    @Nullable
    public Segment findSegment(int i12, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191667852")) {
            return (Segment) iSurgeon.surgeon$dispatch("-1191667852", new Object[]{this, Integer.valueOf(i12), Long.valueOf(j12)});
        }
        lockRead();
        try {
            return findSegment(i12, j12, j12);
        } finally {
            unlockRead();
        }
    }

    public String getKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "441095886") ? (String) iSurgeon.surgeon$dispatch("441095886", new Object[]{this}) : this.mKey;
    }

    @Nullable
    public List<Segment> getSegmentList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-149162105") ? (List) iSurgeon.surgeon$dispatch("-149162105", new Object[]{this}) : this.mType2SegmentListMap.get(0);
    }

    public String getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-250319673") ? (String) iSurgeon.surgeon$dispatch("-250319673", new Object[]{this}) : this.mVersion;
    }

    public boolean replaceSegment(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "206811659")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("206811659", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        lockWrite();
        try {
            this.mType2SegmentListMap.remove(Integer.valueOf(i12));
            return addSegmentImpl(i12, segment);
        } finally {
            unlockWrite();
        }
    }

    public String toJSONString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368415623")) {
            return (String) iSurgeon.surgeon$dispatch("-368415623", new Object[]{this});
        }
        lockRead();
        try {
            Info info = new Info();
            info.key = this.mKey;
            info.version = this.mVersion;
            info.type2SegmentListMap = this.mType2SegmentListMap;
            return JSON.toJSONString(info);
        } finally {
            unlockRead();
        }
    }

    public boolean isContainSegment(int i12, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009145951")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2009145951", new Object[]{this, Integer.valueOf(i12), segment})).booleanValue();
        }
        lockRead();
        try {
            return isContainSegmentImpl(i12, segment);
        } finally {
            unlockRead();
        }
    }

    private MixInbox(String str, String str2, Map<Integer, List<Segment>> map) {
        this.mReadWriteLock = new ReentrantReadWriteLock();
        this.mVersion = str;
        this.mKey = str2;
        if (map != null) {
            this.mType2SegmentListMap = map;
        }
    }

    private boolean addSegment(@NonNull List<Segment> list, Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-816688168")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-816688168", new Object[]{this, list, segment})).booleanValue();
        }
        if (segment == null) {
            return false;
        }
        int i12 = -1;
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            if (isSegmentCross(list.get(i14).getStartTime(), list.get(i14).getEndTime(), segment.getStartTime() - 1, segment.getEndTime() + 1)) {
                if (i12 < 0) {
                    i12 = i14;
                }
                i13++;
            }
        }
        if (i12 >= 0) {
            int i15 = (i12 + i13) - 1;
            Segment segmentMergeSegment = mergeSegment(segment, i12 >= 0 ? list.get(i12) : null, i15 < list.size() ? list.get(i15) : null);
            while (i15 >= i12 && i15 >= 0) {
                list.remove(i15);
                i15--;
            }
            list.add(i12 >= 0 ? i12 : 0, segmentMergeSegment);
        } else if (!list.isEmpty() && segment.getEndTime() < list.get(0).getStartTime()) {
            list.add(0, segment);
        } else {
            list.add(segment);
        }
        return true;
    }

    public Segment findSegment(int i12, FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112546938")) {
            return (Segment) iSurgeon.surgeon$dispatch("-112546938", new Object[]{this, Integer.valueOf(i12), fetchType});
        }
        lockRead();
        try {
            List<Segment> list = this.mType2SegmentListMap.get(Integer.valueOf(i12));
            if (list.isEmpty()) {
                return null;
            }
            if (FetchType.FetchTypeNew.equals(fetchType)) {
                return list.get(list.size() - 1);
            }
            return list.get(0);
        } finally {
            unlockRead();
        }
    }

    @Nullable
    private Segment findSegment(int i12, long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101374324")) {
            return (Segment) iSurgeon.surgeon$dispatch("-101374324", new Object[]{this, Integer.valueOf(i12), Long.valueOf(j12), Long.valueOf(j13)});
        }
        List<Segment> list = this.mType2SegmentListMap.get(Integer.valueOf(i12));
        if (list == null) {
            return null;
        }
        for (Segment segment : list) {
            if (isContainSegment(segment.getStartTime(), segment.getEndTime(), j12, j13)) {
                return segment;
            }
        }
        return null;
    }
}
