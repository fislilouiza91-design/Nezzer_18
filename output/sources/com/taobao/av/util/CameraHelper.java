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
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.tao.log.TLogConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CameraHelper {
    public static String chooseFlashlightMode(Camera.Parameters parameters, boolean z12) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes == null) {
            return null;
        }
        return z12 ? findString(supportedFlashModes, "torch", "on", "red-eye", "auto") : findString(supportedFlashModes, TLogConstant.TLOG_MODULE_OFF, "auto");
    }

    public static String chooseFocusMode(Camera.Parameters parameters) {
        return findString(parameters.getSupportedFocusModes(), "continuous-video", "continuous-picture", "auto");
    }

    public static Camera.Size[] choosePreviewSize(Camera.Parameters parameters, int i12, int i13) {
        int i14;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedPreviewSizes) {
            int i15 = size.width;
            if (i15 >= i12 && i15 % 16 == 0 && (i14 = size.height) >= i13 && i14 % 16 == 0 && i14 != i15) {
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

    public static Camera.Size choosePreviewSizeByProfile(Camera.Parameters parameters, int i12, int i13) {
        for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
            if (size.width == i12 && size.height == i13) {
                return size;
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public static Camera.Size choosePreviewSizeByUser(Camera.Parameters parameters, int i12, int i13) {
        int i14;
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        if (supportedVideoSizes == null) {
            supportedVideoSizes = parameters.getSupportedPreviewSizes();
        }
        if (supportedVideoSizes == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : supportedVideoSizes) {
            int i15 = size.width;
            if (i15 >= i12 && (i14 = size.height) >= i13 && i14 != i15) {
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

    public static int findCameraByFacing(int i12) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i13 = 0; i13 < numberOfCameras; i13++) {
            Camera.getCameraInfo(i13, cameraInfo);
            if (cameraInfo.facing == i12) {
                return i13;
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

    public static int getCameraDisplayOrientation(int i12, Camera.CameraInfo cameraInfo) {
        return cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i12) % 360)) % 360 : ((cameraInfo.orientation - i12) + 360) % 360;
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
    public static int getFacingBackDegrees(Activity activity, int i12) {
        int i13 = 270;
        if (i12 == SystemUtil.getCameraFacingFront()) {
            return 270;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i12, cameraInfo);
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i13 = 0;
        } else if (rotation == 1) {
            i13 = 90;
        } else if (rotation == 2) {
            i13 = 180;
        } else if (rotation != 3) {
            i13 = 0;
        }
        return ((cameraInfo.orientation - i13) + 360) % 360;
    }

    public static boolean getFlashlightOn(Camera.Parameters parameters) {
        String flashMode = parameters.getFlashMode();
        return (flashMode == null || flashMode.equals(TLogConstant.TLOG_MODULE_OFF)) ? false : true;
    }

    public static void getSurfaceToPreviewDataTransform(Matrix matrix, int i12, int i13, int i14, int i15) {
        float f12 = i14 / 2.0f;
        float f13 = i15 / 2.0f;
        matrix.reset();
        if (i12 == 90 || i12 == 270) {
            matrix.setTranslate(-f13, -f12);
        } else {
            matrix.setTranslate(-f12, -f13);
        }
        matrix.postRotate(-i12);
        if (i13 == 1) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postTranslate(f12, f13);
    }

    public static boolean hasCameraFacing(int i12) {
        return findCameraByFacing(i12) >= 0;
    }

    public static boolean isFlashlightSupported(Camera.Parameters parameters) {
        return chooseFlashlightMode(parameters, true) != null;
    }

    public static boolean isSupportFocusModeChange() {
        return !SystemUtil.isMobileInFocusModeBlackList();
    }

    public static Camera openCamera(int i12) {
        try {
            return Camera.open(i12);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Camera openCameraByFacing(int i12) {
        int iFindCameraByFacing = findCameraByFacing(i12);
        if (iFindCameraByFacing < 0) {
            return null;
        }
        return openCamera(iFindCameraByFacing);
    }

    public static void setCameraDisplayOrientation(Context context, Camera camera, Camera.CameraInfo cameraInfo) {
        camera.setDisplayOrientation(getCameraDisplayOrientation(context, cameraInfo));
    }

    public static String setFlashlightMode(Camera.Parameters parameters, boolean z12) {
        String strChooseFlashlightMode = chooseFlashlightMode(parameters, z12);
        if (strChooseFlashlightMode != null) {
            parameters.setFlashMode(strChooseFlashlightMode);
        }
        return strChooseFlashlightMode;
    }

    @TargetApi(14)
    public static void setFocusArea(Camera.Parameters parameters, Rect rect) {
        Camera.Area area = new Camera.Area(rect, 300);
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

    public static void setPreviewFrameRate(Camera.Parameters parameters, int i12) {
        setPreviewFrameRate5(parameters, i12);
        setPreviewFrameRate9(parameters, i12 * 1000);
    }

    public static void setPreviewFrameRate5(Camera.Parameters parameters, final int i12) {
        List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
        Collections.sort(supportedPreviewFrameRates, new Comparator<Integer>() { // from class: com.taobao.av.util.CameraHelper.3
            private int getScore(int i13) {
                return -Math.abs(i13 - i12);
            }

            @Override // java.util.Comparator
            public int compare(Integer num, Integer num2) {
                return getScore(num2.intValue()) - getScore(num.intValue());
            }
        });
        parameters.setPreviewFrameRate(supportedPreviewFrameRates.get(0).intValue());
    }

    public static void setPreviewFrameRate9(Camera.Parameters parameters, final int i12) {
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        Collections.sort(supportedPreviewFpsRange, new Comparator<int[]>() { // from class: com.taobao.av.util.CameraHelper.4
            private int getScore(int[] iArr) {
                int i13 = iArr[0];
                int i14 = i12;
                if (i13 > i14) {
                    return -i13;
                }
                int i15 = iArr[1];
                return i15 < i14 ? -i15 : i14 - (i15 - i13);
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

    public boolean getCameraMirrored(int i12) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i12, cameraInfo);
        return cameraInfo.facing == 1;
    }

    public int getCameraRotation(int i12) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i12, cameraInfo);
        return cameraInfo.orientation;
    }

    public static void setCameraDisplayOrientation(Context context, int i12, Camera camera) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i12, cameraInfo);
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
