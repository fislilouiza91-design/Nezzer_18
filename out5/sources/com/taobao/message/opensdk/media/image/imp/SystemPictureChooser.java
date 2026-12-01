package com.taobao.message.opensdk.media.image.imp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.FileUtil;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.media.image.ExifBitmapProcessor;
import com.taobao.message.opensdk.media.image.ImageInfo;
import com.taobao.message.opensdk.media.image.PictureChooser;
import com.taobao.message.opensdk.util.BitmapUtil;
import com.taobao.message.opensdk.util.ImageTool;
import com.taobao.message.uicommon.listener.OnPageBackListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SystemPictureChooser implements PictureChooser, OnPageBackListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SystemPictureChooser";
    private Activity mActivity;
    private PictureChooser.OnChooseImageListener mListener;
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
        private PictureChooser.OnChooseImageListener callback;
        File file;
        private String filename;
        private String mPath;

        public AsyncSaveFileTask(Bitmap bitmap, String str, String str2, PictureChooser.OnChooseImageListener onChooseImageListener) {
            this.bmp = bitmap;
            this.filename = str;
            this.mPath = TextUtils.isEmpty(str2) ? FileUtil.getCacheDir(Env.getApplication()) : str2;
            this.callback = onChooseImageListener;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:42:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        public Integer doInBackground(Object... objArr) throws Throwable {
            FileOutputStream fileOutputStream;
            Throwable th;
            Exception e;
            int i;
            int i2 = 1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-595619413")) {
                return (Integer) iSurgeon.surgeon$dispatch("-595619413", new Object[]{this, objArr});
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
                            i = this.file.length() > 10485760 ? 2 : 0;
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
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
                i2 = i;
            }
            return Integer.valueOf(i2);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430779502")) {
                iSurgeon.surgeon$dispatch("1430779502", new Object[]{this, num});
                return;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    MessageLog.e(SystemPictureChooser.TAG, "Fail_Get Image.");
                    PictureChooser.OnChooseImageListener onChooseImageListener = this.callback;
                    if (onChooseImageListener != null) {
                        onChooseImageListener.onChooseImageFinish(null);
                    }
                } else if (iIntValue == 2) {
                    MessageLog.e(SystemPictureChooser.TAG, "Fail_Full Image.");
                    PictureChooser.OnChooseImageListener onChooseImageListener2 = this.callback;
                    if (onChooseImageListener2 != null) {
                        onChooseImageListener2.onChooseImageFinish(null);
                    }
                }
            } else if (this.bmp == null || this.file == null) {
                PictureChooser.OnChooseImageListener onChooseImageListener3 = this.callback;
                if (onChooseImageListener3 != null) {
                    onChooseImageListener3.onChooseImageFinish(null);
                }
            } else {
                ImageInfo imageInfo = new ImageInfo();
                imageInfo.origPath = this.file.getAbsolutePath();
                imageInfo.origWidth = this.bmp.getWidth();
                imageInfo.origHeight = this.bmp.getHeight();
                PictureChooser.OnChooseImageListener onChooseImageListener4 = this.callback;
                if (onChooseImageListener4 != null) {
                    onChooseImageListener4.onChooseImageFinish(new ArrayList<ImageInfo>(imageInfo) { // from class: com.taobao.message.opensdk.media.image.imp.SystemPictureChooser.AsyncSaveFileTask.1
                        final /* synthetic */ ImageInfo val$message;

                        {
                            this.val$message = imageInfo;
                            add(imageInfo);
                        }
                    });
                }
            }
            Bitmap bitmap = this.bmp;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public SystemPictureChooser(Activity activity, int i) {
        this.mActivity = activity;
        this.mRequestCode = i;
    }

    @SuppressLint({"NewApi"})
    public static String getFilePathFromUri(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2124603819")) {
            return (String) iSurgeon.surgeon$dispatch("2124603819", new Object[]{context, uri, strArr, str, strArr2, str2});
        }
        String[] strArr3 = {"_data"};
        Cursor cursorQuery = context.getContentResolver().query(uri, strArr3, str, strArr2, str2);
        String path = "file".equalsIgnoreCase(uri.getScheme()) ? uri.getPath() : null;
        if (cursorQuery != null) {
            if (!cursorQuery.moveToFirst()) {
                cursorQuery.close();
                return path;
            }
            path = cursorQuery.getString(cursorQuery.getColumnIndex(strArr3[0]));
            cursorQuery.close();
        }
        if (Env.isDebug()) {
            MessageLog.d(TAG, "ChatImageManager  4 isKitKat=true");
        }
        if ("content".equalsIgnoreCase(uri.getScheme()) && (path == null || "".equals(path))) {
            if (Env.isDebug()) {
                MessageLog.d(TAG, "ChatImageManager 5 isKitKat action");
            }
            try {
                String documentId = DocumentsContract.getDocumentId(uri);
                if (Env.isDebug()) {
                    MessageLog.d(TAG, "ChatImageManager 6 ;wholeID=" + documentId);
                }
                String[] strArr4 = {"_data"};
                Cursor cursorQuery2 = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr4, "_id=?", new String[]{documentId.split(":")[1]}, null);
                int columnIndex = cursorQuery2.getColumnIndex(strArr4[0]);
                if (cursorQuery2.moveToFirst()) {
                    path = cursorQuery2.getString(columnIndex);
                }
                cursorQuery2.close();
                if (Env.isDebug()) {
                    MessageLog.d(TAG, "ChatImageManager 7 6 isKitKat over");
                }
                return path;
            } catch (Exception e) {
                if (Env.isDebug()) {
                    MessageLog.d(TAG, "ChatImageManager 8 isKitKat error:" + e.getMessage());
                }
            }
        }
        return path;
    }

    public static long getFileSize(File file) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553181151")) {
            return ((Long) iSurgeon.surgeon$dispatch("-553181151", new Object[]{file})).longValue();
        }
        if (file != null && file.exists()) {
            return new FileInputStream(file).available();
        }
        return 0L;
    }

    @Override // com.taobao.message.opensdk.media.image.PictureChooser
    public void doChoosePicture(String str, PictureChooser.OnChooseImageListener onChooseImageListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528068673")) {
            iSurgeon.surgeon$dispatch("-528068673", new Object[]{this, str, onChooseImageListener});
            return;
        }
        if (this.mActivity == null) {
            return;
        }
        this.mSavePath = str;
        this.mListener = onChooseImageListener;
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        this.mActivity.startActivityForResult(intent, this.mRequestCode);
    }

    @Override // com.taobao.message.uicommon.listener.OnPageBackListener
    public void onBack(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097606264")) {
            iSurgeon.surgeon$dispatch("2097606264", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        if (i2 != -1) {
            return;
        }
        String filePathFromUri = getFilePathFromUri(Env.getApplication(), intent.getData(), null, null, null, null);
        if (TextUtils.isEmpty(filePathFromUri)) {
            Toast.makeText(this.mActivity, ConfigManager.getInstance().getMultiLanguageProvider().getString("message_failed_tosend", (String) null), 0).show();
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePathFromUri, options);
        int iCeil = (int) Math.ceil(options.outHeight / 2400.0f);
        int iCeil2 = (int) Math.ceil(options.outWidth / 1800.0f);
        if (iCeil > 1 && iCeil2 > 1) {
            if (iCeil > iCeil2) {
                options.inSampleSize = iCeil;
            } else {
                options.inSampleSize = iCeil2;
            }
        }
        int pictureDegree = ImageTool.readPictureDegree(filePathFromUri);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(filePathFromUri, options);
        Bitmap bitmapProcess = new ExifBitmapProcessor().process(filePathFromUri, null, bitmapDecodeFile);
        if (bitmapProcess != null) {
            bitmapDecodeFile = bitmapProcess;
        }
        Bitmap bitmapRotate = BitmapUtil.rotate(bitmapDecodeFile, pictureDegree);
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if ((i3 * i4) / 4320000 > 3) {
            bitmapRotate = iCeil > iCeil2 ? Bitmap.createScaledBitmap(bitmapRotate, i4 / iCeil, i3 / iCeil, false) : Bitmap.createScaledBitmap(bitmapRotate, i4 / iCeil2, i3 / iCeil2, false);
        }
        new AsyncSaveFileTask(bitmapRotate, String.valueOf(System.currentTimeMillis() + ".jpg"), this.mSavePath, this.mListener).execute(new Object[0]);
    }
}
