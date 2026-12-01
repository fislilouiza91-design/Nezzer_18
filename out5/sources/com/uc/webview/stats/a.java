package com.uc.webview.stats;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("bfcache_v2", new g());
        map.put("prerender_v0", new a1());
        map.put("bkpg", new k());
        map.put("wpk_pv", new g2());
        map.put("block_subres", new m());
        map.put("v8aot", new y1());
        map.put("v8cachecheck", new a2());
        map.put("v8stat", new c2());
        map.put("snapsh_load", new s1());
        map.put("snapsh_init", new q1());
        map.put("snapsh_creat", new o1());
        map.put("proc_stats2", new c1());
        map.put("jsi", new i0());
        map.put("keyword_hyperlink_expose", new m0());
        map.put("keyword_hyperlink_click", new k0());
        map.put("sdkpv", new g1());
        map.put("sdksat", new i1());
        map.put("sdksus", new k1());
        map.put("sdkfs", new e1());
        map.put("lottie_stats", new o0());
        map.put("canvas_stats", new o());
        map.put("pr_stats", new y0());
        map.put("ac_stats", new c());
        map.put("media_stats", new q0());
        map.put("webrtc_stats", new e2());
        map.put("pinch_zoom", new w0());
        map.put("auto_fill", new e());
        map.put("pass_fail", new s0());
        map.put("pass_fill", new u0());
        map.put("embed_req", new c0());
        map.put("capture_stat", new q());
        map.put("core_errpage", new u());
        map.put("ext_img", new e0());
        map.put("u4cpns", new u1());
        map.put("fea_s", new g0());
        map.put("css_s", new a0());
        map.put("und_s", new w1());
        map.put("con_s", new s());
        map.put("bfcache_w", new i());
        map.put("cre_tpmk", new w());
        map.put("cre_use", new y());
        map.put("shader_cache", new m1());
    }
}
