package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PhenixEvent {
    protected PhenixTicket ticket;
    String url;

    public PhenixEvent(PhenixTicket phenixTicket) {
        this.ticket = phenixTicket;
    }

    public PhenixTicket getTicket() {
        return this.ticket;
    }

    public String getUrl() {
        return this.url;
    }

    public void setTicket(PhenixTicket phenixTicket) {
        this.ticket = phenixTicket;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public PhenixEvent(String str, PhenixTicket phenixTicket) {
        this.url = str;
        this.ticket = phenixTicket;
    }
}
