package com.lazada.msg.ui.component.messageflow.message.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class NullFilterConcurrentHashMap<K, V> extends ConcurrentHashMap<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public V put(K k12, V v12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1592006929")) {
            return (V) iSurgeon.surgeon$dispatch("1592006929", new Object[]{this, k12, v12});
        }
        if (k12 == null) {
            return null;
        }
        return v12 == null ? (V) super.remove(k12) : (V) super.put(k12, v12);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853740101")) {
            iSurgeon.surgeon$dispatch("853740101", new Object[]{this, map});
            return;
        }
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                if (entry.getValue() == null) {
                    super.remove(entry.getKey());
                } else {
                    super.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k12, V v12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22009369")) {
            return (V) iSurgeon.surgeon$dispatch("-22009369", new Object[]{this, k12, v12});
        }
        if (k12 == null) {
            return null;
        }
        return v12 == null ? (V) super.remove(k12) : (V) super.putIfAbsent(k12, v12);
    }
}
