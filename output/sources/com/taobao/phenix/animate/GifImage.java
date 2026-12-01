package com.taobao.phenix.animate;

import com.taobao.pexode.Pexode;
import com.taobao.pexode.mimetype.DefaultMimeTypes;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GifImage {
    public static boolean isSupported() {
        return Pexode.canSupport(DefaultMimeTypes.GIF);
    }
}
