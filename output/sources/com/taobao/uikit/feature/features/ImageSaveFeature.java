package com.taobao.uikit.feature.features;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.taobao.uikit.feature.callback.ImageSaveCallback;
import com.taobao.uikit.feature.callback.TouchEventCallback;
import com.taobao.uikit.feature.view.TBackFragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageSaveFeature extends AbsFeature<ImageView> implements ImageSaveCallback, TouchEventCallback {
    public static final int IMAGE_SAVE_REQUEST_CODE = 1502;
    private Context mContext;
    private Dialog mDialog;
    private SaveFileTask mSaveFileTask;
    private PointF mStartPoint = new PointF();
    private Bitmap mSaveBmp = null;
    private boolean mActive = false;
    private HashMap<String, ImageSaveFeatureCallback> mChoices = new HashMap<>();

    public interface ImageSaveFeatureCallback {
        void doMethod(ImageView imageView);
    }

    public class SaveFileTask extends AsyncTask<Object, Void, Integer> {
        private static final int FAIL_FULL = 2;
        private static final int FAIL_GET = 1;
        private static final int SUCCESS_SAVE = 0;
        private Uri mUri;

        private SaveFileTask() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:30:0x005f A[Catch: IOException -> 0x005b, TRY_LEAVE, TryCatch #7 {IOException -> 0x005b, blocks: (B:26:0x0054, B:30:0x005f), top: B:53:0x0054 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0075 A[Catch: IOException -> 0x0071, TRY_LEAVE, TryCatch #3 {IOException -> 0x0071, blocks: (B:35:0x006a, B:39:0x0075), top: B:49:0x006a }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileOutputStream, java.io.OutputStream] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // android.os.AsyncTask
        public Integer doInBackground(Object... objArr) throws Throwable {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
            int i12 = 0;
            this.mUri = (Uri) objArr[0];
            Bitmap bitmap = (Bitmap) objArr[1];
            if (bitmap != null) {
                ?? r1 = 0;
                fileOutputStream = null;
                FileOutputStream fileOutputStream = null;
                r1 = 0;
                try {
                    try {
                        parcelFileDescriptorOpenFileDescriptor = ImageSaveFeature.this.mContext.getContentResolver().openFileDescriptor(this.mUri, "w");
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            try {
                                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                                bitmap.compress(compressFormat, 100, fileOutputStream2);
                                try {
                                    fileOutputStream2.flush();
                                    fileOutputStream2.close();
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                    r1 = compressFormat;
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                    r1 = compressFormat;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                        }
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                        i12 = 2;
                                        r1 = fileOutputStream;
                                        return Integer.valueOf(i12);
                                    }
                                } else if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                }
                                i12 = 2;
                                r1 = fileOutputStream;
                            } catch (Throwable th2) {
                                th = th2;
                                r1 = fileOutputStream2;
                                if (r1 != 0) {
                                    try {
                                        r1.flush();
                                        r1.close();
                                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                                            parcelFileDescriptorOpenFileDescriptor.close();
                                        }
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                        throw th;
                                    }
                                } else if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                }
                                throw th;
                            }
                        } catch (Exception e16) {
                            e = e16;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e17) {
                    e = e17;
                    parcelFileDescriptorOpenFileDescriptor = null;
                } catch (Throwable th4) {
                    th = th4;
                    parcelFileDescriptorOpenFileDescriptor = null;
                }
            } else {
                i12 = 1;
            }
            return Integer.valueOf(i12);
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                Toast.makeText(ImageSaveFeature.this.mContext.getApplicationContext(), ImageSaveFeature.this.getStringResource(2131891532), 0).show();
                if (ImageSaveFeature.this.checkSavePlan()) {
                    ImageSaveFeature.this.notifyNewMedia(this.mUri);
                    return;
                }
                return;
            }
            if (iIntValue == 1) {
                Toast.makeText(ImageSaveFeature.this.mContext.getApplicationContext(), ImageSaveFeature.this.getStringResource(2131891531), 0).show();
            } else {
                if (iIntValue != 2) {
                    return;
                }
                Toast.makeText(ImageSaveFeature.this.mContext.getApplicationContext(), ImageSaveFeature.this.getStringResource(2131891530), 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkSavePlan() {
        return Build.VERSION.SDK_INT <= 28 && this.mContext.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog() {
        Dialog dialog = this.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mDialog.dismiss();
        this.mDialog = null;
    }

    private Bitmap getBitmap(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (!(drawable == null && (drawable = imageView.getBackground()) == null) && (drawable instanceof BitmapDrawable)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getStringResource(int i12) {
        return this.mContext.getResources().getString(i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyNewMedia(Uri uri) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uri);
        this.mContext.sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveImageView(ImageView imageView) {
        Bitmap bitmap = getBitmap(imageView);
        this.mSaveBmp = bitmap;
        if (bitmap == null) {
            Toast.makeText(this.mContext.getApplicationContext(), getStringResource(2131891531), 0).show();
            return;
        }
        if (checkSavePlan()) {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            if (!externalStoragePublicDirectory.exists() && !externalStoragePublicDirectory.mkdirs()) {
                Toast.makeText(this.mContext.getApplicationContext(), getStringResource(2131891529), 0).show();
                return;
            }
            saveImageFile(Uri.fromFile(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString() + MMYYInputEditText.Separator + imageView.toString().hashCode() + ".png")), this.mSaveBmp);
            return;
        }
        String str = imageView.toString().hashCode() + ".png";
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.TITLE", str);
        Context baseContext = this.mContext;
        while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity)) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        if (baseContext == null || !(baseContext instanceof Activity)) {
            Toast.makeText(this.mContext.getApplicationContext(), getStringResource(2131891529), 0).show();
            return;
        }
        FragmentManager fragmentManager = ((Activity) baseContext).getFragmentManager();
        TBackFragment tBackFragment = (TBackFragment) fragmentManager.findFragmentByTag("TBackFragment");
        if (tBackFragment == null) {
            tBackFragment = new TBackFragment();
            fragmentManager.beginTransaction().add(tBackFragment, "TBackFragment").commit();
            fragmentManager.executePendingTransactions();
        }
        tBackFragment.setImageSaveFeature(this);
        tBackFragment.startActivityForResult(intent, IMAGE_SAVE_REQUEST_CODE);
    }

    @SuppressLint({"InflateParams"})
    private void showDialog() {
        if (this.mChoices.size() <= 0) {
            return;
        }
        Context context = this.mContext;
        if (context != null && (context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        this.mDialog = new Dialog(this.mContext, 2131953210);
        LayoutInflater layoutInflater = (LayoutInflater) this.mContext.getSystemService("layout_inflater");
        ViewGroup viewGroup = (LinearLayout) layoutInflater.inflate(2131560874, (ViewGroup) null);
        Iterator<String> it = this.mChoices.keySet().iterator();
        while (it.hasNext()) {
            TextView textView = (TextView) layoutInflater.inflate(2131560873, viewGroup, false);
            String next = it.next();
            textView.setText(next);
            final ImageSaveFeatureCallback imageSaveFeatureCallback = this.mChoices.get(next);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.uikit.feature.features.ImageSaveFeature.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    imageSaveFeatureCallback.doMethod(ImageSaveFeature.this.getHost());
                    ImageSaveFeature.this.dismissDialog();
                }
            });
            viewGroup.addView(textView);
            if (it.hasNext()) {
                viewGroup.addView(layoutInflater.inflate(2131560872, viewGroup, false));
            }
        }
        this.mDialog.setContentView(viewGroup);
        this.mDialog.show();
    }

    public void addDialogChoice(String str, ImageSaveFeatureCallback imageSaveFeatureCallback) {
        this.mChoices.put(str, imageSaveFeatureCallback);
    }

    @Override // com.taobao.uikit.feature.callback.TouchEventCallback
    public void afterDispatchTouchEvent(MotionEvent motionEvent) {
    }

    @Override // com.taobao.uikit.feature.callback.TouchEventCallback
    public void afterOnTouchEvent(MotionEvent motionEvent) {
    }

    @Override // com.taobao.uikit.feature.callback.ImageSaveCallback
    public void afterPerformLongClick() {
    }

    @Override // com.taobao.uikit.feature.callback.TouchEventCallback
    public void beforeDispatchTouchEvent(MotionEvent motionEvent) {
    }

    @Override // com.taobao.uikit.feature.callback.TouchEventCallback
    public void beforeOnTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & CommonSearchBar.STROKE_ALPHA_OPAQUE;
        if (action == 0) {
            this.mStartPoint.set(motionEvent.getX(), motionEvent.getY());
            this.mActive = true;
            return;
        }
        if (action != 2) {
            if (action != 5) {
                return;
            }
            this.mActive = false;
            dismissDialog();
            return;
        }
        float x12 = motionEvent.getX() - this.mStartPoint.x;
        float y12 = motionEvent.getY() - this.mStartPoint.y;
        if (Math.abs(x12) > 10.0f || Math.abs(y12) > 10.0f) {
            this.mActive = false;
            dismissDialog();
        }
    }

    @Override // com.taobao.uikit.feature.callback.ImageSaveCallback
    public void beforePerformLongClick() {
        if (this.mActive) {
            showDialog();
        }
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public void constructor(Context context, AttributeSet attributeSet, int i12) {
    }

    public void onActivityResult(int i12, int i13, Intent intent) {
        if (i12 == 1502 && i13 == -1) {
            saveImageFile(intent.getData(), this.mSaveBmp);
        }
    }

    public void saveImageFile(Uri uri, Bitmap bitmap) {
        SaveFileTask saveFileTask = this.mSaveFileTask;
        if (saveFileTask == null || AsyncTask.Status.RUNNING != saveFileTask.getStatus()) {
            SaveFileTask saveFileTask2 = new SaveFileTask();
            this.mSaveFileTask = saveFileTask2;
            saveFileTask2.execute(uri, bitmap);
        }
    }

    @Override // com.taobao.uikit.feature.features.AbsFeature
    public void setHost(ImageView imageView) {
        super.setHost(imageView);
        Context context = imageView.getContext();
        this.mContext = context;
        if (context != null) {
            this.mChoices.put(context.getResources().getString(2131891528), new ImageSaveFeatureCallback() { // from class: com.taobao.uikit.feature.features.ImageSaveFeature.1
                @Override // com.taobao.uikit.feature.features.ImageSaveFeature.ImageSaveFeatureCallback
                public void doMethod(ImageView imageView2) {
                    ImageSaveFeature.this.saveImageView(imageView2);
                }
            });
        }
    }
}
