package com.braintreepayments.api;

import com.taobao.orange.OConstant;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f41111a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f41113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f41114d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f41117g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f41118h = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f41112b = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41115e = 30000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f41116f = 30000;

    public final void a(String str, String str2) {
        this.f41118h.put(str, str2);
    }

    public final URL b() throws MalformedURLException, URISyntaxException {
        if (this.f41111a.startsWith(OConstant.HTTP)) {
            return new URL(this.f41111a);
        }
        URI uri = new URL(this.f41112b).toURI();
        String path = uri.getPath();
        return uri.resolve(new File(new File(path), this.f41111a).getPath()).normalize().toURL();
    }
}
