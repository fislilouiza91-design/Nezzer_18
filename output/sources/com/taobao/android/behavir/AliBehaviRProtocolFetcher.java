package com.taobao.android.behavir;

import com.taobao.android.ObjectFetcher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliBehaviRProtocolFetcher {

    public static class Holder {
        private static final AbstractBehaviRProtocol INSTANCE = (AbstractBehaviRProtocol) ObjectFetcher.getObjectFromClassName(AbstractBehaviRProtocol.class, "com.taobao.android.behavir.BehaviR");

        private Holder() {
        }
    }

    public static AbstractBehaviRProtocol fetchBehaviRProtocol() {
        return Holder.INSTANCE;
    }
}
