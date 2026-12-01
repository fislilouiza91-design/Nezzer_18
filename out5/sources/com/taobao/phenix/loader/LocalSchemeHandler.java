package com.taobao.phenix.loader;

import com.taobao.phenix.entity.ResponseData;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface LocalSchemeHandler {
    ResponseData handleScheme(String str) throws IOException;

    boolean isSupported(String str);
}
