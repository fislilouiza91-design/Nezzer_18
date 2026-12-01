package com.alibaba.aliexpress.painter.image.request;

import af.b;
import ef1.c;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SubDiskSceneConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, c> f10054a;

    @Target({ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface SubDiskScene {
    }

    static {
        HashMap<String, c> map = new HashMap<>();
        f10054a = map;
        map.put("scene_home_page_launch", af.c.b());
        map.put("gif_disCache", b.b());
    }
}
