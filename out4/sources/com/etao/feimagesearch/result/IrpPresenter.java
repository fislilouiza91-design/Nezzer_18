package com.etao.feimagesearch.result;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.imagesearch.irp.IrpActivity;
import com.etao.feimagesearch.history.AuctionItemVO;
import com.etao.feimagesearch.model.IrpPageConfig;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.model.ModelConstant;
import com.etao.feimagesearch.model.PhotoFrom;
import com.etao.feimagesearch.ui.CornerView;
import com.etao.feimagesearch.ui.DetectView;
import com.etao.feimagesearch.ui.IntelliLoadingView;
import com.google.android.gms.internal.fido.d0;
import com.google.android.gms.internal.fido.k0;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.trade.event.EventConstants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IrpPresenter implements ig1.a.InterfaceC0089a {
    public static Bitmap C;
    public Bitmap a;
    public com.etao.feimagesearch.result.c b;
    public IrpActivity.c c;
    public n d;
    public IrpParamModel e;
    public l f;
    public IrpPageConfig g;
    public eg1.e h;
    public final bg1.a i;
    public String j;
    public ShowType k;
    public volatile boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public com.aliexpress.module.imagesearch.irp.a p;
    public final a q;
    public eg1.k r;
    public final Handler s;
    public final Handler t;

    @NonNull
    public com.etao.feimagesearch.result.d u;
    public k v;
    public final c w;
    public final d x;
    public final e y;
    public static final String z = IrpParamModel.DEFAULT_JS_URL;
    public static final String A = IrpParamModel.DEFAULT_H5_URL;
    public static final HashMap B = new HashMap();

    public enum ShowType {
        FULL,
        HALF
    }

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            xf1.f.a.g(n.d, "CloseResultPageBackPressed", xf1.f.a(new String[0]));
            com.etao.feimagesearch.result.c cVar = IrpPresenter.this.b;
            if (cVar.g) {
                return;
            }
            if (!cVar.h) {
                IrpActivity.c cVar2 = cVar.a;
                if (!cVar2.f()) {
                    cVar2.g();
                }
            }
            cVar.h = true;
        }
    }

    public class b implements Handler.Callback {
        public b() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            IrpPresenter irpPresenter = IrpPresenter.this;
            if (i == 30000) {
                eg1.k kVar = irpPresenter.r;
                kVar.getClass();
                kVar.c.post(new eg1.i(kVar, System.currentTimeMillis()));
                Object obj = message.obj;
                if (obj != null && (obj instanceof HashMap)) {
                    HashMap map = (HashMap) obj;
                    String str = (String) map.get("tfsKey");
                    String str2 = (String) map.get("url");
                    if (TextUtils.isEmpty(str2)) {
                        irpPresenter.c();
                        irpPresenter.u.b(-6, "(30023)", irpPresenter.x, irpPresenter.w, irpPresenter.y);
                    } else {
                        Object obj2 = irpPresenter.f.a;
                        irpPresenter.j = str;
                        irpPresenter.h(str);
                    }
                    Activity activityB = irpPresenter.c.b();
                    String value = irpPresenter.e.getPhotoFrom().getValue();
                    Map<String, String> jsExtraParams = irpPresenter.e.getJsExtraParams();
                    if (activityB != null && !TextUtils.isEmpty(str2)) {
                        AuctionItemVO auctionItemVO = new AuctionItemVO();
                        auctionItemVO.picPath = Uri.parse(str2);
                        auctionItemVO.photofrom = value;
                        if (jsExtraParams != null) {
                            auctionItemVO.mExtraJSKV = new HashMap(jsExtraParams);
                        }
                        new cg1.a(activityB, auctionItemVO).execute(new Void[0]);
                    }
                }
            } else {
                if (i == 30001) {
                    irpPresenter.c();
                    Object obj3 = message.obj;
                    e eVar = irpPresenter.y;
                    if (obj3 == null || !obj3.equals("20060")) {
                        irpPresenter.u.b(-6, "(30020)", irpPresenter.x, irpPresenter.w, eVar);
                    } else {
                        com.etao.feimagesearch.result.d dVar = irpPresenter.u;
                        if (!dVar.b.isFinishing()) {
                            AlertDialog alertDialog = dVar.c;
                            if (alertDialog != null && alertDialog.isShowing()) {
                                dVar.c.dismiss();
                            }
                            AlertDialog alertDialogA = hg1.d.a(dVar.b, "", "当前上传用户数量过多，请稍后重试".concat("(30021)"), "确定", eVar, null, null);
                            dVar.c = alertDialogA;
                            alertDialogA.show();
                        }
                    }
                    irpPresenter.r.h = true;
                    return true;
                }
                switch (i) {
                    case EventConstants.EVENT_ID_BASE_DETAIL /* 20000 */:
                        irpPresenter.l();
                        return true;
                    case 20001:
                        irpPresenter.c();
                        irpPresenter.u.b(message.arg1, "(30014)", irpPresenter.x, irpPresenter.w, irpPresenter.y);
                        return true;
                    case 20002:
                        Bitmap bitmap = irpPresenter.h.d;
                        if (bitmap != null) {
                            irpPresenter.v.e(bitmap);
                            irpPresenter.a = bitmap;
                            return true;
                        }
                        break;
                    case 20003:
                        JSONObject jSONObject = (JSONObject) message.obj;
                        eg1.k kVar2 = irpPresenter.r;
                        kVar2.getClass();
                        kVar2.c.post(new eg1.i(kVar2, System.currentTimeMillis()));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("scene", "initialItems");
                        jSONObject2.put("result", jSONObject);
                        JSONObject jSONObject3 = new JSONObject();
                        if (irpPresenter.e.getJsExtraParams() != null) {
                            jSONObject3.putAll(irpPresenter.e.getJsExtraParams());
                        }
                        irpPresenter.a(jSONObject3);
                        bg1.a aVar = irpPresenter.v.q.c;
                        jSONObject2.put("searchParams", jSONObject3);
                        com.aliexpress.module.imagesearch.irp.a aVar2 = irpPresenter.v.v;
                        if (aVar2 != null) {
                            aVar2.c(jSONObject2);
                            break;
                        }
                    default:
                        return false;
                }
            }
            return true;
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
            dialogInterface.dismiss();
            IrpPresenter irpPresenter = IrpPresenter.this;
            Handler handler = irpPresenter.s;
            if (handler != null) {
                handler.postDelayed(new m(irpPresenter), 30000L);
            }
            irpPresenter.v.f(irpPresenter.e.getIntelliHint(), irpPresenter.e.isIntelliDetect());
            if (!TextUtils.isEmpty(irpPresenter.j)) {
                irpPresenter.f();
            } else {
                irpPresenter.p();
                irpPresenter.f();
            }
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            d0.a.b(IrpPresenter.this.c.b());
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            IrpPresenter irpPresenter = IrpPresenter.this;
            if (irpPresenter.c.f()) {
                return;
            }
            irpPresenter.b.b();
        }
    }

    public IrpPresenter() {
        bg1.a aVar = new bg1.a();
        float f = ag1.a.b / 2.0f;
        float f2 = ag1.a.c / 2.0f;
        new RectF(0.5f - f, 0.5f - f2, f + 0.5f, f2 + 0.5f);
        this.i = aVar;
        this.j = null;
        this.k = null;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.q = new a();
        this.s = new Handler();
        this.t = new Handler(new b());
        this.w = new c();
        this.x = new d();
        this.y = new e();
    }

    public static String d(RectF rectF, int i, int i2) {
        if (rectF == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        float f = i;
        sb.append((int) (rectF.left * f));
        sb.append(Constants.Symbol.COMMA);
        sb.append((int) (rectF.right * f));
        sb.append(Constants.Symbol.COMMA);
        float f2 = i2;
        sb.append((int) (rectF.top * f2));
        sb.append(Constants.Symbol.COMMA);
        sb.append((int) (rectF.bottom * f2));
        return sb.toString();
    }

    public void a(JSONObject jSONObject) {
    }

    public final void c() {
        this.l = false;
        this.m = false;
        this.n = false;
        this.v.d();
        eg1.e eVar = this.h;
        if (eVar != null) {
            eVar.e.set(false);
        }
    }

    public void e(com.etao.feimagesearch.result.c cVar, IrpActivity.c cVar2, n nVar, IrpParamModel irpParamModel, l lVar, IrpPageConfig irpPageConfig) {
        this.c = cVar2;
        this.b = cVar;
        this.d = nVar;
        this.e = irpParamModel;
        this.f = lVar;
        this.g = irpPageConfig;
        k kVar = new k(this.c.b(), this, this.p);
        this.v = kVar;
        if (this.g != null) {
            kVar.u = false;
        }
        bg1.a aVar = this.i;
        kVar.s = aVar;
        bg1.b bVar = kVar.q;
        if (bVar != null) {
            bVar.c = aVar;
            bVar.a.setDetectResultModel(aVar);
        }
        if (this.e.getPicUrl() != null && (this.e.getPhotoFrom() == PhotoFrom.Values.OPE || this.e.isRemotePic())) {
            this.j = yf1.b.a(this.e.getPicUrl().toString());
        }
        this.u = new com.etao.feimagesearch.result.d(this.c.b(), irpParamModel);
        eg1.e eVar = new eg1.e(am1.d.b.a(), irpParamModel, this.t);
        this.h = eVar;
        eVar.k = this.r;
        Bitmap bitmap = C;
        if (bitmap != null) {
            eVar.d = bitmap;
            eVar.o = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x0170  */
    public final void f() throws Throwable {
        String str;
        String strA;
        char c2;
        ig1.a aVar;
        ig1.a aVar2;
        HashMap<String, String> map;
        String path;
        Cursor cursorQuery;
        String string;
        String strEncode;
        String str2 = IrpParamModel.WEEX_BUNDLE;
        IrpPageConfig irpPageConfig = this.g;
        if (irpPageConfig == null) {
            if (IrpParamModel.sEnableXSearchList) {
                strA = IrpParamModel.DEFAULT_XSL_URL;
            } else {
                strA = zf1.b.a("irpJsUrl", "");
                if (TextUtils.isEmpty(strA)) {
                    xf1.f.a.g(n.d, "irpJsOrangeFallback", xf1.f.a(new String[0]));
                    strA = z;
                }
            }
            str = A;
            String strA2 = zf1.b.a("irpWebUrl", str);
            if (!TextUtils.isEmpty(strA2)) {
                str = strA2;
            }
            if (this.e.isGarbageRecognize()) {
                strA = zf1.b.a("garbageJsUrl", "https://market.m.taobao.com/app/s-nx-page/imagesearch_rubbish/p/imagesearch_rubbish?wh_weex=true");
                if (TextUtils.isEmpty(strA)) {
                    xf1.f.a.g(n.d, "irpJsOrangeFallback", xf1.f.a(new String[0]));
                    strA = "https://market.m.taobao.com/app/s-nx-page/imagesearch_rubbish/p/imagesearch_rubbish?wh_weex=true";
                }
                str = null;
            }
        } else {
            String str3 = irpPageConfig.weexUrl;
            str = irpPageConfig.h5Url;
            xf1.e.a("Irp Using PageConfig, jsUrl=%s \n webUrl=%s", str3, str);
            strA = str3;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("innative", "1", "biz_type", "pai");
        mapA.put("pltv", "1");
        mapA.put("bgcolor_support", "1");
        mapA.put("cat", (String) this.f.a);
        PhotoFrom photoFrom = this.e.getPhotoFrom();
        PhotoFrom.Values values = PhotoFrom.Values.ALBUM;
        mapA.put(ModelConstant.KEY_PHOTO_FROM, photoFrom.getArg());
        mapA.put(ModelConstant.KEY_PSSOURCE, this.e.getPssource());
        HashMap map2 = new HashMap();
        map2.put(com.taobao.accs.common.Constants.KEY_TTID, am1.d.b.e());
        map2.put("utd_id", am1.d.b.f(this.c.b()));
        mapA.putAll(map2);
        if (this.e.getPicUrl() == null || TextUtils.isEmpty(this.e.getPicUrl().toString()) || this.e.isRemotePic()) {
            c2 = 0;
        } else {
            Activity activityB = this.c.b();
            String string2 = this.e.getPicUrl().toString();
            if (TextUtils.isEmpty(string2)) {
                strEncode = "";
                c2 = 0;
            } else {
                Uri uri = Uri.parse(string2);
                if (uri.getScheme() == null) {
                    path = string2;
                } else if (TextUtils.equals(uri.getScheme(), MonitorCacheEvent.CACHE_FILE)) {
                    path = uri.getPath();
                } else if (TextUtils.equals(uri.getScheme(), "content")) {
                    try {
                        cursorQuery = MediaStore.Images.Media.query(activityB.getContentResolver(), uri, new String[]{"_data"}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (!cursorQuery.moveToFirst() || cursorQuery.getCount() == 0) {
                                    string = "";
                                } else {
                                    string = cursorQuery.getString(0);
                                }
                            } catch (Exception unused) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                path = "";
                            } catch (Throwable th) {
                                th = th;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        } else {
                            string = "";
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        path = string;
                    } catch (Exception unused2) {
                        cursorQuery = null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorQuery = null;
                    }
                } else {
                    path = null;
                }
                if (TextUtils.isEmpty(path)) {
                    strEncode = "";
                    c2 = 0;
                } else {
                    try {
                        org.json.JSONObject jSONObject = new org.json.JSONObject();
                        jSONObject.put("path", path);
                        ExifInterface exifInterface = new ExifInterface(path);
                        String attribute = exifInterface.getAttribute("Make");
                        if (TextUtils.isEmpty(attribute)) {
                            c2 = 0;
                        } else {
                            c2 = 0;
                            try {
                                jSONObject.put("manufacturer", attribute);
                            } catch (Throwable unused3) {
                                strEncode = "";
                            }
                        }
                        String attribute2 = exifInterface.getAttribute("Model");
                        if (!TextUtils.isEmpty(attribute2)) {
                            jSONObject.put("device", attribute2);
                        }
                        String attribute3 = exifInterface.getAttribute("ImageWidth");
                        if (!TextUtils.isEmpty(attribute3)) {
                            jSONObject.put("width", attribute3);
                        }
                        String attribute4 = exifInterface.getAttribute("ImageLength");
                        if (!TextUtils.isEmpty(attribute4)) {
                            jSONObject.put("height", attribute4);
                        }
                        if (exifInterface.getLatLong(new float[2])) {
                            jSONObject.put("GPS", "true");
                        } else {
                            jSONObject.put("GPS", "false");
                        }
                        strEncode = URLEncoder.encode(jSONObject.toString(), "UTF-8");
                    } catch (Throwable unused4) {
                        c2 = 0;
                    }
                }
            }
            if (!TextUtils.isEmpty(strEncode)) {
                mapA.put("meta_info", strEncode);
            }
        }
        mapA.putAll(this.e.getExtraParams());
        IrpPageConfig irpPageConfig2 = this.g;
        if (irpPageConfig2 != null && (map = irpPageConfig2.args) != null) {
            Object[] objArr = new Object[1];
            objArr[c2] = map.toString();
            xf1.e.a("Irp Add PageConfig Args: %s", objArr);
            mapA.putAll(this.g.args);
        }
        gr0.a.a aVar3 = com.twitter.sdk.android.core.models.e.a;
        mapA.put("rainbow", aVar3 != null ? aVar3.a() : "");
        b(mapA);
        String strA3 = hg1.f.a(str, mapA);
        String strA4 = hg1.f.a(strA, mapA);
        mapA.put("_wx_tpl=", strA4);
        String strA5 = hg1.f.a(hg1.f.a(str2, mapA), B);
        Object[] objArr2 = new Object[1];
        objArr2[c2] = strA5;
        xf1.e.a("bundleUrl %s", objArr2);
        Object[] objArr3 = new Object[1];
        objArr3[c2] = strA4;
        xf1.e.a("jsUrl %s", objArr3);
        Object[] objArr4 = new Object[1];
        objArr4[c2] = String.valueOf(this.e.isGarbageRecognize());
        xf1.e.a("isGarbage %s", objArr4);
        IrpPageConfig irpPageConfig3 = this.g;
        if (irpPageConfig3 == null) {
            k kVar = this.v;
            boolean zEquals = "true".equals(zf1.b.a("irpForceDegree", "false"));
            if (kVar.v == null && (aVar2 = kVar.o) != null) {
                aVar2.b(strA4, strA3, strA5, zEquals);
            }
        } else {
            k kVar2 = this.v;
            boolean z2 = irpPageConfig3.degrade;
            if (kVar2.v == null && (aVar = kVar2.o) != null) {
                aVar.b(strA4, strA3, strA5, z2);
            }
        }
        k kVar3 = this.v;
        String str4 = this.j;
        String arg = photoFrom.getArg();
        ig1.a aVar4 = kVar3.o;
        if (aVar4 != null && !TextUtils.isEmpty(str4) && aVar4.e != null) {
            JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("scene", "initial", "tfskey", str4);
            jSONObjectB.put(ModelConstant.KEY_PHOTO_FROM, arg);
            JSONObject jSONObject2 = aVar4.k;
            if (jSONObject2 != null) {
                jSONObjectB.putAll(jSONObject2);
            }
        }
        this.l = false;
        this.m = false;
        this.n = false;
        Handler handler = this.s;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new m(this), 30000L);
    }

    public final void g() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.v.getClass();
        q(70);
        this.k = ShowType.FULL;
        k kVar = this.v;
        kVar.m.appearAnim(true);
        kVar.d();
    }

    public final void h(String str) {
        HashMap<String, String> map;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.j = str;
        if (this.m) {
            HashMap mapB = androidx.appcompat.widget.k.b("tfskey", str);
            if (this.e.getJsExtraParams() != null) {
                mapB.putAll(this.e.getJsExtraParams());
            }
            bg1.a aVar = this.v.q.c;
            IrpPageConfig irpPageConfig = this.g;
            if (irpPageConfig != null && (map = irpPageConfig.args) != null) {
                mapB.putAll(map);
            }
            xf1.e.a("notifySRPTFSKey extra: %s", mapB);
            this.v.a("ImageSearch.result.setSearchParams", mapB);
            this.n = true;
        }
    }

    public void i() {
        if (!this.o) {
            xf1.f.a.g(n.d, "CloseResultPageClicked", xf1.f.a(new String[0]));
        }
        this.b.b();
    }

    public final void j() {
        k kVar = this.v;
        Activity activity = kVar.a;
        activity.setContentView(2131559212);
        kVar.c = (FirstChildOffsetView) activity.findViewById(2131365484);
        kVar.d = (ImageView) activity.findViewById(2131365485);
        kVar.g = (CornerView) activity.findViewById(2131362971);
        kVar.e = kVar.c.findViewById(2131364985);
        kVar.f = kVar.c.findViewById(2131362831);
        kVar.h = (RelativeLayout) activity.findViewById(2131364914);
        kVar.i = (IntelliLoadingView) activity.findViewById(2131363960);
        kVar.j = activity.findViewById(2131364919);
        ScrollInterceptView scrollInterceptView = (ScrollInterceptView) activity.findViewById(2131366926);
        kVar.m = scrollInterceptView;
        int iB = com.google.android.play.core.splitinstall.internal.p.b(254.0f);
        String strA = zf1.b.a("irpDownContentHeight", "");
        if (!TextUtils.isEmpty(strA)) {
            try {
                iB = com.google.android.play.core.splitinstall.internal.p.b(Integer.parseInt(strA));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        scrollInterceptView.setDownContentHeight(iB);
        kVar.l = activity.findViewById(2131362597);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(2131364912);
        com.etao.feimagesearch.ui.e eVar = new com.etao.feimagesearch.ui.e();
        eVar.a = 14;
        eVar.b = 18;
        eVar.h = viewGroup;
        kVar.p = eVar;
        bg1.b bVar = new bg1.b();
        DetectView detectView = (DetectView) activity.findViewById(2131363084);
        bVar.a = detectView;
        detectView.setEditable(true);
        detectView.setDrawShadow(true);
        detectView.setDrawOtherPart(true);
        kVar.q = bVar;
        bg1.a aVar = kVar.s;
        bVar.c = aVar;
        bVar.a.setDetectResultModel(aVar);
        LinearLayout linearLayout = (LinearLayout) activity.findViewById(2131363749);
        kVar.k = linearLayout;
        o oVar = new o(activity, linearLayout);
        kVar.n = oVar;
        kVar.k.addView(oVar.d);
        com.aliexpress.module.imagesearch.irp.a aVar2 = kVar.v;
        if (aVar2 == null) {
            ig1.a aVar3 = new ig1.a();
            aVar3.h = true;
            aVar3.j = IrpParamModel.sEnableMuise;
            aVar3.b = activity;
            aVar3.a = new FrameLayout(activity);
            aVar3.i = IrpParamModel.sEnableXSearchList;
            kVar.o = aVar3;
            kVar.m.setStateProvider(new com.etao.feimagesearch.result.e(kVar));
        } else {
            kVar.m.setStateProvider(new f(kVar));
        }
        kVar.m.setOffsetCallback(new g(kVar));
        if (aVar2 == null && kVar.o != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
            layoutParams.weight = 1.0f;
            FrameLayout frameLayout = kVar.o.a;
            frameLayout.setBackgroundColor(-1);
            kVar.k.addView(frameLayout, layoutParams);
        }
        kVar.l.setOnClickListener(kVar);
        bg1.b bVar2 = kVar.q;
        bVar2.b = kVar;
        bVar2.a.setCallback(bVar2);
        kVar.c.addOnLayoutChangeListener(new h(kVar));
        kVar.m.addOnLayoutChangeListener(new i(kVar));
        kVar.n.e = new j(kVar);
        ig1.a aVar4 = kVar.o;
        if (aVar4 != null) {
            aVar4.g = kVar.b;
        }
        this.v.e(C);
        this.a = C;
        this.v.g.setData(null);
        o();
        C = null;
    }

    public void k() {
        this.v.f(this.e.getIntelliHint(), this.e.isIntelliDetect());
        f();
        eg1.e eVar = this.h;
        int i = eVar.n + 1;
        eVar.n = i;
        new Thread(new eg1.b(eVar, i), "SearchResultImage.initTask").start();
    }

    public void l() {
        eg1.a.b("InitImage");
        if (this.e.getPicUrl() == null || !(this.e.getPhotoFrom() == PhotoFrom.Values.OPE || this.e.isRemotePic())) {
            p();
            return;
        }
        String strA = yf1.b.a(this.e.getPicUrl().toString());
        this.j = strA;
        h(strA);
    }

    public void m(Map<String, String> map) {
        xf1.f.a.k(this.c.b(), map);
    }

    public final void n(RectF rectF) {
        bg1.a aVar = this.v.q.c;
        eg1.e eVar = this.h;
        if (eVar.d == null) {
            return;
        }
        float fC = eVar.c();
        float fB = this.h.b();
        rectF.set(rectF.left / fC, rectF.top / fB, rectF.right / fC, rectF.bottom / fB);
        int i = (int) fC;
        int i2 = (int) fB;
        this.v.e.setVisibility(8);
        this.v.b().setVisibility(0);
        this.v.b().setImageSourceDetectRect(new Rect(0, 0, i, i2));
        this.v.b().setImageSourceRect(new Rect(0, 0, i, i2));
        if (this.v.b().getCurrentRect() != null) {
            this.v.b().updateRectWithAnim(rectF, true, 1);
        } else {
            this.v.b().updateRectWithAnim(rectF, true, 2);
        }
        this.v.q.a.invalidate();
    }

    public final void o() {
        HashMap map = zf1.b.a;
        gr0.a.a aVar = com.twitter.sdk.android.core.models.e.a;
        if ("enable".equals(aVar == null ? "" : aVar.b()) || this.e.getPhotoFrom() == PhotoFrom.Values.SCAN) {
            if (this.n) {
                xf1.f.a.g(n.d, "TooLateDetectResult", xf1.f.a(new String[0]));
                xf1.f.a.e(xf1.f.a(new String[0]));
            } else {
                IrpParamModel irpParamModel = this.e;
                if (irpParamModel != null) {
                    TextUtils.isEmpty(irpParamModel.getPicUrl().toString());
                }
            }
        }
    }

    public final void p() {
        NetworkInfo activeNetworkInfo;
        Bitmap bitmap = this.h.d;
        e eVar = this.y;
        if (bitmap == null) {
            c();
            this.u.a(eVar);
            n nVar = this.d;
            nVar.getClass();
            eg1.a.a();
            k0.a("init-failed", "decode image failed", ((IrpParamModel) nVar.a).getPhotoFrom().getValue());
            return;
        }
        Application applicationA = am1.d.b.a();
        boolean zIsAvailable = (applicationA == null || (activeNetworkInfo = ((ConnectivityManager) applicationA.getSystemService("connectivity")).getActiveNetworkInfo()) == null) ? false : activeNetworkInfo.isAvailable();
        c cVar = this.w;
        if (!zIsAvailable) {
            c();
            this.u.c(this.c.b().getString(2131887939), cVar, eVar);
            this.d.getClass();
            eg1.a.a();
            xf1.f.a.a("network-err", "");
            return;
        }
        if (this.e.getPhotoFrom() != PhotoFrom.Values.TAKE) {
            eg1.e eVar2 = this.h;
            Bitmap bitmap2 = eVar2.d;
            if ((bitmap2 != null ? Math.min(bitmap2.getWidth(), eVar2.d.getHeight()) : 0) <= IrpParamModel.getImageRule(am1.d.b.a()).minSize) {
                c();
                this.u.c(this.c.b().getString(2131887936), cVar, eVar);
                this.d.getClass();
                eg1.a.a();
                xf1.f.a.a("image-size", "image is too small");
                return;
            }
        }
        eg1.e eVar3 = this.h;
        eVar3.e.set(true);
        eg1.k kVar = eVar3.k;
        if (!kVar.d) {
            kVar.d = true;
            kVar.c.post(new eg1.h(kVar, System.currentTimeMillis()));
        }
        new Thread(new eg1.c(eVar3)).start();
    }

    public final void q(int i) {
        k kVar = this.v;
        kVar.f.setVisibility(0);
        kVar.f.setAlpha(i / 100.0f);
    }

    public void b(HashMap map) {
    }
}
