package android.taobao.windvane.extra.jsbridge;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.api.WVCamera;
import android.taobao.windvane.jsbridge.api.WVUploadService;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.util.MimeTypeEnum;
import c1.n;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import hu1.g;
import hu1.h;
import hu1.i;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.mtop.upload.FileUploadBaseListener;
import mtopsdk.mtop.upload.FileUploadMgr;
import mtopsdk.mtop.upload.domain.UploadFileInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends WVUploadService implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WVCallBackContext f300b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCamera.UploadParams f301a;

        public a(WVCamera.UploadParams uploadParams) {
            this.f301a = uploadParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.a(this.f301a);
        }
    }

    /* JADX INFO: renamed from: android.taobao.windvane.extra.jsbridge.b$b, reason: collision with other inner class name */
    public class C0002b implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCamera.UploadParams f303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ File f304b;

        public C0002b(WVCamera.UploadParams uploadParams, File file) {
            this.f303a = uploadParams;
            this.f304b = file;
        }

        public final String getBizType() {
            return this.f303a.bizCode;
        }

        public final String getFilePath() {
            return this.f304b.getAbsolutePath();
        }

        public final String getFileType() {
            return ".jpg";
        }

        public final Map<String, String> getMetaInfo() {
            WVCamera.UploadParams uploadParams = this.f303a;
            if (uploadParams.extraInfo == null) {
                return null;
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = uploadParams.extraInfo.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, uploadParams.extraInfo.optString(next));
            }
            return map;
        }
    }

    public class d implements FileUploadBaseListener {
    }

    public b() {
        this.f299a = null;
        this.f299a = new Handler(Looper.getMainLooper(), this);
    }

    public final void a(WVCamera.UploadParams uploadParams) {
        try {
            File fileCreateTempFile = File.createTempFile("windvane", "." + MimeTypeEnum.JPG.getSuffix(), android.taobao.windvane.cache.a.b().c());
            if (!m0.c.a(new File(uploadParams.filePath), fileCreateTempFile, null)) {
                WVResult wVResult = new WVResult();
                wVResult.addData("errorInfo", "Failed to copy file!");
                this.f300b.error(wVResult);
                return;
            }
            WVResult wVResult2 = new WVResult();
            try {
                i.a().d(new C0002b(uploadParams, fileCreateTempFile), new c(wVResult2, uploadParams), this.f299a);
                n.f();
            } catch (Throwable th2) {
                th2.getMessage();
                n.h();
                try {
                    UploadFileInfo uploadFileInfo = new UploadFileInfo();
                    uploadFileInfo.setFilePath(fileCreateTempFile.getAbsolutePath());
                    uploadFileInfo.setBizCode(uploadParams.bizCode);
                    uploadFileInfo.setPrivateData(uploadParams.extraData);
                    wVResult2.addData("identifier", uploadParams.identifier);
                    wVResult2.addData("isLastPic", String.valueOf(uploadParams.isLastPic));
                    wVResult2.addData("mutipleSelection", uploadParams.mutipleSelection);
                    FileUploadMgr.getInstance().addTask(uploadFileInfo, new d(), uploadParams.needLogin);
                    n.f();
                } catch (Throwable th3) {
                    th3.getMessage();
                    n.g();
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.taobao.windvane.jsbridge.api.WVUploadService
    public final void doUpload(WVCamera.UploadParams uploadParams, WVCallBackContext wVCallBackContext) {
        if (uploadParams == null) {
            n.a();
            wVCallBackContext.error(new WVResult());
            return;
        }
        this.f300b = wVCallBackContext;
        try {
            q0.a.commitOffMonitor(wVCallBackContext.getWebview().getUrl(), "TBUploadService bizCode:" + uploadParams.bizCode, uploadParams.f487v);
        } catch (Throwable unused) {
        }
        if ("2.0".equals(uploadParams.f487v)) {
            int i10 = f.f16838a;
            a1.b.b().a(new a(uploadParams));
            return;
        }
        a1.b bVarB = a1.b.b();
        String str = uploadParams.filePath;
        String suffix = MimeTypeEnum.JPG.getSuffix();
        android.taobao.windvane.extra.jsbridge.c cVar = new android.taobao.windvane.extra.jsbridge.c(this, uploadParams);
        l0.a aVar = new l0.a();
        aVar.f14489d = cVar;
        aVar.f14487b = str;
        aVar.f14488c = suffix;
        bVarB.a(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c9 A[Catch: JSONException -> 0x00cd, TRY_LEAVE, TryCatch #4 {JSONException -> 0x00cd, blocks: (B:52:0x00bb, B:54:0x00c9), top: B:79:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        JSONObject jSONObject;
        switch (message.what) {
            case 2001:
                n.a();
                this.f300b.fireEvent("WVPhoto.Event.prepareUploadPhotoSuccess", "{}");
                return true;
            case 2002:
                if (message.obj != null) {
                    if (n.e()) {
                        ((WVResult) message.obj).toJsonString();
                        n.a();
                    }
                    String jsonString = ((WVResult) message.obj).toJsonString();
                    String strOptString5 = null;
                    try {
                        try {
                            JSONObject jSONObject2 = new JSONObject(jsonString);
                            jSONArrayOptJSONArray = jSONObject2.optJSONArray("images");
                            try {
                                strOptString = jSONObject2.optString("url");
                                try {
                                    strOptString2 = jSONObject2.optString("resourceURL");
                                    try {
                                        strOptString3 = jSONObject2.optString("localPath");
                                        try {
                                            strOptString4 = jSONObject2.optString("tfsKey");
                                            try {
                                                if (jSONObject2.has("base64Data")) {
                                                    strOptString5 = jSONObject2.optString("base64Data");
                                                }
                                            } catch (JSONException e10) {
                                                e = e10;
                                                e.printStackTrace();
                                            }
                                        } catch (JSONException e11) {
                                            e = e11;
                                            strOptString4 = null;
                                        }
                                    } catch (JSONException e12) {
                                        e = e12;
                                        strOptString3 = null;
                                        strOptString4 = strOptString3;
                                        e.printStackTrace();
                                        String str = strOptString3;
                                        String str2 = strOptString4;
                                        jSONObject = new JSONObject();
                                        jSONObject.put("url", strOptString);
                                        jSONObject.put("resourceURL", strOptString2);
                                        jSONObject.put("localPath", str);
                                        jSONObject.put("tfsKey", str2);
                                        if (strOptString5 != null) {
                                            jSONObject.put("base64Data", strOptString5);
                                            break;
                                        }
                                        if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                                            if (jsonString.contains("\"isLastPic\":\"true\"")) {
                                                if (jSONArrayOptJSONArray == null) {
                                                    this.f300b.success(jSONObject.toString());
                                                } else {
                                                    WVResult wVResult = new WVResult();
                                                    wVResult.addData("images", jSONArrayOptJSONArray);
                                                    this.f300b.success(wVResult);
                                                }
                                            }
                                            this.f300b.fireEvent("WVPhoto.Event.uploadPhotoSuccess", jSONObject.toString());
                                        } else {
                                            this.f300b.success(jSONObject.toString());
                                        }
                                        m0.a.a(android.taobao.windvane.cache.a.b().c(), true);
                                        return true;
                                    }
                                } catch (JSONException e13) {
                                    e = e13;
                                    strOptString2 = null;
                                    strOptString3 = strOptString2;
                                    strOptString4 = strOptString3;
                                    e.printStackTrace();
                                    String str3 = strOptString3;
                                    String str4 = strOptString4;
                                    jSONObject = new JSONObject();
                                    jSONObject.put("url", strOptString);
                                    jSONObject.put("resourceURL", strOptString2);
                                    jSONObject.put("localPath", str3);
                                    jSONObject.put("tfsKey", str4);
                                    if (strOptString5 != null) {
                                        jSONObject.put("base64Data", strOptString5);
                                        break;
                                    }
                                    if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                                        this.f300b.success(jSONObject.toString());
                                    } else {
                                        if (jsonString.contains("\"isLastPic\":\"true\"")) {
                                            if (jSONArrayOptJSONArray == null) {
                                                this.f300b.success(jSONObject.toString());
                                            } else {
                                                WVResult wVResult2 = new WVResult();
                                                wVResult2.addData("images", jSONArrayOptJSONArray);
                                                this.f300b.success(wVResult2);
                                            }
                                        }
                                        this.f300b.fireEvent("WVPhoto.Event.uploadPhotoSuccess", jSONObject.toString());
                                    }
                                    m0.a.a(android.taobao.windvane.cache.a.b().c(), true);
                                    return true;
                                }
                            } catch (JSONException e14) {
                                e = e14;
                                strOptString = null;
                                strOptString2 = strOptString;
                                strOptString3 = strOptString2;
                                strOptString4 = strOptString3;
                                e.printStackTrace();
                                String str5 = strOptString3;
                                String str6 = strOptString4;
                                jSONObject = new JSONObject();
                                jSONObject.put("url", strOptString);
                                jSONObject.put("resourceURL", strOptString2);
                                jSONObject.put("localPath", str5);
                                jSONObject.put("tfsKey", str6);
                                if (strOptString5 != null) {
                                    jSONObject.put("base64Data", strOptString5);
                                    break;
                                }
                                if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                                    this.f300b.success(jSONObject.toString());
                                } else {
                                    if (jsonString.contains("\"isLastPic\":\"true\"")) {
                                        if (jSONArrayOptJSONArray == null) {
                                            this.f300b.success(jSONObject.toString());
                                        } else {
                                            WVResult wVResult3 = new WVResult();
                                            wVResult3.addData("images", jSONArrayOptJSONArray);
                                            this.f300b.success(wVResult3);
                                        }
                                    }
                                    this.f300b.fireEvent("WVPhoto.Event.uploadPhotoSuccess", jSONObject.toString());
                                }
                                m0.a.a(android.taobao.windvane.cache.a.b().c(), true);
                                return true;
                            }
                        } catch (JSONException e15) {
                            e = e15;
                            jSONArrayOptJSONArray = null;
                            strOptString = null;
                        }
                        jSONObject.put("url", strOptString);
                        jSONObject.put("resourceURL", strOptString2);
                        jSONObject.put("localPath", str5);
                        jSONObject.put("tfsKey", str6);
                        if (strOptString5 != null) {
                            jSONObject.put("base64Data", strOptString5);
                        }
                        break;
                    } catch (JSONException e16) {
                        e16.printStackTrace();
                    }
                    String str7 = strOptString3;
                    String str8 = strOptString4;
                    jSONObject = new JSONObject();
                    if (jsonString.contains("\"mutipleSelection\":\"1\"")) {
                        this.f300b.success(jSONObject.toString());
                    } else {
                        if (jsonString.contains("\"isLastPic\":\"true\"")) {
                            if (jSONArrayOptJSONArray == null) {
                                this.f300b.success(jSONObject.toString());
                            } else {
                                WVResult wVResult4 = new WVResult();
                                wVResult4.addData("images", jSONArrayOptJSONArray);
                                this.f300b.success(wVResult4);
                            }
                        }
                        this.f300b.fireEvent("WVPhoto.Event.uploadPhotoSuccess", jSONObject.toString());
                    }
                    m0.a.a(android.taobao.windvane.cache.a.b().c(), true);
                    return true;
                }
                return true;
            case 2003:
                Object obj = message.obj;
                if (obj == null) {
                    this.f300b.error();
                    return true;
                }
                WVResult wVResult5 = (WVResult) obj;
                String jsonString2 = wVResult5.toJsonString();
                if (!jsonString2.contains("\"mutipleSelection\":\"1\"")) {
                    this.f300b.error(wVResult5);
                    return true;
                }
                this.f300b.fireEvent("WVPhoto.Event.uploadPhotoFailed", jsonString2);
                if (jsonString2.contains("\"isLastPic\":\"true\"")) {
                    this.f300b.error(wVResult5);
                    return true;
                }
                return true;
            default:
                return false;
        }
    }

    public class c implements hu1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVResult f305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ WVCamera.UploadParams f306b;

        public c(WVResult wVResult, WVCamera.UploadParams uploadParams) {
            this.f305a = wVResult;
            this.f306b = uploadParams;
        }

        public final void onFailure(g gVar, h hVar) {
            String str = hVar.b;
            WVResult wVResult = this.f305a;
            wVResult.addData("subCode", str);
            wVResult.addData("errorCode", hVar.a);
            wVResult.addData(AHESnapshotModel.KEY_ERROR_MSG, hVar.c);
            wVResult.addData("localPath", this.f306b.filePath);
            Message.obtain(b.this.f299a, 2003, wVResult).sendToTarget();
        }

        public final void onProgress(g gVar, int i10) {
            String.valueOf(i10);
            n.g();
        }

        public final void onSuccess(g gVar, hu1.c cVar) {
            Bitmap bitmapC;
            WVResult wVResult = this.f305a;
            wVResult.setSuccess();
            WVCamera.UploadParams uploadParams = this.f306b;
            wVResult.addData("url", uploadParams.localUrl);
            wVResult.addData("localPath", uploadParams.filePath);
            String strA = cVar.a();
            wVResult.addData("resourceURL", strA);
            wVResult.addData("isLastPic", String.valueOf(uploadParams.isLastPic));
            wVResult.addData("mutipleSelection", uploadParams.mutipleSelection);
            if (uploadParams.needBase64 && (bitmapC = c1.i.c(1024, uploadParams.filePath)) != null) {
                wVResult.addData("base64Data", WVUtils.bitmapToBase64(bitmapC));
            }
            int iLastIndexOf = strA.lastIndexOf("/") + 1;
            if (iLastIndexOf != 0) {
                wVResult.addData("tfsKey", strA.substring(iLastIndexOf));
            }
            if (uploadParams.isLastPic) {
                wVResult.addData("images", uploadParams.images);
            }
            Message.obtain(b.this.f299a, 2002, wVResult).sendToTarget();
        }

        public final void onCancel(g gVar) {
        }

        public final void onPause(g gVar) {
        }

        public final void onResume(g gVar) {
        }

        public final void onStart(g gVar) {
        }

        public final void onWait(g gVar) {
        }
    }
}
