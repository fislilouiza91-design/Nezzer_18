package com.uc.webview.internal.interfaces;

import com.uc.webview.base.annotations.Interface;
import com.uc.webview.export.DownloadListener;
import com.uc.webview.export.extension.StorageUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public abstract class DownloadExtensionListener implements DownloadListener {
    @Override // com.uc.webview.export.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j12) {
        throw new RuntimeException("browser should override onDownloadStartEx instead");
    }

    public void onDownloadStartEx(String str, String str2, String str3, String str4, String str5, long j12, boolean z12, boolean z13, String str6, String str7, ArrayList<String> arrayList) {
    }

    public void onDownloadStartEx(String str, String str2, String str3, String str4, String str5, long j12, boolean z12, boolean z13, String str6, String str7, ArrayList<String> arrayList, int i12) {
        StorageUtils.cancelCoreDownload(i12);
        onDownloadStartEx(str, str2, str3, str4, str5, j12, z12, z13, str6, str7, arrayList);
    }
}
