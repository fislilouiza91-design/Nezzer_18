package com.uc.webview.internal.interfaces;

import android.graphics.Bitmap;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.annotations.Interface;
import com.uc.webview.export.extension.PrerenderHandler;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface IPrerenderHandler extends IExtender {
    void addPrerender(String str, String str2, int i12, int i13);

    void addPrerender(String str, String str2, Map<String, String> map, int i12, int i13);

    void cancelPrerender(String str);

    boolean commitPrerender(String str);

    boolean requestSnapshot(String str, Bitmap bitmap);

    void setPrerenderClient(PrerenderHandler.PrerenderClient prerenderClient);

    void setPrerenderType(int i12);
}
