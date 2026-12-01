package fg1;

import android.R;
import android.app.Activity;
import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import com.etao.feimagesearch.model.ModelConstant;
import com.etao.imagesearch.component.preview.AlbumImageVO;
import com.etao.imagesearch.component.preview.PreviewManager;
import com.etao.imagesearch.ui.RoundImageView;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f52793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PreviewManager.Direction f52794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f52795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f52797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f52798f = new Handler();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.etao.feimagesearch.ui.b f52799g;

    public c(Activity activity, View view, int i12, int i13, PreviewManager.Direction direction) {
        this.f52793a = activity;
        this.f52794b = direction;
        this.f52795c = view;
        this.f52796d = i12;
        this.f52797e = i13;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:86:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) throws Throwable {
        Cursor cursorQuery;
        AlbumImageVO albumImageVO;
        long j12;
        String str = Build.VERSION.CODENAME;
        String str2 = (str.length() != 1 || str.charAt(0) < 'Q' || str.charAt(0) > 'Z') ? "android.permission.WRITE_EXTERNAL_STORAGE" : "android.permission.READ_MEDIA_IMAGES";
        Activity activity = this.f52793a;
        Cursor cursor = null;
        Rect rect = null;
        bitmapExtractThumbnail = null;
        Bitmap bitmapExtractThumbnail = null;
        if (ContextCompat.a(activity, str2) != 0) {
            return null;
        }
        ContentResolver contentResolver = activity.getContentResolver();
        try {
            String[] strArr = {"_id", "_data", "date_modified", "_size", ModelConstant.KEY_ORIENTATION, "_display_name", "mime_type"};
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            cursorQuery = MediaStore.Images.Media.query(contentResolver, uri, strArr, null, null, "_id DESC");
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            albumImageVO = new AlbumImageVO();
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                            albumImageVO.id = string;
                            albumImageVO.imgUri = Uri.withAppendedPath(uri, string);
                            albumImageVO.imgFilePath = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                            albumImageVO.lastUpdateTime = cursorQuery.getString(cursorQuery.getColumnIndex("date_modified"));
                            albumImageVO.imgSize = cursorQuery.getString(cursorQuery.getColumnIndex("_size"));
                            albumImageVO.orientation = cursorQuery.getString(cursorQuery.getColumnIndex(ModelConstant.KEY_ORIENTATION));
                            albumImageVO.imgName = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                            cursorQuery.close();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        albumImageVO = null;
                        if (albumImageVO != null) {
                            return null;
                        }
                        return null;
                    }
                    if (albumImageVO != null || TextUtils.isEmpty(albumImageVO.imgFilePath) || albumImageVO.imgFilePath.contains("拍立淘") || albumImageVO.imgFilePath.contains("喵拍") || TextUtils.isEmpty(albumImageVO.lastUpdateTime) || PreviewManager.f42244a.equals(albumImageVO.id)) {
                        return null;
                    }
                    try {
                        j12 = Long.parseLong(albumImageVO.lastUpdateTime) * 1000;
                    } catch (Exception unused) {
                        j12 = -1;
                    }
                    if ((new Date().getTime() - j12) / 1000 > ThreadSwitcher.WHAT_FPS) {
                        return null;
                    }
                    Uri uri2 = albumImageVO.imgUri;
                    if (!TextUtils.isEmpty(uri2.toString())) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        try {
                            FileDescriptor fileDescriptor = activity.getContentResolver().openFileDescriptor(uri2, "r").getFileDescriptor();
                            BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                            options.inJustDecodeBounds = false;
                            Bitmap bitmapDecodeFileDescriptor = null;
                            for (int i12 = 0; i12 <= 2; i12++) {
                                options.inSampleSize = (int) Math.pow(2.0d, i12);
                                try {
                                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, rect, options);
                                    float f12 = 89;
                                    bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmapDecodeFileDescriptor, kg1.a.a(activity, f12), kg1.a.a(activity, f12), 2);
                                } catch (OutOfMemoryError unused2) {
                                }
                            }
                            bitmapExtractThumbnail = bitmapDecodeFileDescriptor;
                        } catch (Exception unused3) {
                        }
                    }
                    albumImageVO.bitmap = bitmapExtractThumbnail;
                    return albumImageVO;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e13) {
            e = e13;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        albumImageVO = null;
        if (albumImageVO != null) {
            return null;
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (obj == null || !(obj instanceof AlbumImageVO)) {
            return;
        }
        super.onPostExecute(obj);
        AlbumImageVO albumImageVO = (AlbumImageVO) obj;
        Bitmap bitmap = albumImageVO.bitmap;
        if (bitmap != null) {
            PreviewManager.f42244a = albumImageVO.id;
            PreviewManager.Direction direction = PreviewManager.Direction.up;
            PreviewManager.Direction direction2 = this.f52794b;
            int i12 = direction2 == direction ? 2131231940 : 2131231932;
            int i13 = direction2 == direction ? 2131559200 : 2131559199;
            a aVar = new a();
            com.etao.feimagesearch.ui.b bVar = new com.etao.feimagesearch.ui.b();
            Activity activity = this.f52793a;
            if (activity != null) {
                bVar.f42247a = new WeakReference<>(activity);
                bVar.f42248b = new PopupWindow(activity);
                LayoutInflater layoutInflater = (LayoutInflater) activity.getSystemService("layout_inflater");
                ((WindowManager) activity.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay().getMetrics(new DisplayMetrics());
                bVar.f42249c = layoutInflater.inflate(i13, (ViewGroup) null);
            }
            bVar.f42251d = bitmap;
            RoundImageView roundImageView = (RoundImageView) bVar.f42249c.findViewById(2131365485);
            if (roundImageView != null && !bitmap.isRecycled()) {
                roundImageView.setImageBitmap(bitmap);
                roundImageView.setOnClickListener(new com.etao.imagesearch.ui.b(bVar, aVar));
            }
            bVar.f42248b.setFocusable(true);
            bVar.f42248b.setTouchable(true);
            bVar.f42248b.setOutsideTouchable(true);
            if (activity != null) {
                bVar.f42248b.setWidth(kg1.a.a(activity.getApplication(), 105.0f));
                bVar.f42248b.setHeight(kg1.a.a(activity.getApplication(), 143.0f));
                bVar.f42248b.setBackgroundDrawable(activity.getResources().getDrawable(i12));
            }
            bVar.f42248b.setAnimationStyle(R.style.Animation.Dialog);
            bVar.f42248b.setContentView(bVar.f42249c);
            this.f52799g = bVar;
            PreviewManager.Direction direction3 = PreviewManager.Direction.down;
            View view = this.f52795c;
            int iA = this.f52797e;
            if (direction2 == direction3 && activity != null) {
                iA = (iA - kg1.a.a(activity.getApplication(), 143.0f)) - view.getHeight();
            }
            com.etao.feimagesearch.ui.b bVar2 = this.f52799g;
            bVar2.getClass();
            if (view != null) {
                new Handler().postDelayed(new com.etao.feimagesearch.ui.a(bVar2, view, this.f52796d, iA), 500L);
            }
            this.f52798f.postDelayed(new b(this), JosStatusCodes.RTN_CODE_COMMON_ERROR);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
    }
}
