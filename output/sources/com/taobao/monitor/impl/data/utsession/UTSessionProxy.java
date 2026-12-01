package com.taobao.monitor.impl.data.utsession;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTSessionProxy implements IUTSession {
    private static final UTSessionProxy instance = new UTSessionProxy();
    private IUTSession real = null;

    private UTSessionProxy() {
    }

    public static UTSessionProxy getInstance() {
        return instance;
    }

    @Override // com.taobao.monitor.impl.data.utsession.IUTSession
    public String getUtsid() {
        IUTSession iUTSession = this.real;
        return iUTSession == null ? "" : iUTSession.getUtsid();
    }

    public void setReal(IUTSession iUTSession) {
        this.real = iUTSession;
    }
}
