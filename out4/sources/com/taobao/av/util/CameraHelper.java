package com.taobao.av.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import com.taobao.accs.ErrorCode;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CameraHelper {
    public static String chooseFlashlightMode(Camera.Parameters parameters, boolean z) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes == null) {
            return null;
        }
        return z ? findString(supportedFlashModes, "torch", "on", "red-eye", "auto") : findString(supportedFlashModes, "off", "auto");
    }

    public static String chooseFocusMode(Camera.Parameters parameters) {
        return findString(parameters.getSupportedFocusModes(), "continuous-video", "continuous-picture", "auto");
    }

    public static Camera.Size[] choosePreviewSize(Camera.Parameters parameters, int i, int i2) {
        int i3;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedPreviewSizes) {
            int i4 = size.width;
            if (i4 >= i && i4 % 16 == 0 && (i3 = size.height) >= i2 && i3 % 16 == 0 && i3 != i4) {
                arrayList.add(size);
            }
        }
        Camera.Size[] sizeArr = (Camera.Size[]) arrayList.toArray(new Camera.Size[0]);
        Arrays.sort(sizeArr, new Comparator<Camera.Size>() { // from class: com.taobao.av.util.CameraHelper.1
            @Override // java.util.Comparator
            public int compare(Camera.Size size2, Camera.Size size3) {
                return (size2.width * size2.height) - (size3.width * size3.height);
            }
        });
        return sizeArr;
    }

    public static Camera.Size choosePreviewSizeByProfile(Camera.Parameters parameters, int i, int i2) {
        for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
            if (size.width == i && size.height == i2) {
                return size;
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public static Camera.Size choosePreviewSizeByUser(Camera.Parameters parameters, int i, int i2) {
        int i3;
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        if (supportedVideoSizes == null) {
            supportedVideoSizes = parameters.getSupportedPreviewSizes();
        }
        if (supportedVideoSizes == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedVideoSizes) {
            int i4 = size.width;
            if (i4 >= i && (i3 = size.height) >= i2 && i3 != i4) {
                arrayList.add(size);
            }
        }
        Camera.Size[] sizeArr = (Camera.Size[]) arrayList.toArray(new Camera.Size[0]);
        Arrays.sort(sizeArr, new Comparator<Camera.Size>() { // from class: com.taobao.av.util.CameraHelper.2
            @Override // java.util.Comparator
            public int compare(Camera.Size size2, Camera.Size size3) {
                return (size2.width * size2.height) - (size3.width * size3.height);
            }
        });
        return sizeArr[0];
    }

    public static int findCameraByFacing(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == i) {
                return i2;
            }
        }
        return -1;
    }

    public static String findString(List<String> list, String... strArr) {
        for (String str : strArr) {
            if (list.contains(str)) {
                return str;
            }
        }
        return null;
    }

    public static int getCameraDisplayOrientation(int i, Camera.CameraInfo cameraInfo) {
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
    }

    public static int getDisplayRotation(Context context) {
        int rotation = ((WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public static int getFacingBackDegrees(Activity activity, int i) {
        int i2 = 270;
        if (i == SystemUtil.getCameraFacingFront()) {
            return 270;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i2 = 0;
        } else if (rotation == 1) {
            i2 = 90;
        } else if (rotation == 2) {
            i2 = 180;
        } else if (rotation != 3) {
            i2 = 0;
        }
        return ((cameraInfo.orientation - i2) + 360) % 360;
    }

    public static boolean getFlashlightOn(Camera.Parameters parameters) {
        String flashMode = parameters.getFlashMode();
        return (flashMode == null || flashMode.equals("off")) ? false : true;
    }

    public static void getSurfaceToPreviewDataTransform(Matrix matrix, int i, int i2, int i3, int i4) {
        float f = i3 / 2.0f;
        float f2 = i4 / 2.0f;
        matrix.reset();
        if (i == 90 || i == 270) {
            matrix.setTranslate(-f2, -f);
        } else {
            matrix.setTranslate(-f, -f2);
        }
        matrix.postRotate(-i);
        if (i2 == 1) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postTranslate(f, f2);
    }

    public static boolean hasCameraFacing(int i) {
        return findCameraByFacing(i) >= 0;
    }

    public static boolean isFlashlightSupported(Camera.Parameters parameters) {
        return chooseFlashlightMode(parameters, true) != null;
    }

    public static boolean isSupportFocusModeChange() {
        return !SystemUtil.isMobileInFocusModeBlackList();
    }

    public static Camera openCamera(int i) {
        try {
            return Camera.open(i);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Camera openCameraByFacing(int i) {
        int iFindCameraByFacing = findCameraByFacing(i);
        if (iFindCameraByFacing < 0) {
            return null;
        }
        return openCamera(iFindCameraByFacing);
    }

    public static void setCameraDisplayOrientation(Context context, Camera camera, Camera.CameraInfo cameraInfo) {
        camera.setDisplayOrientation(getCameraDisplayOrientation(context, cameraInfo));
    }

    public static String setFlashlightMode(Camera.Parameters parameters, boolean z) {
        String strChooseFlashlightMode = chooseFlashlightMode(parameters, z);
        if (strChooseFlashlightMode != null) {
            parameters.setFlashMode(strChooseFlashlightMode);
        }
        return strChooseFlashlightMode;
    }

    @TargetApi(14)
    public static void setFocusArea(Camera.Parameters parameters, Rect rect) {
        Camera.Area area = new Camera.Area(rect, ErrorCode.APP_NOT_BIND);
        if (parameters.getMaxNumFocusAreas() < 1) {
            return;
        }
        parameters.setFocusAreas(Arrays.asList(area));
    }

    public static String setFocusMode(Camera.Parameters parameters) {
        if (!isSupportFocusModeChange()) {
            return null;
        }
        String strChooseFocusMode = chooseFocusMode(parameters);
        if (strChooseFocusMode != null) {
            parameters.setFocusMode(strChooseFocusMode);
        }
        return strChooseFocusMode;
    }

    @TargetApi(14)
    public static void setMeteringAreas(Camera.Parameters parameters, Rect rect) {
        Camera.Area area = new Camera.Area(rect, 100);
        if (parameters.getMaxNumMeteringAreas() < 1) {
            return;
        }
        parameters.setMeteringAreas(Arrays.asList(area));
    }

    public static void setPreviewFrameRate(Camera.Parameters parameters, int i) {
        setPreviewFrameRate5(parameters, i);
        setPreviewFrameRate9(parameters, i * 1000);
    }

    public static void setPreviewFrameRate5(Camera.Parameters parameters, final int i) {
        List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
        Collections.sort(supportedPreviewFrameRates, new Comparator<Integer>() { // from class: com.taobao.av.util.CameraHelper.3
            private int getScore(int i2) {
                return -Math.abs(i2 - i);
            }

            @Override // java.util.Comparator
            public int compare(Integer num, Integer num2) {
                return getScore(num2.intValue()) - getScore(num.intValue());
            }
        });
        parameters.setPreviewFrameRate(supportedPreviewFrameRates.get(0).intValue());
    }

    public static void setPreviewFrameRate9(Camera.Parameters parameters, final int i) {
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        Collections.sort(supportedPreviewFpsRange, new Comparator<int[]>() { // from class: com.taobao.av.util.CameraHelper.4
            private int getScore(int[] iArr) {
                int i2 = iArr[0];
                int i3 = i;
                if (i2 > i3) {
                    return -i2;
                }
                int i4 = iArr[1];
                return i4 < i3 ? -i4 : i3 - (i4 - i2);
            }

            @Override // java.util.Comparator
            public int compare(int[] iArr, int[] iArr2) {
                return getScore(iArr2) - getScore(iArr);
            }
        });
        int[] iArr = supportedPreviewFpsRange.get(0);
        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
    }

    @SuppressLint({"NewApi"})
    public static void setupAutoBalanceLock(Camera.Parameters parameters) {
        if (parameters.isAutoWhiteBalanceLockSupported()) {
            parameters.setAutoWhiteBalanceLock(true);
        }
    }

    public static void setupCameraSurface(SurfaceHolder surfaceHolder) {
    }

    @SuppressLint({"NewApi"})
    public static void setupVideoStabilization(Camera.Parameters parameters) {
        if (parameters.isVideoStabilizationSupported()) {
            parameters.setVideoStabilization(true);
        }
    }

    public boolean getCameraMirrored(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        return cameraInfo.facing == 1;
    }

    public int getCameraRotation(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        return cameraInfo.orientation;
    }

    public static void setCameraDisplayOrientation(Context context, int i, Camera camera) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        setCameraDisplayOrientation(context, camera, cameraInfo);
    }

    public static boolean setFocusMode(Camera.Parameters parameters, String str) {
        if (!isSupportFocusModeChange() || !parameters.getSupportedFocusModes().contains(str)) {
            return false;
        }
        parameters.setFocusMode(str);
        return true;
    }

    public static int getCameraDisplayOrientation(Context context, Camera.CameraInfo cameraInfo) {
        return getCameraDisplayOrientation(getDisplayRotation(context), cameraInfo);
    }
}
