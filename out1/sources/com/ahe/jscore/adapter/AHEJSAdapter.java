package com.ahe.jscore.adapter;

import com.ahe.jscore.adapter.navigator.INavigatorAdapter;
import com.ahe.jscore.adapter.storage.IStorageAdapter;
import com.ahe.jscore.adapter.track.ITrackAdapter;
import com.ahe.jscore.adapter.useragent.IUserAgentAdapter;
import com.ahe.jscore.sdk.AHEEnvironment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEJSAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static INavigatorAdapter getNavigatorAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096708996") ? (INavigatorAdapter) iSurgeon.surgeon$dispatch("-1096708996", new Object[0]) : AHEEnvironment.getConfig().getNavigatorAdapter();
    }

    public static IStorageAdapter getStorageAdapter(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1587320654") ? (IStorageAdapter) iSurgeon.surgeon$dispatch("1587320654", new Object[]{str}) : AHEEnvironment.getConfig().getStorageAdapter();
    }

    public static ITrackAdapter getTrackAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1526888568") ? (ITrackAdapter) iSurgeon.surgeon$dispatch("-1526888568", new Object[0]) : AHEEnvironment.getConfig().getTrackAdapter();
    }

    public static IUserAgentAdapter getUserAgentAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1660894279") ? (IUserAgentAdapter) iSurgeon.surgeon$dispatch("-1660894279", new Object[0]) : AHEEnvironment.getConfig().getUserAgentAdapter();
    }
}
