package com.taobao.message.msgboxtree.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class Triple<F, S, T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final F first;
    private final S second;
    private final T third;

    public Triple(F f12, S s12, T t7) {
        this.first = f12;
        this.second = s12;
        this.third = t7;
    }

    public boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811012089")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1811012089", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        if (Objects.equals(this.first, triple.first) && Objects.equals(this.second, triple.second)) {
            return Objects.equals(this.third, triple.third);
        }
        return false;
    }

    public F getFirst() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1171645990") ? (F) iSurgeon.surgeon$dispatch("1171645990", new Object[]{this}) : this.first;
    }

    public S getSecond() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "880837336") ? (S) iSurgeon.surgeon$dispatch("880837336", new Object[]{this}) : this.second;
    }

    public T getThird() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1734011043") ? (T) iSurgeon.surgeon$dispatch("-1734011043", new Object[]{this}) : this.third;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-392362050")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-392362050", new Object[]{this})).intValue();
        }
        F f12 = this.first;
        int iHashCode = (f12 == null ? 0 : f12.hashCode()) * 31;
        S s12 = this.second;
        int iHashCode2 = (iHashCode + (s12 == null ? 0 : s12.hashCode())) * 31;
        T t7 = this.third;
        return iHashCode2 + (t7 != null ? t7.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "804876294")) {
            return (String) iSurgeon.surgeon$dispatch("804876294", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.first);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(this.second);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        return h.c(sb2, this.third, ')');
    }
}
