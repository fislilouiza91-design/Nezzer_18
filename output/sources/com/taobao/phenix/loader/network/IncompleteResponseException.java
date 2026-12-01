package com.taobao.phenix.loader.network;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class IncompleteResponseException extends NetworkResponseException {
    public IncompleteResponseException() {
        super(200, "Incomplete Response");
    }
}
