package br;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import b61.b;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2;
import com.aliexpress.adc.webview.impl.page.AdcWebPageView$photoUploadHandler$2$2$1;
import com.aliexpress.common.api.pojo.FileServerUploadResult;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import com.google.android.play.core.appupdate.f;
import db0.c;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ug0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AdcWebPageView$photoUploadHandler$2.AnonymousClass1 a;

    @Nullable
    public String b;
    public boolean c;

    @NotNull
    public String d = "ae_js_bridge";

    @Nullable
    public Uri e;

    @Nullable
    public AdcWebPageView$photoUploadHandler$2$2$1 f;

    public a(@NotNull AdcWebPageView$photoUploadHandler$2.AnonymousClass1 anonymousClass1) {
        this.a = anonymousClass1;
    }

    public final void a(String str) {
        AdcWebPageView$photoUploadHandler$2$2$1 adcWebPageView$photoUploadHandler$2$2$1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567226577")) {
            iSurgeon.surgeon$dispatch("-1567226577", new Object[]{this, str});
            return;
        }
        String str2 = this.b;
        if (str2 == null || (adcWebPageView$photoUploadHandler$2$2$1 = this.f) == null) {
            return;
        }
        adcWebPageView$photoUploadHandler$2$2$1.invoke("window['Hawe'].nativecb(" + str2 + ',' + str + ')');
    }

    public final void b(FileServerUploadResult fileServerUploadResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749080931")) {
            iSurgeon.surgeon$dispatch("1749080931", new Object[]{this, fileServerUploadResult});
            return;
        }
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("code", 200);
            map.put("head", map2);
            map.put("body", fileServerUploadResult);
            int i = ie.a.a;
            String jSONString = JSON.toJSONString(map);
            i.e(jSONString, "pojo2json(map)");
            a(jSONString);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    public final void c(int i, String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809651658")) {
            iSurgeon.surgeon$dispatch("809651658", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        try {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("code", Integer.valueOf(i));
            map2.put("message", str);
            map3.put(INoCaptchaComponent.errorCode, Integer.valueOf(i));
            map3.put("errorMsg", str);
            map.put("head", map2);
            map.put("body", map3);
            int i2 = ie.a.a;
            String jSONString = JSON.toJSONString(map);
            i.e(jSONString, "pojo2json(map)");
            a(jSONString);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    public final void d(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372964082")) {
            iSurgeon.surgeon$dispatch("1372964082", new Object[]{this, str});
            return;
        }
        try {
            Activity activity = (Activity) invoke();
            if (activity == null) {
                return;
            }
            File file = new File(str);
            if (com.alibaba.aliexpress.painter.util.i.j(SecExceptionCode.SEC_ERROR_ATLAS_ENC, 204800, str)) {
                file = com.alibaba.aliexpress.painter.util.i.a(activity.getApplicationContext(), str, System.currentTimeMillis() + "_com.jpg");
                if (file == null) {
                    return;
                }
            }
            j(file);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    public final void e(int i, int i2, @Nullable Intent intent) {
        Object obj;
        Object obj2;
        String path;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011919051")) {
            iSurgeon.surgeon$dispatch("-2011919051", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        try {
            if (i2 == 2001 && i == 2001) {
                if (intent == null) {
                    return;
                } else {
                    f(intent);
                }
            } else if (i2 == -1 && i == 6709) {
                if (intent == null) {
                    return;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1061949172")) {
                    iSurgeon2.surgeon$dispatch("1061949172", new Object[]{this, intent});
                } else {
                    try {
                        Uri uri = (Uri) intent.getParcelableExtra("output");
                        if (uri != null && (path = uri.getPath()) != null) {
                            d(path);
                            obj2 = Result.constructor-impl(l.a);
                            Throwable th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                d.k(th);
                            }
                        }
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(g.a(th2));
                    }
                }
            } else if (i2 != -1 && i == 2001) {
                c(SecExceptionCode.SEC_ERROR_DYN_STORE_INVALID_PARAM, "user not select image");
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th3) {
            obj = Result.constructor-impl(g.a(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            d.k(th4);
        }
    }

    public final void f(Intent intent) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925744406")) {
            iSurgeon.surgeon$dispatch("925744406", new Object[]{this, intent});
            return;
        }
        try {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(PhotoPickerActivity.PHOTO_PICKER_LIST);
            this.b = intent.getStringExtra("_tag");
            this.c = intent.getBooleanExtra(PhotoPickerActivity.NEED_CROP, false);
            String stringExtra = intent.getStringExtra(PhotoPickerActivity.BIZ_CODE);
            if (stringExtra != null && stringExtra.length() != 0) {
                this.d = stringExtra;
            }
            if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                if (this.c) {
                    i(stringArrayListExtra.get(0));
                } else {
                    for (String str : stringArrayListExtra) {
                        if (x.f(str)) {
                            i.e(str, "path");
                            d(str);
                        }
                    }
                }
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    d.k(th);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public final void g(BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843505367")) {
            iSurgeon.surgeon$dispatch("1843505367", new Object[]{this, businessResult});
            return;
        }
        try {
            Object data = businessResult.getData();
            if (data instanceof FileServerUploadResult) {
                b((FileServerUploadResult) data);
            } else if ((data instanceof FileServerUploadResult3) && "0".equals(((FileServerUploadResult3) data).code)) {
                FileServerUploadResult fileServerUploadResult = new FileServerUploadResult();
                fileServerUploadResult.code = ((FileServerUploadResult3) data).code;
                fileServerUploadResult.fs_url = ((FileServerUploadResult3) data).filename;
                fileServerUploadResult.hash = ((FileServerUploadResult3) data).hash;
                fileServerUploadResult.height = ((FileServerUploadResult3) data).height;
                fileServerUploadResult.size = String.valueOf(((FileServerUploadResult3) data).size);
                fileServerUploadResult.url = ((FileServerUploadResult3) data).url;
                fileServerUploadResult.width = ((FileServerUploadResult3) data).width;
                b(fileServerUploadResult);
            } else {
                c(SecExceptionCode.SEC_ERROR_DYN_STORE, "upload image failed.");
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    public final void h(@NotNull AdcWebPageView$photoUploadHandler$2$2$1 adcWebPageView$photoUploadHandler$2$2$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380802548")) {
            iSurgeon.surgeon$dispatch("1380802548", new Object[]{this, adcWebPageView$photoUploadHandler$2$2$1});
        } else {
            this.f = adcWebPageView$photoUploadHandler$2$2$1;
        }
    }

    public final void i(String str) {
        Object obj;
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228433622")) {
            iSurgeon.surgeon$dispatch("228433622", new Object[]{this, str});
            return;
        }
        if (str == null) {
            return;
        }
        try {
            if (!w.E(str) && (activity = (Activity) invoke()) != null) {
                File externalCacheDir = activity.getExternalCacheDir();
                if (externalCacheDir == null) {
                    externalCacheDir = activity.getCacheDir();
                }
                if (externalCacheDir == null) {
                    return;
                }
                File file = new File(externalCacheDir, "temp");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.e = Uri.fromFile(new File(file, m.d(activity)));
                f fVarB = f.b(Uri.fromFile(new File(str)), this.e);
                fVarB.a();
                fVarB.c(activity);
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    d.k(th);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public final void j(File file) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218721404")) {
            iSurgeon.surgeon$dispatch("-1218721404", new Object[]{this, file});
            return;
        }
        try {
            Activity activity = (Activity) invoke();
            if (activity == null) {
                return;
            }
            fb0.a.a().executeTask(new c(2007, activity).s("iTaoAppImageRule").t(file.getPath()).n(this.d).o("filebroker.aliexpress.com").g(this).f());
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.k(th2);
        }
    }

    public final void onBusinessResult(@Nullable BusinessResult businessResult) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640320651")) {
            iSurgeon.surgeon$dispatch("640320651", new Object[]{this, businessResult});
            return;
        }
        try {
            if (businessResult == null) {
                c(SecExceptionCode.SEC_ERROR_DYN_STORE, "upload image failed.");
                return;
            }
            if (businessResult.mResultCode == 0) {
                g(businessResult);
            } else {
                c(SecExceptionCode.SEC_ERROR_DYN_STORE, "upload image failed.");
            }
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                d.k(th);
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }
}
