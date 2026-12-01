package com.taobao.message.opensdk.media.image.imp;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.FileUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.media.image.Camera;
import com.taobao.message.opensdk.media.image.ExifBitmapProcessor;
import com.taobao.message.opensdk.media.image.ImageInfo;
import com.taobao.message.opensdk.util.BitmapUtil;
import com.taobao.message.opensdk.util.ImageTool;
import com.taobao.message.uicommon.listener.OnPageBackListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SystemCamera implements Camera, OnPageBackListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SystemCamera";
    private Activity mActivity;
    private Camera.OnCaptureImageListener mListener;
    private int mRequestCode;
    private String mSavePath;
    private final int oWidth = 1800;
    private final int oHeight = 2400;

    public class AsyncSaveFileTask extends AsyncTask<Object, Void, Integer> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final int FAIL_FULL = 2;
        private static final int FAIL_GET = 1;
        private static final int SUCCESS_SAVE = 0;
        private Bitmap bmp;
        private Camera.OnCaptureImageListener callback;
        File file;
        private String filename;
        String mPath;

        public AsyncSaveFileTask(String str, Bitmap bitmap, String str2, Camera.OnCaptureImageListener onCaptureImageListener) {
            this.bmp = bitmap;
            this.filename = str2;
            this.callback = onCaptureImageListener;
            this.mPath = TextUtils.isEmpty(str) ? FileUtil.getCacheDir(Env.getApplication()) : str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:38:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        public Integer doInBackground(Object... objArr) throws Throwable {
            FileOutputStream fileOutputStream;
            Throwable th;
            Exception e;
            int i = 1;
            int i2 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1441428083")) {
                return (Integer) iSurgeon.surgeon$dispatch("1441428083", new Object[]{this, objArr});
            }
            if (this.bmp != null) {
                try {
                    File file = new File(this.mPath, this.filename);
                    this.file = file;
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(this.file);
                    try {
                        try {
                            this.bmp.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            i2 = 2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    fileOutputStream = null;
                    e = e4;
                } catch (Throwable th3) {
                    fileOutputStream = null;
                    th = th3;
                    if (fileOutputStream != null) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                    throw th;
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                i = i2;
            }
            return Integer.valueOf(i);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1918010714")) {
                iSurgeon.surgeon$dispatch("-1918010714", new Object[]{this, num});
                return;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    MessageLog.e(SystemCamera.TAG, "Fail_Get Image.");
                    Camera.OnCaptureImageListener onCaptureImageListener = this.callback;
                    if (onCaptureImageListener != null) {
                        onCaptureImageListener.onCaptureImageSaveError();
                    }
                } else if (iIntValue == 2) {
                    MessageLog.e(SystemCamera.TAG, "Fail_Full Image.");
                    Camera.OnCaptureImageListener onCaptureImageListener2 = this.callback;
                    if (onCaptureImageListener2 != null) {
                        onCaptureImageListener2.onCaptureImageSaveError();
                    }
                }
            } else if (this.bmp == null || this.file == null) {
                Camera.OnCaptureImageListener onCaptureImageListener3 = this.callback;
                if (onCaptureImageListener3 != null) {
                    onCaptureImageListener3.onCaptureImageSaveFinish(null);
                }
            } else {
                ImageInfo imageInfo = new ImageInfo();
                imageInfo.origPath = this.file.getAbsolutePath();
                imageInfo.origWidth = this.bmp.getWidth();
                imageInfo.origHeight = this.bmp.getHeight();
                Camera.OnCaptureImageListener onCaptureImageListener4 = this.callback;
                if (onCaptureImageListener4 != null) {
                    onCaptureImageListener4.onCaptureImageSaveFinish(imageInfo);
                }
            }
            Bitmap bitmap = this.bmp;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public SystemCamera(Activity activity, int i) {
        this.mActivity = activity;
        this.mRequestCode = i;
    }

    @Override // com.taobao.message.opensdk.media.image.Camera
    public void doTakePhoto(String str, Camera.OnCaptureImageListener onCaptureImageListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "307729084")) {
            iSurgeon.surgeon$dispatch("307729084", new Object[]{this, str, onCaptureImageListener});
            return;
        }
        this.mListener = onCaptureImageListener;
        this.mSavePath = str;
        MessageLog.i(TAG, " into doTakePhoto() .0 !");
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        String diskCacheDir = FileUtil.getDiskCacheDir(Env.getApplication().getApplicationContext(), "image.jpg");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.setFlags(2);
            intent.putExtra("output", FileProvider.getUriForFile(this.mActivity, this.mActivity.getPackageName() + ".fileprovider", new File(diskCacheDir)));
        } else {
            intent.putExtra("output", Uri.fromFile(new File(diskCacheDir)));
        }
        intent.putExtra("android.intent.extra.videoQuality", 1);
        this.mActivity.startActivityForResult(intent, this.mRequestCode);
    }

    @Override // com.taobao.message.uicommon.listener.OnPageBackListener
    public void onBack(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867223216")) {
            iSurgeon.surgeon$dispatch("1867223216", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        if (i2 != -1) {
            return;
        }
        String str = FileUtil.getCacheDir(Env.getApplication()) + "/image.jpg";
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int iCeil = (int) Math.ceil(options.outHeight / 2400.0f);
        int iCeil2 = (int) Math.ceil(options.outWidth / 1800.0f);
        if (iCeil > 1 && iCeil2 > 1) {
            if (iCeil > iCeil2) {
                options.inSampleSize = iCeil;
            } else {
                options.inSampleSize = iCeil2;
            }
        }
        int pictureDegree = ImageTool.readPictureDegree(str);
        options.inJustDecodeBounds = false;
        new ExifBitmapProcessor().process(str, null, BitmapFactory.decodeFile(str, options));
        Bitmap bitmapRotate = BitmapUtil.rotate(BitmapFactory.decodeFile(str, options), pictureDegree);
        new AsyncSaveFileTask(this.mSavePath, bitmapRotate, String.valueOf(System.currentTimeMillis() + ".jpg"), this.mListener).execute(new Object[0]);
    }
}
