package android.taobao.windvane.jsbridge.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.Camera;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.provider.MediaStore;
import android.taobao.windvane.extra.uc.u;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.FileProvider;
import c1.e;
import c1.i;
import c1.n;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import y.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public class WVCamera extends WVApiPlugin {
    public static final String LOCAL_IMAGE = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=";
    private static final String TAG = "WVCamera";
    private static ICameraI18nInfo cameraI18nInfo = null;
    public static int maxLength = 1024;
    private static String multiActivityClass;
    private static String uploadServiceClass;
    private UploadParams mParams;
    private android.taobao.windvane.view.c mPopupController;
    private WVUploadService uploadService;
    private WVCallBackContext mCallback = null;
    private String mLocalPath = null;
    private long lastAccess = 0;
    private boolean useCN = false;
    private String[] mPopupMenuTags = {"拍照", "从相册选择"};
    protected View.OnClickListener popupClickListener = new c();

    public interface ICameraI18nInfo {
        String getCancelI18n();

        String getChooseAlbumI18n();

        String getTakePictureI18n();
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f488a;

        public a(WVCallBackContext wVCallBackContext) {
            this.f488a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f488a.error(android.taobao.windvane.jsbridge.api.a.b("msg", "NO_PERMISSION"));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WVCallBackContext f489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f490b;

        public b(WVCallBackContext wVCallBackContext, String str) {
            this.f489a = wVCallBackContext;
            this.f490b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WVCamera wVCamera = WVCamera.this;
            ((WVApiPlugin) wVCamera).isAlive = true;
            wVCamera.takePhoto(this.f489a, this.f490b);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WVCamera wVCamera = WVCamera.this;
            wVCamera.mPopupController.a();
            WVResult wVResult = new WVResult();
            if (wVCamera.mPopupMenuTags[0].equals(view.getTag())) {
                wVCamera.openCamara();
            } else {
                if (wVCamera.mPopupMenuTags[1].equals(view.getTag())) {
                    wVCamera.chosePhoto();
                    return;
                }
                wVResult.addData("msg", "CANCELED_BY_USER");
                n.h();
                wVCamera.mCallback.error(wVResult);
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bitmap f493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.taobao.windvane.cache.c f494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ UploadParams f496d;

        public d(Bitmap bitmap, android.taobao.windvane.cache.c cVar, String str, UploadParams uploadParams) {
            this.f493a = bitmap;
            this.f494b = cVar;
            this.f495c = str;
            this.f496d = uploadParams;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            FileOutputStream fileOutputStream;
            Throwable th2;
            WVResult wVResult = new WVResult();
            WVCamera wVCamera = WVCamera.this;
            Bitmap bitmap = this.f493a;
            if (bitmap != null) {
                android.taobao.windvane.cache.a aVarB = android.taobao.windvane.cache.a.b();
                android.taobao.windvane.cache.c cVar = this.f494b;
                aVarB.e(cVar, new byte[]{0});
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(new File(android.taobao.windvane.cache.a.b().a(true), cVar.f207c));
                        try {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            if (!bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            fileOutputStream2 = fileOutputStream;
                            n.g();
                            wVResult.addData("msg", "fail to create bitmap file");
                            wVResult.setResult("CREATE_BITMAP_ERROR");
                            wVCamera.mCallback.error(wVResult);
                            if (!bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                    return;
                                } catch (Exception unused3) {
                                    return;
                                }
                            }
                            return;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (!bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception unused5) {
                    }
                } catch (Throwable th4) {
                    fileOutputStream = fileOutputStream2;
                    th2 = th4;
                }
            }
            UploadParams uploadParams = this.f496d;
            String str = this.f495c;
            wVCamera.takePhotoSuccess(str, uploadParams);
            wVResult.setSuccess();
            wVResult.addData("url", uploadParams.localUrl);
            wVResult.addData("localPath", str);
            n.a();
            wVCamera.mCallback.fireEvent("WVPhoto.Event.takePhotoSuccess", wVResult.toJsonString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chosePhoto() {
        Intent intent;
        int i10;
        n.a();
        if (!"1".equals(this.mParams.mutipleSelection)) {
            intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            i10 = WVApiPlugin.REQUEST_PICK_PHOTO;
        } else {
            if (!this.mContext.getPackageName().equals("com.taobao.taobao")) {
                this.mCallback.error(android.taobao.windvane.jsbridge.api.a.b("msg", "mutipleSelection only support in taobao!"));
                return;
            }
            intent = android.taobao.windvane.jsbridge.api.c.b("android.intent.action.VIEW");
            if (Build.VERSION.SDK_INT >= 34 && f.f16985a.I) {
                intent.setPackage("com.taobao.taobao");
            }
            intent.setData(Uri.parse("taobao://go/ImgFileListActivity"));
            intent.putExtra("maxSelect", this.mParams.maxSelect);
            i10 = 4003;
        }
        try {
            if (getContext() instanceof Application) {
                for (View view = this.mWebView.getView(); view != null && view.getParent() != null; view = (View) view.getParent()) {
                    Context context = ((View) view.getParent()).getContext();
                    if (context instanceof Activity) {
                        this.mContext = context;
                        break;
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (getContext() instanceof Activity) {
            try {
                ((Activity) getContext()).startActivityForResult(intent, i10);
                Intent intent2 = new Intent("WVCameraFilter");
                intent2.putExtra("from-webview-id", this.mWebView.hashCode());
                l2.a.b(y.a.f16949n).d(intent2);
            } catch (Throwable th2) {
                th2.printStackTrace();
                WVResult wVResult = new WVResult();
                wVResult.setResult("ERROR_STARTACTIVITY");
                wVResult.addData("msg", "ERROR_STARTACTIVITY");
                this.mCallback.error(wVResult);
            }
        }
    }

    private void initTakePhoto(WVCallBackContext wVCallBackContext, String str) {
        if (this.isAlive) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = jCurrentTimeMillis - this.lastAccess;
            this.lastAccess = jCurrentTimeMillis;
            if (j10 < 1000) {
                n.h();
                return;
            }
            this.mCallback = wVCallBackContext;
            this.mParams = new UploadParams();
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.mParams.type = jSONObject.optInt("type", 1);
                this.mParams.mode = jSONObject.optString("mode");
                this.mParams.f487v = jSONObject.optString("v");
                this.mParams.bizCode = jSONObject.optString("bizCode");
                this.mParams.extraData = jSONObject.optString("extraData");
                this.mParams.extraInfo = jSONObject.optJSONObject("extraInfo");
                this.mParams.identifier = jSONObject.optString("identifier");
                this.mParams.maxSelect = jSONObject.optInt("maxSelect");
                this.mParams.mutipleSelection = jSONObject.optString("mutipleSelection");
                this.mParams.needZoom = jSONObject.optBoolean("needZoom", true);
                UploadParams uploadParams = this.mParams;
                uploadParams.isLastPic = true;
                uploadParams.needLogin = jSONObject.optBoolean("needLogin", false);
                this.mParams.needBase64 = jSONObject.optBoolean("needBase64", false);
                maxLength = jSONObject.optInt("maxLength", 1024);
                this.useCN = jSONObject.optBoolean("lang", false);
                if (jSONObject.has("localUrl")) {
                    this.mParams.localUrl = jSONObject.optString("localUrl");
                }
            } catch (Exception unused) {
                n.g();
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVResult.addData("msg", "PHOTO_INIT_ERROR ,params:" + str);
                this.mCallback.error(wVResult);
            }
        }
    }

    private boolean isHasCamaraPermission() {
        try {
            Camera.open().release();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openCamara() {
        if (!isHasCamaraPermission()) {
            if (this.mCallback != null) {
                this.mCallback.error(android.taobao.windvane.jsbridge.api.a.b("msg", "NO_PERMISSION"));
                return;
            }
            return;
        }
        n.a();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        this.mParams.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
        String strA = android.taobao.windvane.cache.a.b().a(true);
        if (strA == null) {
            if (this.mCallback != null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("msg", "NO_CACHEDIR");
                wVResult.setResult("CAMERA_OPEN_ERROR");
                this.mCallback.error(wVResult);
                return;
            }
            return;
        }
        File file = new File(strA);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sbA = m0.b.a(strA);
        sbA.append(File.separator);
        sbA.append(c1.d.b(this.mParams.localUrl));
        this.mLocalPath = sbA.toString();
        Context context = this.mContext;
        File file2 = new File(this.mLocalPath);
        Uri uriFromFile = null;
        if (context != null) {
            try {
                if (context.getApplicationInfo().targetSdkVersion < 24 || Build.VERSION.SDK_INT < 24) {
                    uriFromFile = Uri.fromFile(file2);
                } else {
                    uriFromFile = FileProvider.getUriForFile(context, TextUtils.isEmpty(null) ? context.getPackageName() + ".interactProvider" : null, file2);
                }
            } catch (Throwable th2) {
                th2.getMessage();
                n.h();
            }
        }
        if (uriFromFile == null) {
            WVResult wVResult2 = new WVResult();
            wVResult2.addData("msg", "image uri is null,check provider auth");
            wVResult2.setResult("CAMERA_OPEN_ERROR");
            this.mCallback.error(wVResult2);
            return;
        }
        intent.putExtra("output", uriFromFile);
        intent.putExtra("from", this.mWebView.hashCode());
        try {
            if (getContext() instanceof Application) {
                for (View view = this.mWebView.getView(); view != null && view.getParent() != null; view = (View) view.getParent()) {
                    Context context2 = ((View) view.getParent()).getContext();
                    if (context2 instanceof Activity) {
                        this.mContext = context2;
                        break;
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (getContext() instanceof Activity) {
            try {
                ((Activity) getContext()).startActivityForResult(intent, WVApiPlugin.REQUEST_TAKE_PHOTO);
            } catch (Throwable th3) {
                if (this.mCallback != null) {
                    WVResult wVResult3 = new WVResult();
                    wVResult3.addData("msg", "open camera error:" + th3.getMessage());
                    wVResult3.setResult("CAMERA_OPEN_ERROR");
                    this.mCallback.error(wVResult3);
                    return;
                }
            }
        }
        Intent intent2 = new Intent("WVCameraFilter");
        intent2.putExtra("from-webview-id", this.mWebView.hashCode());
        l2.a.b(y.a.f16949n).d(intent2);
    }

    public static void registerMultiActivity(Class<? extends Activity> cls) {
        if (cls != null) {
            multiActivityClass = cls.getName();
        }
    }

    public static void registerMultiActivityName(String str) {
        if (str != null) {
            multiActivityClass = str;
        }
    }

    public static void registerUploadService(Class<? extends WVUploadService> cls) {
        if (cls != null) {
            uploadServiceClass = cls.getName();
        }
    }

    public static void setCameraI18nInfo(ICameraI18nInfo iCameraI18nInfo) {
        cameraI18nInfo = iCameraI18nInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takePhotoSuccess(String str, UploadParams uploadParams) {
        Bitmap bitmapC;
        Bitmap bitmapC2;
        if (uploadParams.type == 1) {
            String strA = android.taobao.windvane.cache.a.b().a(true);
            if (str != null && strA != null && str.startsWith(strA)) {
                uploadParams.filePath = str;
                upload(uploadParams);
                return;
            } else {
                WVResult wVResult = new WVResult();
                wVResult.setResult("PIC_PATH_ERROR");
                wVResult.addData("msg", "PIC_PATH_ERROR");
                this.mCallback.error(wVResult);
                return;
            }
        }
        WVResult wVResult2 = new WVResult();
        wVResult2.setSuccess();
        if (!"1".equals(uploadParams.mutipleSelection)) {
            wVResult2.addData("url", uploadParams.localUrl);
            wVResult2.addData("localPath", str);
            if (uploadParams.needBase64 && (bitmapC = i.c(1024, str)) != null) {
                wVResult2.addData("base64Data", WVUtils.bitmapToBase64(bitmapC));
            }
            n.a();
            this.mCallback.success(wVResult2);
        } else {
            if (!uploadParams.isLastPic) {
                return;
            }
            JSONArray jSONArray = uploadParams.images;
            if (jSONArray == null) {
                wVResult2.addData("url", uploadParams.localUrl);
                wVResult2.addData("localPath", str);
                if (uploadParams.needBase64 && (bitmapC2 = i.c(1024, str)) != null) {
                    wVResult2.addData("base64Data", WVUtils.bitmapToBase64(bitmapC2));
                }
            } else {
                wVResult2.addData("images", jSONArray);
            }
            this.mCallback.success(wVResult2);
        }
        if (n.e()) {
            wVResult2.toJsonString();
            n.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    @SuppressLint({"NewApi"})
    private void zoomPicAndCallback(String str, String str2, UploadParams uploadParams, Uri uri) throws Throwable {
        Throwable th2;
        WVCamera wVCamera;
        Bitmap bitmap;
        int iA;
        Bitmap bitmapC;
        int iB;
        Bitmap bitmap2 = null;
        try {
            try {
                try {
                    if (this.mParams.needZoom) {
                        if (Build.VERSION.SDK_INT < 29 || uri == null) {
                            if (str == null) {
                                iA = 0;
                            } else {
                                try {
                                    iA = i.a(new ExifInterface(str));
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                    iA = 0;
                                }
                            }
                            bitmapC = i.c(maxLength, str);
                            iB = iA;
                        } else {
                            iB = i.b(this.mContext, uri);
                            bitmapC = i.d(this.mContext, uri, maxLength);
                        }
                        if (bitmapC == null) {
                            if (bitmapC != null && !bitmapC.isRecycled()) {
                                bitmapC.recycle();
                            }
                            return;
                        }
                        try {
                            int i10 = maxLength;
                            int width = bitmapC.getWidth();
                            int height = bitmapC.getHeight();
                            int i11 = width > height ? width : height;
                            if (i11 > i10) {
                                float f10 = i10 / i11;
                                Matrix matrix = new Matrix();
                                matrix.postScale(f10, f10);
                                bitmapC = Bitmap.createBitmap(bitmapC, 0, 0, width, height, matrix, true);
                            }
                            Bitmap bitmap3 = bitmapC;
                            if (iB != 0 && bitmap3 != null) {
                                try {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(iB);
                                    try {
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), bitmap3.getHeight(), matrix2, true);
                                        if (bitmap3 != bitmapCreateBitmap) {
                                            bitmap3 = bitmapCreateBitmap;
                                        }
                                    } catch (OutOfMemoryError unused) {
                                    }
                                } catch (Exception unused2) {
                                    bitmap2 = bitmap3;
                                    wVCamera = this;
                                    WVResult wVResult = new WVResult();
                                    wVResult.addData("reason", "write photo io error.");
                                    wVResult.setResult("WRITE_PHOTO_ERROR");
                                    wVCamera.mCallback.error(wVResult);
                                    n.g();
                                    if (bitmap2 != null) {
                                        return;
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    bitmap2 = bitmap3;
                                    if (bitmap2 != null) {
                                        throw th2;
                                    }
                                    throw th2;
                                }
                            }
                            bitmap = bitmap3;
                        } catch (Exception unused3) {
                            wVCamera = this;
                            bitmap2 = bitmapC;
                            WVResult wVResult2 = new WVResult();
                            wVResult2.addData("reason", "write photo io error.");
                            wVResult2.setResult("WRITE_PHOTO_ERROR");
                            wVCamera.mCallback.error(wVResult2);
                            n.g();
                            if (bitmap2 != null) {
                                return;
                            } else {
                                return;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            bitmap2 = bitmapC;
                            if (bitmap2 != null) {
                                throw th2;
                            }
                            throw th2;
                        }
                    } else {
                        if (!str2.equals(str)) {
                            File file = new File(str2);
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            File file2 = new File(str);
                            if (!file2.exists()) {
                                WVResult wVResult3 = new WVResult();
                                wVResult3.addData("msg", "Failed to read file : " + str);
                                wVResult3.setResult("READ_FILE_ERROR");
                                this.mCallback.error(wVResult3);
                                return;
                            }
                            if (!((Build.VERSION.SDK_INT < 29 || uri == null) ? m0.c.a(file2, file, null) : m0.c.c(this.mContext, uri, file))) {
                                WVResult wVResult4 = new WVResult();
                                wVResult4.addData("msg", "Failed to copy file!");
                                wVResult4.setResult("COPY_FILE_ERROR");
                                this.mCallback.error(wVResult4);
                                return;
                            }
                        }
                        bitmap = null;
                    }
                    try {
                        try {
                            android.taobao.windvane.cache.c cVar = new android.taobao.windvane.cache.c();
                            cVar.f207c = c1.d.b(uploadParams.localUrl);
                            cVar.f208d = "image/jpeg";
                            cVar.f205a = System.currentTimeMillis() + 2592000000L;
                            if (n.e()) {
                                try {
                                    n.a();
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    bitmap2 = bitmap;
                                    if (bitmap2 != null || bitmap2.isRecycled()) {
                                        throw th2;
                                    }
                                    bitmap2.recycle();
                                    throw th2;
                                }
                            }
                            wVCamera = this;
                            try {
                                try {
                                    AsyncTask.execute(wVCamera.new d(bitmap, cVar, str2, uploadParams));
                                } catch (Exception unused4) {
                                    WVResult wVResult5 = new WVResult();
                                    wVResult5.addData("reason", "write photo io error.");
                                    wVResult5.setResult("WRITE_PHOTO_ERROR");
                                    wVCamera.mCallback.error(wVResult5);
                                    n.g();
                                    if (bitmap2 != null || bitmap2.isRecycled()) {
                                        return;
                                    }
                                    bitmap2.recycle();
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                th2 = th;
                                if (bitmap2 != null) {
                                    throw th2;
                                }
                                throw th2;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                        }
                    } catch (Exception unused5) {
                        wVCamera = this;
                        bitmap2 = bitmap;
                    }
                } catch (Throwable th8) {
                    th2 = th8;
                }
            } catch (Exception unused6) {
            }
        } catch (Throwable th9) {
            th = th9;
            th2 = th;
            if (bitmap2 != null) {
                throw th2;
            }
            throw th2;
        }
    }

    public synchronized void confirmUploadPhoto(WVCallBackContext wVCallBackContext, String str) {
        try {
            this.mCallback = wVCallBackContext;
            UploadParams uploadParams = new UploadParams();
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("path");
                uploadParams.identifier = jSONObject.optString("identifier");
                uploadParams.f487v = jSONObject.optString("v");
                uploadParams.bizCode = jSONObject.optString("bizCode");
                uploadParams.extraInfo = jSONObject.optJSONObject("extraInfo");
                String strA = android.taobao.windvane.cache.a.b().a(true);
                if (string == null || strA == null || !string.startsWith(strA)) {
                    wVCallBackContext.error(new WVResult(WVResult.PARAM_ERR));
                } else {
                    uploadParams.filePath = string;
                    upload(uploadParams);
                }
            } catch (Exception e10) {
                n.g();
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.PARAM_ERR);
                wVResult.addData("msg", "PARAM_ERROR :" + e10.getMessage());
                wVCallBackContext.error(wVResult);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        String[] strArr;
        if (!"takePhoto".equals(str)) {
            if (!"confirmUploadPhoto".equals(str)) {
                return false;
            }
            confirmUploadPhoto(wVCallBackContext, str2);
            return true;
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && f.f16985a.I) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.ACCESS_MEDIA_LOCATION", "android.permission.CAMERA"};
            } else if (i10 >= 33) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.ACCESS_MEDIA_LOCATION", "android.permission.CAMERA"};
            } else {
                strArr = i10 >= 29 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.ACCESS_MEDIA_LOCATION", "android.permission.CAMERA"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"};
            }
            x0.b.a aVarA = x0.b.a(this.mContext, strArr);
            aVarA.f16844c = new b(wVCallBackContext, str2);
            aVarA.f16845d = new a(wVCallBackContext);
            aVarA.a();
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onActivityResult(int i10, int i11, Intent intent) throws Throwable {
        if (n.e()) {
            n.a();
        }
        WVResult wVResult = new WVResult();
        String string = null;
        switch (i10) {
            case WVApiPlugin.REQUEST_TAKE_PHOTO /* 4001 */:
                if (i11 == -1) {
                    String str = this.mLocalPath;
                    zoomPicAndCallback(str, str, this.mParams, null);
                } else {
                    n.h();
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    this.mCallback.error(wVResult);
                }
                break;
            case WVApiPlugin.REQUEST_PICK_PHOTO /* 4002 */:
                if (i11 != -1 || intent == null) {
                    n.h();
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    this.mCallback.error(wVResult);
                } else {
                    Uri data = intent.getData();
                    if (data != null) {
                        if ("file".equalsIgnoreCase(data.getScheme())) {
                            string = data.getPath();
                        } else {
                            String[] strArr = {"_data"};
                            Cursor cursorQuery = this.mContext.getContentResolver().query(data, strArr, null, null, null);
                            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                data.toString();
                                n.h();
                            } else {
                                string = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
                                cursorQuery.close();
                            }
                        }
                    }
                    if (string != null ? u.c(string) : false) {
                        UploadParams uploadParams = new UploadParams(this.mParams);
                        uploadParams.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
                        zoomPicAndCallback(string, android.taobao.windvane.cache.a.b().a(true) + File.separator + c1.d.b(uploadParams.localUrl), uploadParams, data);
                    } else {
                        n.h();
                    }
                }
                break;
            case 4003:
                if (intent == null || intent.getExtras() == null || intent.getExtras().get("fileList") == null) {
                    wVResult.addData("msg", "CANCELED_BY_USER");
                    this.mCallback.error(wVResult);
                } else {
                    ArrayList arrayList = (ArrayList) intent.getExtras().get("fileList");
                    int size = arrayList.size();
                    if (size == 0) {
                        wVResult.addData("msg", "CANCELED_BY_USER");
                        this.mCallback.error(wVResult);
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        for (int i12 = 0; i12 < size; i12++) {
                            String str2 = (String) arrayList.get(i12);
                            if (str2 == null ? false : u.c(str2)) {
                                UploadParams uploadParams2 = new UploadParams(this.mParams);
                                uploadParams2.localUrl = "//127.0.0.1/wvcache/photo.jpg?_wvcrc=1&t=" + System.currentTimeMillis();
                                String str3 = android.taobao.windvane.cache.a.b().a(true) + File.separator + c1.d.b(uploadParams2.localUrl);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("url", uploadParams2.localUrl);
                                    jSONObject.put("localPath", str3);
                                    jSONArray.put(jSONObject);
                                    n.a();
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                                if (i12 == size - 1) {
                                    uploadParams2.images = jSONArray;
                                } else {
                                    uploadParams2.isLastPic = false;
                                }
                                zoomPicAndCallback(str2, str3, uploadParams2, null);
                                try {
                                    Thread.sleep(100L);
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                            } else {
                                n.h();
                            }
                        }
                    }
                }
                break;
        }
    }

    public synchronized void takePhoto(WVCallBackContext wVCallBackContext, String str) {
        View viewPeekDecorView;
        try {
            initTakePhoto(wVCallBackContext, str);
            try {
                if (getContext() instanceof Application) {
                    for (View view = this.mWebView.getView(); view != null && view.getParent() != null; view = (View) view.getParent()) {
                        Context context = ((View) view.getParent()).getContext();
                        if (context instanceof Activity) {
                            this.mContext = context;
                            break;
                        }
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if ((getContext() instanceof Activity) && (viewPeekDecorView = ((Activity) getContext()).getWindow().peekDecorView()) != null) {
                ((InputMethodManager) this.mContext.getSystemService("input_method")).hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
            }
            if ("camera".equals(this.mParams.mode)) {
                openCamara();
            } else if ("photo".equals(this.mParams.mode)) {
                chosePhoto();
            } else {
                try {
                    ICameraI18nInfo iCameraI18nInfo = cameraI18nInfo;
                    if (iCameraI18nInfo != null) {
                        this.mPopupMenuTags[0] = iCameraI18nInfo.getTakePictureI18n();
                        this.mPopupMenuTags[1] = cameraI18nInfo.getChooseAlbumI18n();
                    } else if (!e.b() && !this.useCN) {
                        String[] strArr = this.mPopupMenuTags;
                        strArr[0] = "Take pictures";
                        strArr[1] = "Select from album";
                    }
                    ICameraI18nInfo iCameraI18nInfo2 = cameraI18nInfo;
                    android.taobao.windvane.view.c cVar = new android.taobao.windvane.view.c(this.mContext, this.mWebView.getView(), null, this.mPopupMenuTags, this.popupClickListener, iCameraI18nInfo2 != null ? iCameraI18nInfo2.getCancelI18n() : CodeInputView.EMPTY_TEXT);
                    this.mPopupController = cVar;
                    cVar.b();
                } catch (Exception e11) {
                    e11.getMessage();
                    n.h();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void takePhotoPlus(WVCallBackContext wVCallBackContext, String str, String str2) throws Throwable {
        if (wVCallBackContext == null || str == null || str2 == null) {
            n.g();
            return;
        }
        initTakePhoto(wVCallBackContext, str2);
        this.mLocalPath = str;
        zoomPicAndCallback(str, str, this.mParams, null);
    }

    public void upload(UploadParams uploadParams) {
        String str;
        if (this.uploadService == null && (str = uploadServiceClass) != null) {
            try {
                Class<?> cls = Class.forName(str);
                if (WVUploadService.class.isAssignableFrom(cls)) {
                    WVUploadService wVUploadService = (WVUploadService) cls.newInstance();
                    this.uploadService = wVUploadService;
                    wVUploadService.initialize(this.mContext, this.mWebView);
                }
            } catch (Exception e10) {
                e10.getMessage();
                n.g();
            }
        }
        WVUploadService wVUploadService2 = this.uploadService;
        if (wVUploadService2 != null) {
            wVUploadService2.doUpload(uploadParams, this.mCallback);
        }
    }

    public class UploadParams {
        public String bizCode;
        public String extraData;
        public JSONObject extraInfo;
        public String filePath;
        public String identifier;
        public JSONArray images;
        public boolean isLastPic;
        public String localUrl;
        public int maxSelect;
        public String mode;
        public String mutipleSelection;
        public boolean needBase64;
        public boolean needLogin;
        public boolean needZoom;
        public int type;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f487v;

        public UploadParams() {
            this.identifier = CodeInputView.EMPTY_TEXT;
            this.mode = "both";
            this.mutipleSelection = SplashScreen.track.spmD;
            this.maxSelect = 9;
            this.isLastPic = true;
            this.needZoom = true;
            this.needLogin = false;
            this.images = null;
            this.needBase64 = false;
        }

        public UploadParams(UploadParams uploadParams) {
            this.identifier = CodeInputView.EMPTY_TEXT;
            this.mode = "both";
            this.mutipleSelection = SplashScreen.track.spmD;
            this.maxSelect = 9;
            this.isLastPic = true;
            this.needZoom = true;
            this.needLogin = false;
            this.images = null;
            this.needBase64 = false;
            this.filePath = uploadParams.filePath;
            this.localUrl = uploadParams.localUrl;
            this.type = uploadParams.type;
            this.f487v = uploadParams.f487v;
            this.bizCode = uploadParams.bizCode;
            this.extraData = uploadParams.extraData;
            this.identifier = uploadParams.identifier;
            this.mode = uploadParams.mode;
            this.mutipleSelection = uploadParams.mutipleSelection;
            this.maxSelect = uploadParams.maxSelect;
            this.isLastPic = uploadParams.isLastPic;
            this.images = uploadParams.images;
            this.needZoom = uploadParams.needZoom;
            this.needLogin = uploadParams.needLogin;
            this.needBase64 = uploadParams.needBase64;
        }
    }
}
