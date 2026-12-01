package com.taobao.message.ripple.segment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Segment implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long endTime;
    private Set<String> idSet;
    private long startTime;

    public Segment() {
        this.idSet = new HashSet();
    }

    public void addId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86929976")) {
            iSurgeon.surgeon$dispatch("-86929976", new Object[]{this, str});
        } else {
            this.idSet.add(str);
        }
    }

    public boolean contains(String str, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913843437")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1913843437", new Object[]{this, str, Long.valueOf(j12)})).booleanValue();
        }
        return this.idSet.contains(str) && j12 >= this.startTime && j12 <= this.endTime;
    }

    public long getEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-712141806") ? ((Long) iSurgeon.surgeon$dispatch("-712141806", new Object[]{this})).longValue() : this.endTime;
    }

    public Set<String> getIdSet() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1531099474") ? (Set) iSurgeon.surgeon$dispatch("-1531099474", new Object[]{this}) : this.idSet;
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1805675115") ? ((Long) iSurgeon.surgeon$dispatch("1805675115", new Object[]{this})).longValue() : this.startTime;
    }

    public void setEndTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921702362")) {
            iSurgeon.surgeon$dispatch("1921702362", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.endTime = j12;
        }
    }

    public void setStartTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690058335")) {
            iSurgeon.surgeon$dispatch("-1690058335", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.startTime = j12;
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004630236")) {
            return (String) iSurgeon.surgeon$dispatch("1004630236", new Object[]{this});
        }
        return "Segment{type=16843169, startTime=" + this.startTime + ", endTime=" + this.endTime + ", idSet=" + this.idSet + '}';
    }

    public void addId(Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1050766209")) {
            iSurgeon.surgeon$dispatch("1050766209", new Object[]{this, set});
        } else {
            set.addAll(set);
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Segment m190clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189716635")) {
            return (Segment) iSurgeon.surgeon$dispatch("1189716635", new Object[]{this});
        }
        Segment segment = new Segment();
        segment.startTime = this.startTime;
        segment.endTime = this.endTime;
        return segment;
    }

    public Segment(long j12, long j13, Set<String> set) {
        new HashSet();
        this.startTime = j12;
        this.endTime = j13;
        this.idSet = set;
    }
}
