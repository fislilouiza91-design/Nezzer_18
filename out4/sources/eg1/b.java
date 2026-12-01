package eg1;

import android.app.Application;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import anetwork.channel.aidl.NetworkResponse;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.model.PhotoFrom;
import com.etao.feimagesearch.result.n;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.android.trade.event.EventConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends hg1.e {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public class a extends hg1.e {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // hg1.e
        public final void a() {
            Bitmap bitmap;
            Handler handler;
            b bVar = b.this;
            e eVar = bVar.b;
            int i = this.a;
            if (bVar.a != eVar.n || eVar.g) {
                return;
            }
            if (i == -1) {
                eVar.a();
                if (eVar.a != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 20001;
                    messageObtain.arg1 = -1;
                    eVar.a.sendMessage(messageObtain);
                    return;
                }
                return;
            }
            if (i == -1000 || (bitmap = eVar.d) == null || bitmap.getWidth() <= 0 || eVar.d.getHeight() <= 0) {
                eVar.a();
                if (eVar.a != null) {
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = 20001;
                    messageObtain2.arg1 = eVar.h;
                    eVar.a.sendMessage(messageObtain2);
                    return;
                }
                return;
            }
            Handler handler2 = eVar.a;
            if (handler2 != null) {
                handler2.sendEmptyMessage(20002);
            }
            if ((eVar.b.isRemotePic() || !eVar.d()) && (handler = eVar.a) != null) {
                handler.sendEmptyMessage(EventConstants.EVENT_ID_BASE_DETAIL);
            }
        }
    }

    public b(e eVar, int i) {
        this.b = eVar;
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0202  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:286:0x04cb A[Catch: all -> 0x04b5, IOException -> 0x04d5, PHI: r12
      0x04cb: PHI (r12v4 java.io.FileOutputStream) = (r12v3 java.io.FileOutputStream), (r12v5 java.io.FileOutputStream) binds: [B:285:0x04c9, B:289:0x04d2] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x04d5, blocks: (B:268:0x04b1, B:286:0x04cb), top: B:314:0x049c }] */
    @Override // hg1.e
    public final void a() {
        int i;
        Bitmap bitmapDecodeFile;
        hg1.b bVar;
        List list;
        File file;
        Bitmap bitmap;
        Bitmap bitmap2;
        String path;
        String string;
        String str;
        e eVar = this.b;
        if (this.a != eVar.n || eVar.g) {
            i = -1;
        } else {
            IrpParamModel irpParamModel = eVar.b;
            i = FlowControl.DELAY_MAX_BRUSH;
            if (irpParamModel == null) {
                eVar.a();
                eVar.h = -2;
            } else {
                int orientation = irpParamModel.getOrientation();
                Uri picUrl = eVar.b.getPicUrl();
                if (picUrl == null || TextUtils.isEmpty(picUrl.toString())) {
                    eVar.h = -2;
                } else {
                    FileOutputStream fileOutputStream = null;
                    if (eVar.b.getPhotoFrom() == PhotoFrom.Values.ALBUM) {
                        String scheme = picUrl.getScheme();
                        if (scheme != null && scheme.equals("content")) {
                            try {
                                Cursor cursorQuery = MediaStore.Images.Media.query(eVar.f.getContentResolver(), picUrl, new String[]{"_data"}, null, null, null);
                                string = (cursorQuery == null || !cursorQuery.moveToFirst()) ? null : cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                                try {
                                    cursorQuery.close();
                                } catch (Exception unused) {
                                }
                            } catch (Exception unused2) {
                                string = null;
                            }
                            path = string;
                        } else {
                            path = picUrl.getPath();
                        }
                        if (path != null) {
                            path = path.toLowerCase();
                        }
                        if ("https".equals(scheme) || "http".equals(scheme)) {
                            str = "remote";
                        } else {
                            str = "undefine";
                            if (path != null) {
                                if (path.contains("拍立淘/")) {
                                    str = "pailitao";
                                } else if (path.contains("taobao/")) {
                                    str = "taobao";
                                } else if (path.contains("weixin/")) {
                                    str = "weixin";
                                } else if (path.contains("weibo/")) {
                                    str = "weibo";
                                } else if (path.contains("downloads/") || path.contains("下载/")) {
                                    str = "download";
                                } else if (path.contains("zhihu/") || path.contains("知乎/")) {
                                    str = "zhihu";
                                } else if (path.contains("screenshot/") || path.contains("screenshots/") || path.contains("截屏/")) {
                                    str = "screenshot";
                                } else if (path.contains("pinduoduo/")) {
                                    str = "pdd";
                                } else if (path.contains("smzdm")) {
                                    str = "smzdm";
                                } else if (path.contains("camera/")) {
                                    str = "camera";
                                } else if (path.contains("yoho/")) {
                                    str = "yoho";
                                } else if (path.contains("dcim/") || path.contains("相册/")) {
                                    str = "dcim";
                                }
                            }
                        }
                        xf1.f.a.g(n.d, "img_src", xf1.f.a(new String[]{"src", str, "path", path}));
                    }
                    if (eVar.b.getPhotoFrom() == PhotoFrom.Values.OPE || eVar.b.isRemotePic()) {
                        String strA = yf1.b.a(picUrl.toString());
                        if (eVar.d != null) {
                            i = 0;
                        } else if (eVar.f != null && !eVar.g) {
                            if (TextUtils.isEmpty(picUrl.toString())) {
                                eVar.h = -2;
                            } else {
                                String strA2 = xf1.a.a.a(strA, picUrl.toString());
                                Application application = eVar.f;
                                if (TextUtils.isEmpty(strA2) || application == null) {
                                    bitmapDecodeFile = null;
                                } else {
                                    try {
                                        String strA3 = kg1.b.a(strA2);
                                        bitmapDecodeFile = BitmapFactory.decodeFile(application.getExternalCacheDir().getPath().concat("/imagesearch").concat("/" + strA3));
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        bitmapDecodeFile = null;
                                    } catch (OutOfMemoryError unused3) {
                                        bitmapDecodeFile = null;
                                    }
                                }
                                eVar.d = bitmapDecodeFile;
                                if (bitmapDecodeFile != null) {
                                    if (!eVar.g) {
                                        i = 0;
                                    }
                                } else if (!eVar.g) {
                                    if (eVar.d == null) {
                                        if (TextUtils.isEmpty(strA2)) {
                                            bVar = new hg1.b();
                                        } else {
                                            try {
                                                NetworkResponse networkResponseF = new y3.a(am1.d.b.a(), 1).f(new anetwork.channel.entity.j(strA2));
                                                int statusCode = networkResponseF.getStatusCode();
                                                if (statusCode == 200) {
                                                    Map connHeadFields = networkResponseF.getConnHeadFields();
                                                    if (connHeadFields != null && (list = (List) connHeadFields.get(HttpUrlTransport.HEADER_CONTENT_TYPE)) != null && list.size() > 0) {
                                                        String str2 = (String) list.get(0);
                                                        if (str2.contains("charset=")) {
                                                            str2.substring(str2.indexOf("charset=") + 8).getClass();
                                                        }
                                                    }
                                                    byte[] bytedata = networkResponseF.getBytedata();
                                                    bVar = new hg1.b();
                                                    bVar.a = bytedata;
                                                } else {
                                                    String.valueOf(statusCode);
                                                    networkResponseF.getDesc();
                                                    bVar = new hg1.b();
                                                }
                                            } catch (Exception e2) {
                                                xf1.e.b("HttpUtil", "fail to request with the url" + strA2);
                                                e2.getMessage();
                                                bVar = new hg1.b();
                                            }
                                        }
                                        byte[] bArr = bVar.a;
                                        if (bArr == null || bArr.length == 0) {
                                            eVar.h = -4;
                                        } else if (!eVar.g) {
                                            try {
                                                eVar.d = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                            } catch (OutOfMemoryError unused4) {
                                                eVar.d = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                                            }
                                            Bitmap bitmap3 = eVar.d;
                                            if (bitmap3 != null) {
                                                Application application2 = eVar.f;
                                                String strA4 = kg1.b.a(strA2);
                                                if (application2 != null && Environment.getExternalStorageState().equals("mounted")) {
                                                    try {
                                                        application2.getApplicationContext().getResources();
                                                        File file2 = new File(application2.getExternalCacheDir().getPath().concat("/imagesearch"));
                                                        if (file2.exists() || file2.mkdirs()) {
                                                            file = new File(file2.getPath() + File.separator + strA4);
                                                        } else {
                                                            "ImageSearch-".concat("MyCameraApp");
                                                            file = null;
                                                        }
                                                    } catch (Exception e3) {
                                                        if (e3.getMessage() != null) {
                                                            "ImageSearch-".concat("MediaUtil getOutputMediaFile error:");
                                                        }
                                                    }
                                                } else {
                                                    file = null;
                                                }
                                                if (file != null) {
                                                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                                                    synchronized (kg1.c.class) {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (!bitmap3.isRecycled()) {
                                                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                                                            try {
                                                                                bitmap3.compress(compressFormat, 50, fileOutputStream2);
                                                                                fileOutputStream2.flush();
                                                                                fileOutputStream2.close();
                                                                            } catch (FileNotFoundException e4) {
                                                                                e = e4;
                                                                                fileOutputStream = fileOutputStream2;
                                                                                e.printStackTrace();
                                                                                if (fileOutputStream != null) {
                                                                                    fileOutputStream.close();
                                                                                }
                                                                            } catch (IOException e5) {
                                                                                e = e5;
                                                                                fileOutputStream = fileOutputStream2;
                                                                                e.printStackTrace();
                                                                                if (fileOutputStream != null) {
                                                                                    fileOutputStream.close();
                                                                                }
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                fileOutputStream = fileOutputStream2;
                                                                                if (fileOutputStream != null) {
                                                                                    try {
                                                                                        fileOutputStream.close();
                                                                                    } catch (IOException unused5) {
                                                                                    }
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    throw th3;
                                                                }
                                                            } catch (FileNotFoundException e6) {
                                                                e = e6;
                                                            } catch (IOException e7) {
                                                                e = e7;
                                                            }
                                                        } catch (IOException unused6) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (!eVar.g) {
                                        i = 0;
                                    }
                                }
                            }
                        }
                    } else if (TextUtils.isEmpty(picUrl.toString())) {
                        eVar.h = -2;
                    } else {
                        int quality = IrpParamModel.getQuality(eVar.f);
                        int maxSize = IrpParamModel.getMaxSize(eVar.f);
                        if (!eVar.g && eVar.b.getPhotoFrom() == PhotoFrom.Values.ALBUM && picUrl.toString().startsWith("/")) {
                            picUrl.toString();
                            Bitmap bitmapC = kg1.c.c(eVar.f, picUrl, maxSize, 1);
                            if (!eVar.g) {
                                eVar.d = kg1.c.a(bitmapC, orientation, maxSize);
                                if (!eVar.g) {
                                    if (eVar.d != null && !eVar.g) {
                                        eVar.c = Uri.parse(hg1.c.b(eVar.f, eVar.d, quality));
                                    }
                                    if (eVar.d != null) {
                                        i = 0;
                                    }
                                }
                            }
                        } else {
                            String scheme2 = picUrl.getScheme();
                            if (scheme2 == null) {
                                if (eVar.d()) {
                                    eVar.c = picUrl;
                                    eVar.a.sendEmptyMessage(EventConstants.EVENT_ID_BASE_DETAIL);
                                    if (!eVar.g) {
                                        if (eVar.d != null || eVar.g) {
                                            eVar.h = -3;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                } else if (!eVar.g) {
                                    eVar.d = kg1.c.a(kg1.c.c(eVar.f, picUrl, maxSize, 1), orientation, maxSize);
                                    if (!eVar.g && (bitmap2 = eVar.d) != null) {
                                        eVar.c = Uri.parse(hg1.c.b(eVar.f, bitmap2, quality));
                                    }
                                    if (eVar.d != null) {
                                    }
                                    eVar.h = -3;
                                }
                            } else if (scheme2.equals(MonitorCacheEvent.CACHE_FILE)) {
                                if (eVar.d()) {
                                    eVar.a.sendEmptyMessage(EventConstants.EVENT_ID_BASE_DETAIL);
                                    if (!eVar.g) {
                                        if (eVar.d != null) {
                                        }
                                        eVar.h = -3;
                                    }
                                } else if (!eVar.g) {
                                    eVar.d = kg1.c.a(kg1.c.c(eVar.f, picUrl, maxSize, 1), orientation, maxSize);
                                    if (!eVar.g) {
                                        eVar.c = Uri.parse(hg1.c.b(eVar.f, eVar.d, quality));
                                        if (eVar.d != null) {
                                        }
                                        eVar.h = -3;
                                    }
                                }
                            } else if (!scheme2.equals("content")) {
                                if (eVar.d != null) {
                                }
                                eVar.h = -3;
                            } else if (!eVar.g) {
                                Bitmap bitmapC2 = kg1.c.c(eVar.f, picUrl, maxSize, 1);
                                eVar.d = bitmapC2;
                                if (orientation != 0 && bitmapC2 != null) {
                                    Matrix matrix = new Matrix();
                                    matrix.setRotate(orientation, bitmapC2.getWidth() / 2.0f, bitmapC2.getHeight() / 2.0f);
                                    try {
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapC2, 0, 0, bitmapC2.getWidth(), bitmapC2.getHeight(), matrix, true);
                                        if (bitmapC2 != bitmapCreateBitmap) {
                                            bitmapC2.recycle();
                                            bitmapC2 = bitmapCreateBitmap;
                                        }
                                    } catch (OutOfMemoryError unused7) {
                                    }
                                }
                                eVar.d = bitmapC2;
                                if (!eVar.g && (bitmap = eVar.d) != null) {
                                    eVar.c = Uri.parse(hg1.c.b(eVar.f, bitmap, quality));
                                }
                                if (eVar.d != null) {
                                }
                                eVar.h = -3;
                            }
                        }
                    }
                }
            }
        }
        new Handler(Looper.getMainLooper()).post(new a(i));
    }
}
